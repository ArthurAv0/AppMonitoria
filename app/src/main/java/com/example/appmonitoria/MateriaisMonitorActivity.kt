package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MateriaisMonitorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_materiais_monitor)

        val btnAdd = findViewById<Button>(R.id.btnAddMaterial)
        val cardSimulado = findViewById<View>(R.id.cardNovoMaterial)
        val txtVazio = findViewById<TextView>(R.id.txtVazio)
        val btnExcluir = findViewById<ImageButton>(R.id.btnExcluirMaterial)

        // Navegação barra inferior - Home
        findViewById<ImageButton>(R.id.btnNavHomeMonitor).setOnClickListener {
            val intent = Intent(this, HomeMonitorActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        // Navegação barra inferior - Presença
        findViewById<ImageButton>(R.id.btnNavPresenca).setOnClickListener {
            startActivity(Intent(this, ListaPresencaActivity::class.java))
        }

        // =========================================================================
        // CORRIGIDO: Agora abrindo o nosso DialogFragment customizado e seguro!
        // =========================================================================
        btnAdd.setOnClickListener {
            val dialogFragment = UploadMaterialDialogFragment()
            // Mostra o pop-up na tela usando o gerenciador de fragments do Android
            dialogFragment.show(supportFragmentManager, "UploadMaterialDialog")
        }

        // Botão de Excluir (Mantido com o seu simulado por enquanto)
        btnExcluir.setOnClickListener {
            val mDialogView = LayoutInflater.from(this).inflate(R.layout.dialog_confirmacao, null)
            val mBuilder = AlertDialog.Builder(this).setView(mDialogView)
            val mAlertDialog = mBuilder.show()

            val txtMensagem = mDialogView.findViewById<TextView>(R.id.txtMensagemDialog)
            txtMensagem.text = "Tem certeza que quer excluir este arquivo?"

            mDialogView.findViewById<Button>(R.id.btnConfirmarAcao).setOnClickListener {
                cardSimulado.visibility = View.GONE
                txtVazio.visibility = View.VISIBLE

                mAlertDialog.dismiss()
                Toast.makeText(this, "Material excluído!", Toast.LENGTH_SHORT).show()
            }

            mDialogView.findViewById<Button>(R.id.btnCancelarAcao).setOnClickListener {
                mAlertDialog.dismiss()
            }
        }
    }
}