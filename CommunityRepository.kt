package com.example.a209532_khairunyasminnabila_drnorizal_project2.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class CommunityRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val collection = firestore.collection("community_items")

    fun getCommunityItems(): Flow<List<CommunityItem>> = callbackFlow {
        val listener = collection
            .orderBy("name", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val items = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityItem::class.java)?.copy(id = doc.id)
                } ?: emptyList()
                trySend(items)
            }
        awaitClose { listener.remove() }
    }

    suspend fun donateItem(item: CommunityItem) {
        collection.add(item)
    }
}