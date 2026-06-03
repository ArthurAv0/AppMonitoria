package com.example.appmonitoria

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.DialogFragment
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class UploadMaterialDialogFragment : DialogFragment() {

    private var uriArquivoSelecionado: Uri? = null
    private var txtStatusUpload: TextView? = null // Alterado para aceitar nulo com segurança

    // 1. Launcher que abre os arquivos do Android e captura o endereço do arquivo
    private val seletorArquivoLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            uriArquivoSelecionado = result.data?.data
            uriArquivoSelecionado?.let {
                txtStatusUpload?.text = "Arquivo selecionado com sucesso!"
                Toast.makeText(requireContext(), "Arquivo pronto para salvar!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, android.R.style.Theme_Material_Light_Dialog)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_adicionar_material, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editNomeMaterial = view.findViewById<TextInputEditText>(R.id.editNomeMaterial)
        val btnSalvar = view.findViewById<Button>(R.id.btnSalvarMaterial)
        txtStatusUpload = view.findViewById(R.id.txtStatusUpload)

        // CORRIGIDO: Mapeia o FrameLayout de forma estrita, sem assumir a raiz do layout se falhar
        val btnSelecionar = view.findViewById<View>(R.id.btnSelecionarArquivo)

        if (btnSelecionar != null) {
            // Clique na nuvem abre o gerenciador de arquivos interno
            btnSelecionar.setOnClickListener {
                val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                    type = "*/*" // Aceita qualquer tipo de arquivo (PDF, imagens, slides)
                    addCategory(Intent.CATEGORY_OPENABLE)
                }
                seletorArquivoLauncher.launch(intent)
            }
        } else {
            // Log de aviso caso o ID suma ou mude no XML por acidente durante o desenvolvimento
            Toast.makeText(requireContext(), "Aviso interno: Área de clique da nuvem não encontrada.", Toast.LENGTH_LONG).show()
        }

        btnSalvar.setOnClickListener {
            val nomeDocumento = editNomeMaterial.text.toString().trim()

            if (nomeDocumento.isEmpty()) {
                Toast.makeText(requireContext(), "Digite o nome do arquivo!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (uriArquivoSelecionado == null) {
                Toast.makeText(requireContext(), "Selecione um arquivo clicando na nuvem primeiro!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prefs = requireContext().getSharedPreferences("PrefsAppMonitoria", Context.MODE_PRIVATE)
            val matriculaMonitor = prefs.getString("MATRICULA_LOGADA", null)

            if (matriculaMonitor != null) {
                val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
                val database = FirebaseDatabase.getInstance(urlBanco)
                val referencia = database.reference

                btnSalvar.isEnabled = false

                // Busca dados do monitor para descobrir a disciplina dele ("Mobile", etc.)
                referencia.child("user").child(matriculaMonitor).get()
                    .addOnSuccessListener { snapshot ->
                        if (snapshot.exists() && snapshot.hasChild("disciplina")) {
                            val disciplinaMonitor = snapshot.child("disciplina").value.toString()

                            // Salvamos a URI local convertida em texto puro direto no Realtime Database
                            val dadosMaterial = mapOf(
                                "nome" to nomeDocumento,
                                "link" to uriArquivoSelecionado.toString()
                            )

                            // Salva em: materiais -> Disciplina (ex: Mobile) -> ID único
                            referencia.child("materiais").child(disciplinaMonitor).push().setValue(dadosMaterial)
                                .addOnSuccessListener {
                                    Toast.makeText(requireContext(), "Material registrado em $disciplinaMonitor!", Toast.LENGTH_LONG).show()
                                    dismiss() // Fecha o pop-up
                                }
                                .addOnFailureListener { erro ->
                                    btnSalvar.isEnabled = true
                                    Toast.makeText(requireContext(), "Erro ao salvar dados: ${erro.message}", Toast.LENGTH_SHORT).show()
                                }

                        } else {
                            btnSalvar.isEnabled = true
                            Toast.makeText(requireContext(), "Disciplina não encontrada no seu perfil.", Toast.LENGTH_SHORT).show()
                        }
                    }
                    .addOnFailureListener {
                        btnSalvar.isEnabled = true
                        Toast.makeText(requireContext(), "Erro ao conectar ao banco de dados.", Toast.LENGTH_SHORT).show()
                    }
            } else {
                Toast.makeText(requireContext(), "Erro: Monitor não identificado.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        txtStatusUpload = null // Evita vazamento de memória (Memory Leak) limpando a referência da View
    }
}