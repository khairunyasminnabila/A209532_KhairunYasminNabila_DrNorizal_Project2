package com.example.a209532_khairunyasminnabila_drnorizal_project2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ThriftItem::class], version = 1, exportSchema = false)
abstract class ThriftDatabase : RoomDatabase() {
    abstract fun thriftDao(): ThriftDao

    companion object {
        @Volatile
        private var INSTANCE: ThriftDatabase? = null

        fun getDatabase(context: Context): ThriftDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ThriftDatabase::class.java,
                    "thrift_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}