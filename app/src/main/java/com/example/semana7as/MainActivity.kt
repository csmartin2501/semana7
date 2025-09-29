package com.example.semana7as

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.semana7as.databinding.ActivityMainBinding
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BitcoinAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Bienvenida
        val prefs = getSharedPreferences("prefs_login", MODE_PRIVATE)
        val user = prefs.getString("username", "Usuario")
        binding.tvWelcome.text = "Bienvenido: $user"

        // RecyclerView
        adapter = BitcoinAdapter()
        binding.rvBitcoin.layoutManager = LinearLayoutManager(this)
        binding.rvBitcoin.adapter = adapter

        // Logout
        binding.btnLogout.setOnClickListener {
            prefs.edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // Cargar datos
        fetchBitcoinData()
    }

    private fun fetchBitcoinData() {
        Thread {
            try {
                val url = URL("https://mindicador.cl/api/bitcoin")
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 10000
                    readTimeout = 10000
                }

                val code = conn.responseCode
                if (code == HttpURLConnection.HTTP_OK) {
                    val reader = BufferedReader(InputStreamReader(conn.inputStream))
                    val json = reader.readText()
                    reader.close()

                    val lista = parseSerie(json)
                    runOnUiThread { adapter.setData(lista) }
                } else {
                    runOnUiThread {
                        Toast.makeText(this, "Error HTTP: $code", Toast.LENGTH_SHORT).show()
                    }
                }
                conn.disconnect()
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }.start()
    }

    private fun parseSerie(json: String): List<BitcoinValue> {
        val root = JSONObject(json)
        val serie = root.getJSONArray("serie")
        val res = ArrayList<BitcoinValue>()
        val limit = minOf(serie.length(), 20)

        for (i in 0 until limit) {
            val obj = serie.getJSONObject(i)
            val fecha = obj.getString("fecha")
            val valor = obj.getDouble("valor")
            res.add(BitcoinValue(fecha, valor))
        }
        return res
    }
}
