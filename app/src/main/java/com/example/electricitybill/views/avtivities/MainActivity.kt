package com.example.electricitybill.views.avtivities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.electricitybill.data.AppDatabase
import com.example.electricitybill.data.ElectricityRepository
import com.example.electricitybill.ui.theme.ElectricityBillTheme
import com.example.electricitybill.viewModel.MainViewModel
import com.example.electricitybill.views.screens.ElectricityApp
import dagger.hilt.android.AndroidEntryPoint
import kotlin.jvm.java

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "elec_db").build()
        val repo = ElectricityRepository(db.readingDao())
        val viewModel = MainViewModel(repo)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ElectricityApp(viewModel)
                }
            }
        }
    }
}
