package com.example.a209532_khairunyasminnabila_drnorizal_project2.data

import kotlinx.coroutines.flow.Flow

class ThriftRepository(private val thriftDao: ThriftDao) {
    val allItems: Flow<List<ThriftItem>> = thriftDao.getAllItems()

    suspend fun insert(item: ThriftItem) {
        thriftDao.insertItem(item)
    }
}