package com.uteq.software.apprevistascientifica

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.uteq.software.apprevistascientifica.adapters.PublicacionAdapter
import com.uteq.software.apprevistascientifica.api.Api
import com.uteq.software.apprevistascientifica.models.Publicacion

class PubsActivity : AppCompatActivity() {
    private val datos = mutableListOf<Publicacion>()
    private val adaptador = PublicacionAdapter(datos)
    private lateinit var id: String
    private var tituloIssue: String = ""
    private var portadaIssue: String = ""
    private var metaIssue: String = ""

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("issue_id").orEmpty()
        tituloIssue = intent.getStringExtra("titulo").orEmpty()
        portadaIssue = intent.getStringExtra("portada").orEmpty()
        metaIssue = intent.getStringExtra("meta").orEmpty()

        if (id.isBlank()) { finish(); return }

        setContentView(R.layout.activity_pubs)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }

        findViewById<View>(R.id.btn_back)?.setOnClickListener { finish() }

        val headerTitulo = findViewById<TextView>(R.id.header_titulo)
        val headerMeta = findViewById<TextView>(R.id.header_meta)
        val headerPortada = findViewById<ImageView>(R.id.header_portada)

        if (tituloIssue.isNotBlank()) {
            headerTitulo?.text = tituloIssue
        }
        if (metaIssue.isNotBlank()) {
            headerMeta?.text = metaIssue
        }

        if (headerPortada != null && portadaIssue.isNotBlank()) {
            Glide.with(this)
                .load(portadaIssue)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(headerPortada)
        }

        val recyclerView = findViewById<RecyclerView>(R.id.lista)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adaptador

        findViewById<TextView>(R.id.estado).setOnClickListener { cargar() }
        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando artículos…"
        Api.cancelar(this, this)
        Api.get(this, this, "pubs.php?i_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Publicacion.desde(it)) }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) "Sin artículos · Tocar para actualizar"
            else "${datos.size} artículos científicos · Tocar para actualizar"
        }, { estado.text = "$it · Tocar para reintentar" })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
