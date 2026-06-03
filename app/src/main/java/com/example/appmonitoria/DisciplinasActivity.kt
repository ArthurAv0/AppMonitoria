package com.example.appmonitoria

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.card.MaterialCardView
import com.google.firebase.database.FirebaseDatabase

class DisciplinasActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_disciplinas)

        // Ativa o preenchimento automático do nome vindo do SharedPreferences
        configurarNomeHeader()

        // Mapeamento dos componentes fixos
        val btnVoltar = findViewById<ImageButton>(R.id.btnVoltar)
        val btnHome = findViewById<ImageButton>(R.id.btnNavHome)

        // =========================================================================
        // CORRIGIDO: Agora apontando para o ID correto do GridLayout do seu XML!
        // =========================================================================
        val gridContainer = findViewById<GridLayout>(R.id.gridContainerDisciplinas)

        btnVoltar.setOnClickListener {
            val intent = Intent(this, HomeAlunoActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnHome.setOnClickListener {
            val intent = Intent(this, HomeAlunoActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        // BUSCA AS DISCIPLINAS DIRETO DO FIREBASE
        val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
        val database = FirebaseDatabase.getInstance(urlBanco)
        val referencia = database.reference

        referencia.child("disciplina").get()
            .addOnSuccessListener { snapshot ->
                if (snapshot.exists()) {
                    // Limpa o grid antes de desenhar para evitar duplicar itens na tela
                    gridContainer.removeAllViews()

                    for (item in snapshot.children) {
                        val nomeDisciplina = item.key.toString() // Ex: "Mobile", "Calculo"
                        val nomeImagem = item.child("img").value.toString() // Ex: "logo_desen_mobile"

                        // Gera o card em tempo de execução
                        val cardDinamico = criarCardDisciplinaDinamico(nomeDisciplina, nomeImagem)

                        // Injeta o card dentro do seu GridLayout do XML
                        gridContainer.addView(cardDinamico)
                    }
                }
            }
            .addOnFailureListener { erro ->
                Toast.makeText(this, "Erro ao carregar disciplinas: ${erro.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // Função que desenha o Card visual baseado no modelo do seu XML
    private fun criarCardDisciplinaDinamico(nome: String, imagemNome: String): View {
        val card = MaterialCardView(this).apply {
            layoutParams = GridLayout.LayoutParams().apply {
                width = 0
                height = GridLayout.LayoutParams.WRAP_CONTENT
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f) // Divide igualmente em colunas
                setMargins(16, 16, 16, 16)
            }
            radius = 36f // Define os cantos arredondados do card (equivalente a 12dp)
            cardElevation = 8f
        }

        val layoutInterno = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = android.view.Gravity.CENTER
            setPadding(14, 14, 14, 14)
        }

        // Cria o espelho do ImageView do seu XML
        val imageView = ImageView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                160 // Altura fixa da imagem
            )

            // Tenta achar a imagem local na pasta res/drawable pelo nome que veio do Firebase
            val idImagemLocal = resources.getIdentifier(imagemNome, "drawable", packageName)

            if (idImagemLocal != 0) {
                setImageResource(idImagemLocal)
            } else {
                // Imagem de backup caso falte o arquivo ou o nome no banco esteja errado
                setImageResource(android.R.drawable.ic_menu_gallery)
                setBackgroundColor(android.graphics.Color.LTGRAY)
            }
        }

        // Cria o espelho do TextView do seu XML
        val textView = TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 16
            }
            text = nome
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD) // Ajustado para aplicar o Negrito corretamente
            setTextColor(android.graphics.Color.BLACK)
        }

        layoutInterno.addView(imageView)
        layoutInterno.addView(textView)
        card.addView(layoutInterno)

        // AÇÃO DE CLIQUE: Quando o aluno clica na matéria, abre o agendamento correspondente
        card.setOnClickListener {
            val intent = Intent(this, AgendamentoActivity::class.java)
            intent.putExtra("DISCIPLINA_SELECIONADA", nome)
            startActivity(intent)
        }

        return card
    }
}