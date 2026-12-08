package com.uteq.software.apprevistascientifica.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.uteq.software.apprevistascientifica.PubsActivity
import com.uteq.software.apprevistascientifica.R
import com.uteq.software.apprevistascientifica.models.Issue

class IssueAdapter(private val datos: List<Issue>) :
    RecyclerView.Adapter<IssueAdapter.Holder>() {

    class Holder(p: View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val meta: TextView = p.findViewById(R.id.meta)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
        val portada: ImageView = p.findViewById(R.id.portada)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_issue, p, false)
    )
    override fun getItemCount() = datos.size
    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = if (x.titulo.isNotBlank()) x.titulo else "Edición UTEQ"
        val metaInfo = "Vol. ${x.volumen} · Núm. ${x.numero} (${x.anio})"
        h.meta.text = metaInfo
        h.fecha.text = if (x.fecha.isNotBlank()) "Publicado el: ${x.fecha}" else "Publicación reciente"
        if (x.doi.isNotBlank()) {
            h.doi.visibility = View.VISIBLE
            h.doi.text = "DOI: ${x.doi}"
        } else {
            h.doi.visibility = View.GONE
        }
        Glide.with(h.portada).load(x.portada)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery).into(h.portada)
        h.itemView.setOnClickListener {
            val i = Intent(it.context, PubsActivity::class.java)
            i.putExtra("issue_id", x.id)
            i.putExtra("titulo", if (x.titulo.isNotBlank()) x.titulo else metaInfo)
            i.putExtra("portada", x.portada)
            i.putExtra("meta", metaInfo)
            it.context.startActivity(i)
        }
    }
}
