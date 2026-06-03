package com.example.appmonitoria

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    // Criamos uma função que qualquer tela filha poderá usar
    fun configurarNomeHeader() {
        // Tenta encontrar o TextView no layout da tela atual
        val txtNomeHeader = findViewById<TextView>(R.id.txtNomeHeader)

        // Se o txtNomeHeader existir nessa tela, ele preenche o nome
        if (txtNomeHeader != null) {
            val prefs = getSharedPreferences("PrefsAppMonitoria", MODE_PRIVATE)
            val nomeLogado = prefs.getString("NOME_LOGADO", "Usuário")
            txtNomeHeader.text = nomeLogado
        }
    }
}