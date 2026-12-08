package com.uteq.software.apprevistascientifica

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.uteq.software.apprevistascientifica.adapters.RevistaAdapter
import com.uteq.software.apprevistascientifica.api.Api
import com.uteq.software.apprevistascientifica.models.Revista

class MainActivity : AppCompatActivity() {
    private val datos = mutableListOf<Revista>()
    private val adaptador = RevistaAdapter(datos)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }

        val recyclerView = findViewById<RecyclerView>(R.id.lista)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adaptador

        findViewById<TextView>(R.id.estado).setOnClickListener { cargar() }
        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando revistas…"

        Api.cancelar(this, this)

        Api.get(this, this, "journals.php",
            { arr ->
                datos.clear()
                for (i in 0 until arr.length())
                    arr.optJSONObject(i)?.let { datos.add(Revista.desde(it)) }
                adaptador.notifyDataSetChanged()
                estado.text = if (datos.isEmpty()) "Sin revistas · Tocar para actualizar"
                else "${datos.size} revistas disponibles · Tocar para actualizar"
            },
            { estado.text = "$it · Tocar para reintentar" })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
