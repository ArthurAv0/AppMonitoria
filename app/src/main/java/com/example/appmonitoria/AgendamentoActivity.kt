package com.example.appmonitoria

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class AgendamentoActivity : AppCompatActivity() {
    private var estaAgendado = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agendamento)

        val btnVoltar = findViewById<ImageButton>(R.id.btnVoltarAgendamento)
        val btnAgendar = findViewById<Button>(R.id.btnConfirmarAgendamento)
        val btnEAD = findViewById<Button>(R.id.btnEAD)
        val card1 = findViewById<MaterialCardView>(R.id.cardMonitor1)
        val card2 = findViewById<MaterialCardView>(R.id.cardMonitor2)
        val acessarMateriais = findViewById<Button>(R.id.btnAcessarMateriais)

        btnVoltar.setOnClickListener {
            val intent = Intent(this, DisciplinasActivity::class.java)
            startActivity(intent)
            finish()
        }

        card1.setOnClickListener {
            card1.strokeWidth = 6
            card2.strokeWidth = 0
            btnEAD.isEnabled = true
            btnEAD.alpha = 1.0f // Visível
        }

        card2.setOnClickListener {
            card2.strokeWidth = 6
            card1.strokeWidth = 0
            btnEAD.isEnabled = false
            btnEAD.alpha = 0.3f // Cinzento
        }

        btnAgendar.setOnClickListener {
            val mDialogView = LayoutInflater.from(this).inflate(R.layout.dialog_confirmacao, null)
            val mBuilder = AlertDialog.Builder(this).setView(mDialogView)
            val mAlertDialog = mBuilder.show()

            val txtMensagem = mDialogView.findViewById<TextView>(R.id.txtMensagemDialog)

            if (estaAgendado) {
                txtMensagem.text = "Tem certeza que quer cancelar seu agendamento?"
            } else {
                txtMensagem.text = "Tem certeza que quer agendar a monitoria?"
            }

            mDialogView.findViewById<Button>(R.id.btnConfirmarAcao).setOnClickListener {
                estaAgendado = !estaAgendado
                atualizarBotaoAgendamento(btnAgendar)
                mAlertDialog.dismiss()
            }

            mDialogView.findViewById<Button>(R.id.btnCancelarAcao).setOnClickListener {
                mAlertDialog.dismiss()
            }
        }

        acessarMateriais.setOnClickListener {
            val intent = Intent(this, MateriaisActivity::class.java)
            startActivity(intent)
        }

    }
    private fun atualizarBotaoAgendamento(btn: Button) {
        if (estaAgendado) {
            btn.text = "Cancelar Agendamento"
            btn.setBackgroundColor(android.graphics.Color.RED)
        } else {
            btn.text = "Agendar Monitoria"
            btn.setBackgroundColor(android.graphics.Color.parseColor("#333333"))
        }
    }
}