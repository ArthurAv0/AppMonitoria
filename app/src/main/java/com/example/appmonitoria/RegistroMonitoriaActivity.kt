package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageButton
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class RegistroMonitoriaActivity : BaseActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_monitoria)
        configurarNomeHeader()
        val btnFiltro = findViewById<ImageButton>(R.id.btnFiltro)
        val layoutFiltro = findViewById<CardView>(R.id.layoutPopUpFiltro)
        val btnAplicar = findViewById<Button>(R.id.btnAplicarFiltro)

        val cardExemplo = findViewById<CardView>(R.id.cardExemploRegistro)
        val layoutDetalhes = findViewById<CardView>(R.id.layoutDetalhesRegistro)
        val btnFecharDetalhes = findViewById<ImageButton>(R.id.btnFecharDetalhes)

        val spinnerDisc = findViewById<Spinner>(R.id.spinnerDisc)
        val spinnerMon = findViewById<Spinner>(R.id.spinnerMonitor)

        val listaDisc = arrayOf("Desenvolvimento Mobile", "Requisitos e Mod de Sistemas")
        val listaMon = arrayOf("Francisco Inácio", "Moisés da Costa")

        spinnerDisc.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listaDisc)
        spinnerMon.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listaMon)

        btnFiltro.setOnClickListener {
            layoutFiltro.visibility = if (layoutFiltro.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }

        btnAplicar.setOnClickListener {
            layoutFiltro.visibility = View.GONE
        }

        cardExemplo.setOnClickListener {
            layoutDetalhes.visibility = View.VISIBLE
        }

        btnFecharDetalhes.setOnClickListener {
            layoutDetalhes.visibility = View.GONE
        }

        findViewById<ImageButton>(R.id.btnNavHomeAdmGH).setOnClickListener {
            startActivity(Intent(this, HomeAdmActivity::class.java).apply { flags = Intent.FLAG_ACTIVITY_CLEAR_TOP })
        }

        val btnHome = findViewById<ImageButton>(R.id.btnNavHomeAdmGH)
        val btnLivro = findViewById<ImageButton>(R.id.btnNavLivro)
        val btnChapeu = findViewById<ImageButton>(R.id.btnNavChapeu)
        val btnCalendario = findViewById<ImageButton>(R.id.btnNavCalendario)

        // Navegação para Materiais (Livro)
        btnLivro.setOnClickListener {
            startActivity(Intent(this, MateriaisAdmActivity::class.java))
        }

        // Navegação para Registro de Monitoria (Prancheta)
        btnHome.setOnClickListener {
            startActivity(Intent(this, HomeAdmActivity::class.java))
        }

        // Navegação para Gerenciamento de Monitores (Chapéu)
        btnChapeu.setOnClickListener {
            startActivity(Intent(this, GerenMonitoresActivity::class.java))
        }

        // Navegação para Gerenciamento de Horários (Calendário)
        btnCalendario.setOnClickListener {
            startActivity(Intent(this, GerenciamentoHorariosActivity::class.java))
        }
    }
}