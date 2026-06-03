package com.example.appmonitoria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class CadastrarMonitorDialogFragment : DialogFragment() {

    // Define o estilo para o fragment se comportar/parecer com um Dialog flutuante
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Se você tiver um estilo de dialog customizado, pode aplicar aqui.
        // O padrão do Android já resolve bem:
        setStyle(STYLE_NORMAL, android.R.style.Theme_Material_Light_Dialog)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // LINK DO XML: Aqui o Kotlin infla o arquivo que você mostrou na imagem
        return inflater.inflate(R.layout.dialog_cadastrar_monitor, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Mapeando os componentes usando a 'view' que foi inflada acima
        val editNome = view.findViewById<TextInputEditText>(R.id.editNomeMon)
        val editMatricula = view.findViewById<TextInputEditText>(R.id.editMatriculaMon)
        val editEmail = view.findViewById<TextInputEditText>(R.id.editEmailMon)
        val spinnerDisc = view.findViewById<Spinner>(R.id.spinnerDiscMon)
        val btnSalvar = view.findViewById<Button>(R.id.btnSalvarMonitor)
        val btnFechar = view.findViewById<ImageButton>(R.id.btnFecharPopMon)

        // Configuração do Spinner
        val disciplinas = arrayOf("Desenvolvimento Mobile", "Requisitos e Mod de Sistemas", "Estrutura de Dados")
        // Como estamos em um Fragment, usamos 'requireContext()' no lugar de 'this'
        spinnerDisc.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, disciplinas)

        btnFechar.setOnClickListener {
            dismiss() // Fecha o DialogFragment
        }

        btnSalvar.setOnClickListener {
            val nome = editNome.text.toString().trim()
            val matricula = editMatricula.text.toString().trim()
            val email = editEmail.text.toString().trim()
            val disciplinaSelecionada = spinnerDisc.selectedItem.toString()

            if (nome.isEmpty() || matricula.isEmpty() || email.isEmpty()) {
                Toast.makeText(requireContext(), "Por favor, preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val urlBanco = "https://appmonitoria-f3216-default-rtdb.firebaseio.com/"
            val database = FirebaseDatabase.getInstance(urlBanco)
            val referencia = database.reference

            referencia.child("user").child(matricula).get()
                .addOnSuccessListener { snapshot ->
                    if (snapshot.exists()) {
                        // Caso 1: Usuário já existe, apenas promove
                        referencia.child("user").child(matricula).child("cargo").setValue("monitor")
                            .addOnSuccessListener {
                                Toast.makeText(requireContext(), "Usuário existente promovido a Monitor!", Toast.LENGTH_LONG).show()
                                dismiss()
                            }
                    } else {
                        // Caso 2: Cria usuário novo com cargo monitor e senha padrão
                        val dadosNovoMonitor = mapOf(
                            "nome" to nome,
                            "email" to email,
                            "disciplina" to disciplinaSelecionada,
                            "cargo" to "monitor",
                            "senha" to "123456"
                        )
                        referencia.child("user").child(matricula).setValue(dadosNovoMonitor)
                            .addOnSuccessListener {
                                Toast.makeText(requireContext(), "Novo Monitor cadastrado com sucesso!", Toast.LENGTH_LONG).show()
                                dismiss()
                            }
                    }
                }
                .addOnFailureListener { erro ->
                    Toast.makeText(requireContext(), "Erro de conexão: ${erro.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }
}