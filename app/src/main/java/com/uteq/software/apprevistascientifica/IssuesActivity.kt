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
import com.uteq.software.apprevistascientifica.adapters.IssueAdapter
import com.uteq.software.apprevistascientifica.api.Api
import com.uteq.software.apprevistascientifica.models.Issue

class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private val adaptador = IssueAdapter(datos)
    private lateinit var id: String
    private var tituloRevista: String = ""
    private var portadaRevista: String = ""
    private var siglaRevista: String = ""

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("journal_id").orEmpty()
        tituloRevista = intent.getStringExtra("titulo").orEmpty()
        portadaRevista = intent.getStringExtra("portada").orEmpty()
        siglaRevista = intent.getStringExtra("sigla").orEmpty()

        if (id.isBlank()) { finish(); return }

        setContentView(R.layout.activity_issues)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }

        findViewById<View>(R.id.btn_back)?.setOnClickListener { finish() }

        val headerTitulo = findViewById<TextView>(R.id.header_titulo)
        val headerSigla = findViewById<TextView>(R.id.header_sigla)
        val headerPortada = findViewById<ImageView>(R.id.header_portada)

        if (tituloRevista.isNotBlank()) {
            headerTitulo?.text = tituloRevista
        }
        if (siglaRevista.isNotBlank()) {
            headerSigla?.text = "${siglaRevista.uppercase()} · EDICIONES PUBLICADAS"
        }

        if (headerPortada != null && portadaRevista.isNotBlank()) {
            Glide.with(this)
                .load(portadaRevista)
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
        estado.text = "Cargando ediciones…"
        Api.cancelar(this, this)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) "Sin ediciones · Tocar para actualizar"
            else "${datos.size} ediciones encontradas · Tocar para actualizar"
        }, { estado.text = "$it · Tocar para reintentar" })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
