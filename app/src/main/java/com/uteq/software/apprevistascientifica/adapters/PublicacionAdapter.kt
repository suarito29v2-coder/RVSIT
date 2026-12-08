package com.uteq.software.apprevistascientifica.adapters

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.uteq.software.apprevistascientifica.HtmlActivity
import com.uteq.software.apprevistascientifica.R
import com.uteq.software.apprevistascientifica.models.Publicacion
import com.uteq.software.apprevistascientifica.utils.Enlaces

class PublicacionAdapter(private val datos: List<Publicacion>) :
    RecyclerView.Adapter<PublicacionAdapter.Holder>() {

    class Holder(p: View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val seccion: TextView = p.findViewById(R.id.seccion)
        val autores: TextView = p.findViewById(R.id.autores)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
        val contenedorDoi: View = p.findViewById(R.id.contenedor_doi)
        val pdf: MaterialButton = p.findViewById(R.id.pdf)
        val html: MaterialButton = p.findViewById(R.id.html)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_pub, p, false)
    )

    override fun getItemCount() = datos.size

    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = x.titulo
        h.seccion.text = if (x.seccion.isNotBlank()) x.seccion else "Investigación"
        h.autores.text = if (x.autores.isNotBlank()) "Autores: ${x.autores}" else "Autores UTEQ"
        h.fecha.text = if (x.fecha.isNotBlank()) "Publicado el: ${x.fecha}" else "Publicación reciente"

        if (x.doi.isNotBlank()) {
            h.contenedorDoi.visibility = View.VISIBLE
            h.doi.text = x.doi
            h.contenedorDoi.setOnClickListener {
                val url = if (x.doi.startsWith("http", ignoreCase = true)) x.doi else "https://doi.org/${x.doi}"
                val intent = Intent(Intent.ACTION_VIEW, android.net.Uri.parse(url))
                it.context.startActivity(intent)
            }
        } else {
            h.contenedorDoi.visibility = View.GONE
        }

        h.pdf.isEnabled = x.pdf.isNotBlank()
        h.html.isEnabled = x.html.isNotBlank()

        h.pdf.setOnClickListener { Enlaces.descargar(it.context, x.pdf) }
        h.html.setOnClickListener {
            val i = Intent(it.context, HtmlActivity::class.java)
            i.putExtra("url", x.html)
            it.context.startActivity(i)
        }

        h.itemView.setOnClickListener {
            if (x.resumen.isNotBlank()) {
                AlertDialog.Builder(it.context)
                    .setTitle(x.titulo)
                    .setMessage(HtmlCompat.fromHtml(x.resumen, HtmlCompat.FROM_HTML_MODE_LEGACY))
                    .setPositiveButton("Cerrar", null)
                    .show()
            }
        }
    }
}
