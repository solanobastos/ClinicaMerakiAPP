package com.example.clinicamerakiapp.model

data class Atendimento(
    val horario: String,
    val paciente: String,
    val especialidade: String,
    val status: String
)