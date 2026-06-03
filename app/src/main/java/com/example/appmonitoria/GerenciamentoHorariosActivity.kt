package com.example.appmonitoria

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class GerenciamentoHorariosActivity : BaseActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gerenciamento_horarios)
        configurarNomeHeader()
        val btnNovaMonitoria = findViewById<Button>(R.id.btnNovaMonitoria)
        val btnExcluir = findViewById<ImageButton>(R.id.btnExcluirMonitoria)
        val cardExemplo = findViewById<View>(R.id.cardMonitoriaExemplo)

        btnNovaMonitoria.setOnClickListener {
            abrirPopupCadastro(cardExemplo)
        }

        btnExcluir.setOnClickListener {
            excluirMonitoriaSimulada(cardExemplo)
        }

        val btnLivro = findViewById<ImageButton>(R.id.btnNavLivro)
        val btnPrancheta = findViewById<ImageButton>(R.id.btnNavPrancheta)
        val btnChapeu = findViewById<ImageButton>(R.id.btnNavChapeu)
        val btnHome = findViewById<ImageButton>(R.id.btnNavHomeAdmGH)

        btnLivro.setOnClickListener {
            startActivity(Intent(this, MateriaisAdmActivity::class.java))
        }

        btnPrancheta.setOnClickListener {
            startActivity(Intent(this, RegistroMonitoriaActivity::class.java))
        }

        btnChapeu.setOnClickListener {
            startActivity(Intent(this, GerenMonitoresActivity::class.java))
        }

        btnHome.setOnClickListener {
            startActivity(Intent(this, HomeAdmActivity::class.java))
        }
    }

    private fun abrirPopupCadastro(cardParaMostrar: View) {
        val mDialogView = LayoutInflater.from(this).inflate(R.layout.dialog_registrar_monitoria, null)
        val mBuilder = AlertDialog.Builder(this).setView(mDialogView)
        val mAlertDialog = mBuilder.create()

        val sDisc = mDialogView.findViewById<Spinner>(R.id.spinnerDisc)
        val sMon = mDialogView.findViewById<Spinner>(R.id.spinnerMonitor)
        val sSala = mDialogView.findViewById<Spinner>(R.id.spinnerSala)
        val btnSalvar = mDialogView.findViewById<Button>(R.id.btnSalvarNovaMon)
        val btnFechar = mDialogView.findViewById<ImageButton>(R.id.btnFecharPopup)

        val listaDisciplinas = arrayOf("Desenvolvimento Mobile", "Requisitos e Mod de Sistemas")
        val listaMonitores = arrayOf("Francisco Inácio", "Moisés da Costa")
        val listaSalas = arrayOf("Bloco C - C26", "Bloco B - B12")

        sDisc.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listaDisciplinas)
        sMon.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listaMonitores)
        sSala.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listaSalas)

        btnSalvar.setOnClickListener {
            val editData = mDialogView.findViewById<TextInputEditText>(R.id.editData)
            val editHoraIni = mDialogView.findViewById<TextInputEditText>(R.id.editHoraIni)
            val editHoraFim = mDialogView.findViewById<TextInputEditText>(R.id.editHoraFim)

            val dataDigitada = editData.text.toString()
            val hIni = editHoraIni.text.toString()
            val hFim = editHoraFim.text.toString()

            findViewById<TextView>(R.id.txtDisciplinaCard).text = sDisc.selectedItem.toString()
            findViewById<TextView>(R.id.txtMonitorCard).text = sMon.selectedItem.toString()
            findViewById<TextView>(R.id.txtHorarioSalaCard).text = "$hIni - $hFim | ${sSala.selectedItem}"
            findViewById<TextView>(R.id.txtDataCard).text = dataDigitada.replace("/", "\n")

            cardParaMostrar.visibility = View.VISIBLE
            mAlertDialog.dismiss()
            Toast.makeText(this, "Monitoria agendada!", Toast.LENGTH_SHORT).show()
        }

        btnFechar.setOnClickListener { mAlertDialog.dismiss() }
        mAlertDialog.show()
    }

    private fun excluirMonitoriaSimulada(cardParaEsconder: View) {
        val confirmView = LayoutInflater.from(this).inflate(R.layout.dialog_confirmacao, null)
        val mBuilder = AlertDialog.Builder(this).setView(confirmView)
        val mAlertDialog = mBuilder.show()

        val txtMensagem = confirmView.findViewById<TextView>(R.id.txtMensagemDialog)
        val nomeDisciplina = findViewById<TextView>(R.id.txtDisciplinaCard).text

        txtMensagem.text = "Tem certeza que quer excluir a Monitoria de $nomeDisciplina?"

        confirmView.findViewById<Button>(R.id.btnConfirmarAcao).setOnClickListener {
            cardParaEsconder.visibility = View.GONE
            mAlertDialog.dismiss()
            Toast.makeText(this, "Monitoria removida!", Toast.LENGTH_SHORT).show()
        }

        confirmView.findViewById<Button>(R.id.btnCancelarAcao).setOnClickListener {
            mAlertDialog.dismiss()
        }
    }

}