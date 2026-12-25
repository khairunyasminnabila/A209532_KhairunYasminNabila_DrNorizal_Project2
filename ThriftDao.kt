package com.example.a209532_khairunyasminnabila_drnorizal_project2.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ThriftDao {
    @Insert
    suspend fun insertItem(item: ThriftItem)

    @Query("SELECT * FROM thrift_items ORDER BY id DESC")
    fun getAllItems(): Flow<List<ThriftItem>>

    @Query("DELETE FROM thrift_items WHERE id = :itemId")
    suspend fun deleteItemById(itemId: Int)
}