package com.example.a209532_khairunyasminnabila_drnorizal_project2.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.ThriftDatabase
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.ThriftRepository

class ThriftViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ThriftViewModel::class.java)) {
            val database = ThriftDatabase.getDatabase(context)
            val repository = ThriftRepository(database.thriftDao())
            @Suppress("UNCHECKED_CAST")
            return ThriftViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}