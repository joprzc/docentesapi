package com.example.docentesapi.model

data class DocenteData(
    val nombre: String?,
    val cedula: String?,
    val email: String?,
    val categoria: String?,
    val dedicatoria: String?,
    val materias: List<Materia>?
)