package com.example.semana7as

import android.os.AsyncTask
import org.json.JSONObject
import java.net.URL

class GetBitcoinTask(val callback: (String) -> Unit) : AsyncTask<Void, Void, String>() {
    override fun doInBackground(vararg params: Void?): String {
        return try {
            URL("https://mindicador.cl/api/bitcoin").readText()
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }

    override fun onPostExecute(result: String?) {
        result?.let {
            try {
                val json = JSONObject(it)
                val serie = json.getJSONArray("serie")
                val valores = StringBuilder()
                for (i in 0 until serie.length()) {
                    val item = serie.getJSONObject(i)
                    valores.append("Fecha: ${item.getString("fecha")} - Valor: ${item.getDouble("valor")}\n")
                }
                callback(valores.toString())
            } catch (e: Exception) {
                callback("Error al procesar datos: ${e.message}")
            }
        }
    }
}
