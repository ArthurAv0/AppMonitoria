package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class RecuperarSenhaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar_senha)

        val btnRecuperarSenha = findViewById<Button>(R.id.btnRecuperarSenha)
        val editMatricula = findViewById<TextInputEditText>(R.id.editMatriculaRecuperar)

        btnRecuperarSenha.setOnClickListener {
            // Pegamos o texto que o usuário digitou
            val matricula = editMatricula.text.toString().trim()

            if (matricula.isNotEmpty()) {
                // 1. Cria a Intent para ir para a tela de Redefinir
                val intent = Intent(this, RedefinirSenhaActivity::class.java)

                // 2. Coloca a matrícula dentro da Intent como uma "encomenda"
                intent.putExtra("CHAVE_MATRICULA", matricula)

                // 3. Viaja para a próxima tela
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, digite a matrícula", Toast.LENGTH_SHORT).show()
            }
        }
    }
}