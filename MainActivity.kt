package com.example.a209532_khairunyasminnabila_drnorizal_project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.a209532_khairunyasminnabila_drnorizal_project2.ui.ThriftNavGraph
import com.example.a209532_khairunyasminnabila_drnorizal_project2.viewmodel.ThriftViewModel
import com.example.a209532_khairunyasminnabila_drnorizal_project2.viewmodel.ThriftViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    val viewModel: ThriftViewModel = viewModel(
                        factory = ThriftViewModelFactory(applicationContext)
                    )
                    ThriftNavGraph(navController = navController, viewModel = viewModel)
                }
            }
        }
    }
}