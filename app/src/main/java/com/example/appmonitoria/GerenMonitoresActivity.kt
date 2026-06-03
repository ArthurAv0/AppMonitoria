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

class GerenMonitoresActivity : BaseActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_geren_monitores)
        configurarNomeHeader()
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrarMonitor)
        val btnExcluir = findViewById<ImageButton>(R.id.btnExcluirMonitor)
        val cardSimulado = findViewById<View>(R.id.cardMonitorExemplo)

        btnCadastrar.setOnClickListener {
            val mDialogView = LayoutInflater.from(this).inflate(R.layout.dialog_cadastrar_monitor, null)
            val mBuilder = AlertDialog.Builder(this).setView(mDialogView)
            val mAlertDialog = mBuilder.create()

            val sDisc = mDialogView.findViewById<Spinner>(R.id.spinnerDiscMon)
            sDisc.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, arrayOf("Desenvolvimento Mobile", "Redes", "Web"))

            mDialogView.findViewById<Button>(R.id.btnSalvarMonitor).setOnClickListener {
                findViewById<TextView>(R.id.txtNomeMonitorEx).text = mDialogView.findViewById<TextInputEditText>(R.id.editNomeMon).text.toString()
                findViewById<TextView>(R.id.txtDisciplinaMonEx).text = sDisc.selectedItem.toString()
                findViewById<TextView>(R.id.txtMatriculaMonEx).text = mDialogView.findViewById<TextInputEditText>(R.id.editMatriculaMon).text.toString()

                cardSimulado.visibility = View.VISIBLE
                mAlertDialog.dismiss()
                Toast.makeText(this, "Monitor cadastrado!", Toast.LENGTH_SHORT).show()
            }

            mDialogView.findViewById<ImageButton>(R.id.btnFecharPopMon).setOnClickListener { mAlertDialog.dismiss() }
            mAlertDialog.show()
        }

        btnExcluir.setOnClickListener {
            val confirmView = LayoutInflater.from(this).inflate(R.layout.dialog_confirmacao, null)
            val mBuilder = AlertDialog.Builder(this).setView(confirmView)
            val mAlertDialog = mBuilder.show()

            val txtMensagem = confirmView.findViewById<TextView>(R.id.txtMensagemDialog)
            val nomeMonitor = findViewById<TextView>(R.id.txtNomeMonitorEx).text
            txtMensagem.text = "Tem certeza que quer excluir $nomeMonitor?"

            confirmView.findViewById<Button>(R.id.btnConfirmarAcao).setOnClickListener {
                cardSimulado.visibility = View.GONE
                mAlertDialog.dismiss()
                Toast.makeText(this, "Monitor removido!", Toast.LENGTH_SHORT).show()
            }

            confirmView.findViewById<Button>(R.id.btnCancelarAcao).setOnClickListener { mAlertDialog.dismiss() }
        }

        val btnLivro = findViewById<ImageButton>(R.id.btnNavLivro)
        val btnPrancheta = findViewById<ImageButton>(R.id.btnNavPrancheta)
        val btnCalendario = findViewById<ImageButton>(R.id.btnNavCalendario)
        val btnHome = findViewById<ImageButton>(R.id.btnNavHomeMonitor)

        btnLivro.setOnClickListener {
            startActivity(Intent(this, MateriaisAdmActivity::class.java))
        }

        btnPrancheta.setOnClickListener {
            startActivity(Intent(this, RegistroMonitoriaActivity::class.java))
        }

        btnCalendario.setOnClickListener {
            startActivity(Intent(this, GerenciamentoHorariosActivity::class.java))
        }

        btnHome.setOnClickListener {
            startActivity(Intent(this, HomeAdmActivity::class.java))
        }
    }

}