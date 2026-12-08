package com.uteq.software.apprevistascientifica

import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

fun AppCompatActivity.configurarLista(
    titulo: String, adaptador: RecyclerView.Adapter<*>, recargar: () -> Unit
) {
    findViewById<TextView>(R.id.estado)?.setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista)?.apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    findViewById<android.view.View>(R.id.raiz)?.let { v ->
        ViewCompat.setOnApplyWindowInsetsListener(v) { view, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }
    }
}
