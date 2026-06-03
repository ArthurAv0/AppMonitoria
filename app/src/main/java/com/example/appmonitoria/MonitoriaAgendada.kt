package com.example.appmonitoria

data class MonitoriaAgendada(
    val disciplina: String = "",
    val data: String = "", // O Firebase vai mandar algo como "05/Abril"
    val horario: String = "",
    val sala: String = ""
)