package com.example.a209532_khairunyasminnabila_drnorizal_project2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "thrift_items")
data class ThriftItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val imageRes: Int,
    val name: String,
    val price: String,
    val category: String,
    val condition: String,
    val size: String
)