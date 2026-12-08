package com.uteq.software.apprevistascientifica.api

import android.content.Context
import android.util.Log
import com.android.volley.*
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray

object Api {

    private const val BASE = "https://revistas.uteq.edu.ec/ws/"
    private var cola: RequestQueue? = null

    private fun queue(c: Context) = cola ?: Volley.newRequestQueue(
        c.applicationContext
    ).also { cola = it }

    fun get(
        c: Context,
        tag: Any,
        ruta: String,
        ok: (JSONArray) -> Unit,
        fallo: (String) -> Unit
    ) {
        val url = BASE + ruta

        Log.d("API_UTEQ", "Consultando: $url")

        val req = StringRequest(
            Request.Method.GET,
            url,
            { texto ->
                Log.d("API_UTEQ", texto)

                try {
                    ok(JSONArray(texto.removePrefix("\uFEFF").trim()))
                } catch (e: Exception) {
                    Log.e("API_UTEQ", "Error JSON", e)
                    fallo("Respuesta JSON no válida")
                }
            },
            { error ->
                Log.e("API_UTEQ", mensaje(error), error)
                fallo(mensaje(error))
            }
        )

        req.tag = tag
        req.retryPolicy = DefaultRetryPolicy(30000, 1, 1f)

        queue(c).add(req)
    }

    fun cancelar(c: Context, tag: Any) {
        queue(c).cancelAll(tag)
    }

    private fun mensaje(e: VolleyError): String = when (e) {
        is TimeoutError -> "Tiempo de espera agotado"
        is NoConnectionError -> "Sin conexión a Internet"
        is AuthFailureError -> "Acceso denegado (401/403)"
        is ServerError -> "Error del servidor: ${e.networkResponse?.statusCode ?: 500}"
        is ParseError -> "Respuesta no compatible"
        else -> "No se pudo consultar el servicio"
    }
}