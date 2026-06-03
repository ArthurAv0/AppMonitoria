package com.example.appmonitoria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MonitoriaAdapter(private val lista: List<MonitoriaAgendada>) :
    RecyclerView.Adapter<MonitoriaAdapter.MonitoriaViewHolder>() {

    // 1. Mapeia os componentes visuais do XML do card individual (item_monitoria_agendada.xml)
    class MonitoriaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtDiaNumero: TextView = view.findViewById(R.id.txtCardDiaNumero)
        val txtMesNome: TextView = view.findViewById(R.id.txtCardMesNome)
        val txtDisciplina: TextView = view.findViewById(R.id.txtCardDisciplina)
        val txtHorario: TextView = view.findViewById(R.id.txtCardHorario)
        val txtSala: TextView = view.findViewById(R.id.txtCardSala)
    }

    // 2. Infla o layout do card para cada item que aparecer na lista
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonitoriaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_monitoria_agendada, parent, false)
        return MonitoriaViewHolder(view)
    }

    // 3. Pega os dados do Firebase e joga dentro dos TextViews correspondentes
    override fun onBindViewHolder(holder: MonitoriaViewHolder, position: Int) {
        val item = lista[position]
        holder.txtDisciplina.text = item.disciplina
        holder.txtHorario.text = item.horario
        holder.txtSala.text = item.sala

        // Lógica para quebrar a data "05/Abril" e separar o número do mês
        if (item.data.contains("/")) {
            val partes = item.data.split("/")
            holder.txtDiaNumero.text = partes[0] // Ex: "05"
            holder.txtMesNome.text = partes[1]   // Ex: "Abril"
        } else {
            holder.txtDiaNumero.text = item.data
            holder.txtMesNome.text = ""
        }
    }

    // 4. Diz ao RecyclerView quantos itens a lista possui no total
    override fun getItemCount() = lista.size
}