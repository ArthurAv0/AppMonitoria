package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val txtIrParaCadastro = findViewById<TextView>(R.id.txtLinkCadastro)
        val txtRecuperarSenha = findViewById<TextView>(R.id.txtEsqueceuSenha)
        val btnEntrar = findViewById<Button>(R.id.btnEntrar)
        val editMatricula = findViewById<TextInputEditText>(R.id.editMatricula)
        val editSenha = findViewById<TextInputEditText>(R.id.editSenha)

        btnEntrar.setOnClickListener {
            val matricula = editMatricula.text.toString().trim()
            val senhaDigitada = editSenha.text.toString().trim()

            val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
            val database = FirebaseDatabase.getInstance(urlBanco)
            val referencia = database.reference

            // Mensagem inicial no Logcat
            android.util.Log.d("DEBUG_LOGIN", "=== INICIANDO TENTATIVA DE LOGIN ===")
            android.util.Log.d("DEBUG_LOGIN", "Matrícula digitada: '$matricula'")
            android.util.Log.d("DEBUG_LOGIN", "Senha digitada: '$senhaDigitada'")

            referencia.child("user").child(matricula).get()
                .addOnSuccessListener { snapshot ->
                    // Mostra o caminho completo que o código tentou ler no Firebase
                    android.util.Log.d("DEBUG_LOGIN", "Caminho real testado no Firebase: ${snapshot.ref}")
                    android.util.Log.d("DEBUG_LOGIN", "A matrícula existe no banco? ${snapshot.exists()}")

                    if (snapshot.exists()) {
                        val senhaBanco = snapshot.child("senha").value.toString()
                        val cargo = snapshot.child("cargo").value.toString()
                        // Buscando o valor da chave "nome" de dentro da matrícula
                        val nomeBanco = snapshot.child("nome").value.toString()

                        android.util.Log.d("DEBUG_LOGIN", "Dados encontrados -> Senha no Banco: '$senhaBanco' | Cargo: '$cargo' | Nome: '$nomeBanco'")

                        if (senhaBanco == senhaDigitada) {
                            android.util.Log.d("DEBUG_LOGIN", "Senha CORRETA. Salvando dados localmente...")

                            // ==========================================================
                            // SALVANDO MATRÍCULA E NOME NO SHAREDPREFERENCES
                            // ==========================================================
                            val prefs = getSharedPreferences("PrefsAppMonitoria", MODE_PRIVATE)
                            val editor = prefs.edit()
                            editor.putString("MATRICULA_LOGADA", matricula)
                            editor.putString("NOME_LOGADO", nomeBanco) // Salva o nome aqui
                            editor.apply()
                            // ==========================================================

                            android.util.Log.d("DEBUG_LOGIN", "Redirecionando para o cargo: $cargo")
                            when (cargo) {
                                "adm" -> startActivity(Intent(this, HomeAdmActivity::class.java))
                                "monitor" -> startActivity(Intent(this, HomeMonitorActivity::class.java))
                                "aluno" -> startActivity(Intent(this, HomeAlunoActivity::class.java))
                            }
                            finish()
                        } else {
                            android.util.Log.w("DEBUG_LOGIN", "Senha INCORRETA!")
                            Toast.makeText(this, "Senha incorreta", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        android.util.Log.w("DEBUG_LOGIN", "Matrícula NÃO encontrada no banco de dados!")
                        Toast.makeText(this, "Matrícula não cadastrada", Toast.LENGTH_SHORT).show()
                    }
                }
                .addOnFailureListener { erro ->
                    android.util.Log.e("DEBUG_LOGIN", "ERRO DE CONEXÃO: ${erro.message}", erro)
                    Toast.makeText(this, "Erro de conexão", Toast.LENGTH_SHORT).show()
                }
        }

        txtIrParaCadastro.setOnClickListener {
            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }

        txtRecuperarSenha.setOnClickListener {
            val intent = Intent(this, RecuperarSenhaActivity::class.java)
            startActivity(intent)
        }
    }
}