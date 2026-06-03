package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class HomeAdmActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_adm)
        configurarNomeHeader()
        val btnLivro = findViewById<ImageButton>(R.id.btnNavLivro)
        val btnPrancheta = findViewById<ImageButton>(R.id.btnNavPrancheta)
        val btnChapeu = findViewById<ImageButton>(R.id.btnNavChapeu)
        val btnCalendario = findViewById<ImageButton>(R.id.btnNavCalendario)

        btnLivro.setOnClickListener {
            startActivity(Intent(this, MateriaisAdmActivity::class.java))
        }

        btnPrancheta.setOnClickListener {
            startActivity(Intent(this, RegistroMonitoriaActivity::class.java))
        }

        btnChapeu.setOnClickListener {
            startActivity(Intent(this, GerenMonitoresActivity::class.java))
        }

        btnCalendario.setOnClickListener {
            startActivity(Intent(this, GerenciamentoHorariosActivity::class.java))
        }
    }
}