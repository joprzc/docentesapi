package com.example.docentesapi.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.docentesapi.model.Materia
import com.example.docentesapi.viewmodel.DocenteViewModel

@Composable
fun DocenteScreen(viewModel: DocenteViewModel) {
    var cedula by remember { mutableStateOf("") }
    var materiaSeleccionada by remember { mutableStateOf<Int?>(null) }

    Column(modifier = Modifier.padding(70.dp, 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

        OutlinedTextField(
            value = cedula,
            onValueChange = { cedula = it },
            label = { Text("Ingrese Cédula") },
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { viewModel.buscarDocente(cedula) }) {
            Text("Buscar")
        }

        Spacer(modifier = Modifier.height(10.dp))

        viewModel.response?.data?.let { docente ->

            Text(
                text = "Docente: ${docente.nombre ?: "No disponible"}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Materias:")

            docente.materias?.forEachIndexed { index, materia ->
                Text(
                    text = materia.nombre ?: "Materia sin nombre",
                    modifier = Modifier
                        .clickable { materiaSeleccionada = index }
                        .padding(8.dp)
                )
            }

            materiaSeleccionada?.let { index ->
                docente
                    .materias
                    ?.getOrNull(index)
                    ?.estudiantes
                    ?.let { estudiantes ->

                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Estudiantes:")

                        LazyColumn{
                            items(estudiantes.size) { i ->
                                Text("- ${estudiantes[i].nombre ?: "Sin nombre"}")
                            }
                        }
                }
            }


        }





//        viewModel.docenteResponse?.let { data ->
//
////            Text(
////                text = "Docente: ${data.docente.nombres} ${data.docente.apellidos}}",
////                style = MaterialTheme.typography.titleMedium
////            )
//            data.docente?.let { docente ->
//                Text(
//                    text = "Docente: ${docente.nombres} ${docente.apellidos}",
//                    style = MaterialTheme.typography.titleMedium
//                )
//            }?: run {
//                Text(
//                    text = "Docente no encontrado",
//                    color = MaterialTheme.colorScheme.error
//                )
//            }
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            Text("Materias")
//
////            data.materias.forEachIndexed { index, materia ->
////                Text(
////                    text = materia.nombre,
////                    modifier = Modifier
////                        .clickable { materiaSeleccionada = index }
////                        .padding(vertical = 8.dp)
////                )
////            }
//            data.materias?.forEachIndexed { index, materia ->
//                Text(
//                    text = materia.nombre ?: "Materia sin nombre",
//                    modifier = Modifier
//                        .clickable { materiaSeleccionada = index }
//                        .padding( 8.dp)
//                )
//            }
//
////            materiaSeleccionada?.let { index ->
////                Spacer(modifier = Modifier.height(12.dp))
////                Text("Estudiantes:")
////
////                LazyColumn {
////                    items(data.materias[index].estudiantes.size) { i ->
////                        Text("- ${data.materias[index].estudiantes[i].nombre}")
////                    }
////                    data.materias?.get(index)?.estudiantes?.forEach { estudiante ->
////                        item {
////                            Text("- ${estudiante.nombre}")
////                        }
////                    }
////                }
////
////            }
//            materiaSeleccionada?.let { index ->
//                data.materias?.getOrNull(index)?.estudiantes?.let { estudiantes ->
//
//                    Spacer(modifier = Modifier.height(12.dp))
//                    Text("Estudiantes:")
//
//                    LazyColumn {
//                        items(estudiantes.size) { i ->
//                            Text("- ${estudiantes[i].nombre ?: "Sin mobre"}")
//                        }
//                    }
//
//                }
//
//            }
//
//
//
//        }
//
//        if (viewModel.error.isNotEmpty()) {
//            Text(viewModel.error, color = MaterialTheme.colorScheme.error)
//        }

    }
}