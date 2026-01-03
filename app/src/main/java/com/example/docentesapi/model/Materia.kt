package com.example.docentesapi.model

data class Materia(
    val nombre: String?,
    val inicio: String?,
    val fin: String?,
    val carrera: String?,
    val estudiantes: List<Estudiante>?
)