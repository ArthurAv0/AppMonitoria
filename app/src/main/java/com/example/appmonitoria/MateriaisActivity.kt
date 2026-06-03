package com.example.appmonitoria

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MateriaisActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_materiais)

        val btnVoltar = findViewById<ImageButton>(R.id.btnVoltarMateriais)
        val btnMaterial = findViewById<Button>(R.id.btnMaterialExemplo)
        val layoutDownload = findViewById<LinearLayout>(R.id.layoutDownload)
        val progressBar = findViewById<ProgressBar>(R.id.progressDownload)

        btnVoltar.setOnClickListener {
            val intent = Intent(this, AgendamentoActivity::class.java)
            startActivity(intent)
        }

        btnMaterial.setOnClickListener {
            val mDialogView = LayoutInflater.from(this).inflate(R.layout.dialog_download, null)
            val mBuilder = AlertDialog.Builder(this).setView(mDialogView)
            val mAlertDialog = mBuilder.show()

            mDialogView.findViewById<Button>(R.id.btnDownloadConfirm).setOnClickListener {
                mAlertDialog.dismiss()
                simularDownload(layoutDownload, progressBar)
            }

            mDialogView.findViewById<Button>(R.id.btnCancelarDownload).setOnClickListener {
                mAlertDialog.dismiss()
            }
            val btnPDF = mDialogView.findViewById<Button>(R.id.btnFormatPDF)
            val btnDocx = mDialogView.findViewById<Button>(R.id.btnFormatDocx)

            btnPDF.setOnClickListener {
                btnPDF.setBackgroundColor(android.graphics.Color.BLACK)
                btnPDF.setTextColor(android.graphics.Color.WHITE)
                btnDocx.setBackgroundColor(android.graphics.Color.TRANSPARENT)
                btnDocx.setTextColor(android.graphics.Color.BLACK)
            }

            btnDocx.setOnClickListener {
                btnDocx.setBackgroundColor(android.graphics.Color.BLACK)
                btnDocx.setTextColor(android.graphics.Color.WHITE)
                btnPDF.setBackgroundColor(android.graphics.Color.TRANSPARENT)
                btnPDF.setTextColor(android.graphics.Color.BLACK)
            }
        }
    }

    private fun simularDownload(layout: View, progress: ProgressBar) {
        layout.visibility = View.VISIBLE
        var status = 0
        val handler = Handler(Looper.getMainLooper())

        Thread {
            while (status < 100) {
                status += 1
                handler.post { progress.progress = status }
                Thread.sleep(30)
            }
        }.start()
    }
}