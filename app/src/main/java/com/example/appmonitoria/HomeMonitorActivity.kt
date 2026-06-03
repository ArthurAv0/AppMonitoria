package com.example.appmonitoria

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class HomeMonitorActivity : BaseActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_monitor)
        configurarNomeHeader()
        val cardPresenca = findViewById<MaterialCardView>(R.id.cardPresenca)
        val cardMateriais = findViewById<MaterialCardView>(R.id.cardMateriaisMonitor)

        val listaDePresenca = findViewById<ImageButton>(R.id.btnNavPresenca)
        val materiaisMonitor = findViewById<ImageButton>(R.id.btnNavMateriaisMonitor)


        cardPresenca.setOnClickListener {
            val intent = Intent(this, ListaPresencaActivity::class.java)
            startActivity(intent)
        }

        cardMateriais.setOnClickListener {
            val intent = Intent(this, MateriaisMonitorActivity::class.java)
            startActivity(intent)
        }

        materiaisMonitor.setOnClickListener {
            val intent = Intent(this, MateriaisMonitorActivity::class.java)
            startActivity(intent)
        }

        listaDePresenca.setOnClickListener {
            val intent = Intent(this, ListaPresencaActivity::class.java)
            startActivity(intent)
        }
    }
}