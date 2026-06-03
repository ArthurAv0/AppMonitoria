package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase

class HomeAlunoActivity : BaseActivity() {

    // Declaração dos componentes da lista dinâmica
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MonitoriaAdapter
    private val listaMonitorias = mutableListOf<MonitoriaAgendada>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_aluno)

        // Puxa o nome do aluno logado para o cabeçalho automaticamente
        configurarNomeHeader()

        // Seus mapeamentos visuais originais
        val cardDisciplinas = findViewById<View>(R.id.cardModuloDisciplinas)
        val btnNavDisciplinas = findViewById<View>(R.id.btnNavDisciplinas)

        // Sua lógica original de navegação mantida intacta
        val abrirDisciplinas = {
            val intent = Intent(this, DisciplinasActivity::class.java)
            startActivity(intent)
        }
        cardDisciplinas.setOnClickListener { abrirDisciplinas() }
        btnNavDisciplinas.setOnClickListener { abrirDisciplinas() }

        // =========================================================================
        // INICIALIZAÇÃO DO RECYCLERVIEW (LISTA DINÂMICA)
        // =========================================================================
        recyclerView = findViewById(R.id.recyclerMonitoriasInscritas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Pega a matrícula do aluno armazenada no SharedPreferences do aparelho
        val prefs = getSharedPreferences("PrefsAppMonitoria", MODE_PRIVATE)
        val matriculaAluno = prefs.getString("MATRICULA_LOGADA", null)

        if (matriculaAluno != null) {
            val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
            val referencia = FirebaseDatabase.getInstance(urlBanco).reference

            // Busca as monitorias especificamente no nó da matrícula deste aluno
            referencia.child("agendamentos").child(matriculaAluno).get()
                .addOnSuccessListener { snapshot ->
                    if (snapshot.exists()) {
                        listaMonitorias.clear() // Limpa a lista local para evitar duplicados

                        // Varre os nós gerados por push dentro da matrícula do aluno
                        for (item in snapshot.children) {
                            val monitoria = item.getValue(MonitoriaAgendada::class.java)
                            if (monitoria != null) {
                                listaMonitorias.add(monitoria)
                            }
                        }

                        // Conecta os dados ao Adapter e entrega para o RecyclerView renderizar
                        adapter = MonitoriaAdapter(listaMonitorias)
                        recyclerView.adapter = adapter
                    }
                }
                .addOnFailureListener { erro ->
                    Toast.makeText(this, "Erro ao carregar monitorias: ${erro.message}", Toast.LENGTH_SHORT).show()
                }
        } else {
            Toast.makeText(this, "Erro: Matrícula não identificada no dispositivo.", Toast.LENGTH_SHORT).show()
        }
    }
}