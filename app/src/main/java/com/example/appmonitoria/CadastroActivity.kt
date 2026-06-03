package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class CadastroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        // 1. Mapeando os componentes do seu XML de Cadastro
        // Garanta que os IDs (R.id.id_do_componente) batem exatamente com o seu XML
        val editNome = findViewById<TextInputEditText>(R.id.editNome)
        val editMatricula = findViewById<TextInputEditText>(R.id.editMatriculaCadastro)
        val editSenha = findViewById<TextInputEditText>(R.id.editSenhaCadastro)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val nome = editNome.text.toString().trim()
            val matricula = editMatricula.text.toString().trim()
            val senha = editSenha.text.toString().trim()

            // Validação: não deixa criar conta com campos em branco
            if (nome.isEmpty() || matricula.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos para cadastrar!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Conectando na URL exata do seu Firebase Realtime Database
            val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
            val database = FirebaseDatabase.getInstance(urlBanco)
            val referencia = database.reference

            // Como o Firebase salva objetos, criamos um Mapa com a estrutura exata do seu banco
            // Aqui forçamos o cargo a ser estritamente "aluno"
            val dadosUsuario = mapOf(
                "nome" to nome,
                "senha" to senha,
                "cargo" to "aluno"
            )

            // Primeiro, checamos se essa matrícula já não existe para evitar sobrescrever dados de outro aluno
            referencia.child("user").child(matricula).get()
                .addOnSuccessListener { snapshot ->
                    if (snapshot.exists()) {
                        // Se a matrícula já existir no banco
                        Toast.makeText(this, "Esta matrícula já está cadastrada!", Toast.LENGTH_SHORT).show()
                    } else {
                        // Se estiver livre, salva os dados na pasta: user -> matricula
                        referencia.child("user").child(matricula).setValue(dadosUsuario)
                            .addOnSuccessListener {
                                Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()

                                // Opcional: Já salva os dados no SharedPreferences para o aluno entrar logado
                                val prefs = getSharedPreferences("PrefsAppMonitoria", MODE_PRIVATE)
                                val editor = prefs.edit()
                                editor.putString("MATRICULA_LOGADA", matricula)
                                editor.putString("NOME_LOGADO", nome)
                                editor.apply()

                                // Redireciona direto para a Home do Aluno
                                val intent = Intent(this, HomeAlunoActivity::class.java)
                                startActivity(intent)
                                finish() // Fecha a tela de cadastro
                            }
                            .addOnFailureListener { erro ->
                                Toast.makeText(this, "Erro ao salvar no banco: ${erro.message}", Toast.LENGTH_SHORT).show()
                            }
                    }
                }
                .addOnFailureListener { erro ->
                    Toast.makeText(this, "Erro de conexão: ${erro.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }
}