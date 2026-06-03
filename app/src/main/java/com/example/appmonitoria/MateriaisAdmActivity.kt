package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MateriaisAdmActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_materiais_adm)

        val btnAdd = findViewById<Button>(R.id.btnAddMaterialAdm)
        val cardSimulado = findViewById<View>(R.id.cardMaterialExemplo)
        val btnExcluir = findViewById<ImageButton>(R.id.btnExcluirMaterialAdm)

        btnAdd.setOnClickListener {
            val view = LayoutInflater.from(this).inflate(R.layout.dialog_adicionar_material, null)
            val dialog = AlertDialog.Builder(this).setView(view).show()

            view.findViewById<Button>(R.id.btnSalvarMaterial).setOnClickListener {
                cardSimulado.visibility = View.VISIBLE
                dialog.dismiss()
                Toast.makeText(this, "Material adicionado!", Toast.LENGTH_SHORT).show()
            }
        }

        btnExcluir.setOnClickListener {
            val confirmView = LayoutInflater.from(this).inflate(R.layout.dialog_confirmacao, null)
            val dialog = AlertDialog.Builder(this).setView(confirmView).show()

            confirmView.findViewById<TextView>(R.id.txtMensagemDialog).text = "Excluir este material?"

            confirmView.findViewById<Button>(R.id.btnConfirmarAcao).setOnClickListener {
                cardSimulado.visibility = View.GONE
                dialog.dismiss()
                Toast.makeText(this, "Removido!", Toast.LENGTH_SHORT).show()
            }
            confirmView.findViewById<Button>(R.id.btnCancelarAcao).setOnClickListener { dialog.dismiss() }
        }
        val btnHome = findViewById<ImageButton>(R.id.btnNavHomeAdmGH)
        val btnPrancheta = findViewById<ImageButton>(R.id.btnNavPrancheta)
        val btnChapeu = findViewById<ImageButton>(R.id.btnNavChapeu)
        val btnCalendario = findViewById<ImageButton>(R.id.btnNavCalendario)

        btnPrancheta.setOnClickListener {
            startActivity(Intent(this, RegistroMonitoriaActivity::class.java))
        }

        btnHome.setOnClickListener {
            startActivity(Intent(this, HomeAdmActivity::class.java))
        }

        btnChapeu.setOnClickListener {
            startActivity(Intent(this, GerenMonitoresActivity::class.java))
        }

        btnCalendario.setOnClickListener {
            startActivity(Intent(this, GerenciamentoHorariosActivity::class.java))
        }
    }
}