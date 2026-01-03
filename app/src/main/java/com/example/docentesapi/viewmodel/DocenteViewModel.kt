package com.example.docentesapi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.docentesapi.data.RetrofitClient
import com.example.docentesapi.model.DocenteResponse
import androidx.compose.runtime.*
import kotlinx.coroutines.launch

class DocenteViewModel : ViewModel() {

    var response by mutableStateOf<DocenteResponse?>(null)
        private set

    var error by mutableStateOf("")

    fun buscarDocente(cedula: String) {
        viewModelScope.launch {
            try {
                val result = RetrofitClient.api.getDocente(cedula = cedula)
                response = result
//                error = ""
                println("RESPUESTA API: $result")
            } catch (e: Exception) {
                error = "Error al buscar el docente"
                println(e.message)
            }

        }
    }



//    var docenteResponse by mutableStateOf<DocenteResponse?>(null)
//        private set
//
////    var error by mutableIntStateOf()
//    var error by mutableStateOf("")
//
//    fun buscarDocente(cedula: String) {
////        viewModelScope.launch {
////            try {
////                docenteResponse = RetrofitClient.api.getDocente(cedula = cedula)
////                error = ""
////            } catch (e: Exception) {
////                error = "Error al buscar el docente"
////            }
////        }
//        viewModelScope.launch {
//            try {
//                docenteResponse = RetrofitClient.api.getDocente(cedula = cedula)
//                error = ""
//            }catch (e: Exception){
//                error = "Error al buscar docente"
//            }
//        }
//        println("RESPUESTA API: $docenteResponse")
//    }

}
