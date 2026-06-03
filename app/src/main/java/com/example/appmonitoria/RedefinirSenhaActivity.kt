package com.example.appmonitoria

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.database.FirebaseDatabase

class RedefinirSenhaActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_redefinir_senha)

        val irPraHome = findViewById<Button>(R.id.btnSalvarSenha)

        // Declarado como View genérica para impedir o ClassCastException de acontecer
        val componenteSenha = findViewById<android.view.View>(R.id.layoutNovaSenha)

        val matriculaRecebida = intent.getStringExtra("CHAVE_MATRICULA")

        irPraHome.setOnClickListener {
            // O código agora descobre sozinho se o ID é o de fora ou o de dentro
            val novaSenha = when (componenteSenha) {
                is TextInputLayout -> componenteSenha.editText?.text.toString().trim()
                is EditText -> componenteSenha.text.toString().trim()
                else -> ""
            }

            if (novaSenha.isEmpty()) {
                Toast.makeText(this, "Digite a nova senha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (matriculaRecebida != null) {
                val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
                val database = FirebaseDatabase.getInstance(urlBanco)
                val referencia = database.reference

                // Atualiza a senha no nó 'user' correto
                referencia.child("user").child(matriculaRecebida).child("senha").setValue(novaSenha)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Senha atualizada com sucesso!", Toast.LENGTH_SHORT).show()

                        val intent = Intent(this, HomeAlunoActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Erro ao salvar no banco", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(this, "Erro: Matrícula não recebida", Toast.LENGTH_SHORT).show()
            }
        }
    }
}