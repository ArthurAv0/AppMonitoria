package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ListaPresencaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_presenca)

        val btnHome = findViewById<ImageButton>(R.id.btnNavHomeMonitor)
        val btnMateriais = findViewById<ImageButton>(R.id.btnNavMateriaisMonitor)

        btnHome.setOnClickListener {
            startActivity(Intent(this, HomeMonitorActivity::class.java))
        }

        btnMateriais.setOnClickListener {
            startActivity(Intent(this, MateriaisMonitorActivity::class.java))
        }

        val btnStatus = findViewById<TextView>(R.id.btnStatusMaria)
        btnStatus.setOnClickListener {
            when (btnStatus.text) {
                "P" -> {
                    btnStatus.text = "F"
                    btnStatus.setBackgroundColor(android.graphics.Color.RED)
                }
                "F" -> {
                    btnStatus.text = ""
                    btnStatus.setBackgroundResource(android.R.drawable.btn_default)
                }
                else -> {
                    btnStatus.text = "P"
                    btnStatus.setBackgroundColor(android.graphics.Color.parseColor("#00A859"))
                }
            }
        }

        findViewById<Button>(R.id.btnEnviarFrequencia).setOnClickListener {
            Toast.makeText(this, "Frequência enviada com sucesso!", Toast.LENGTH_SHORT).show()
        }
    }
}