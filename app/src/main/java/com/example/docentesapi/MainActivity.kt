package com.example.docentesapi

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.docentesapi.ui.theme.screens.DocenteScreen
import com.example.docentesapi.ui.theme.DocentesapiTheme
import com.example.docentesapi.viewmodel.DocenteViewModel


//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.style.TextDirection.Companion.Content
//import androidx.compose.ui.tooling.preview.Preview


class MainActivity : ComponentActivity() {

//  trabajar con
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DocentesapiTheme {
                val viewModel: DocenteViewModel = viewModel()
                DocenteScreen(viewModel)
            }
        }

//        enableEdgeToEdge()
//        setContent {
//            DocentesapiTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    setTheme(R.style.Theme_Docentesapi)
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    DocentesapiTheme {
//        Greeting("Android")
//    }
//}