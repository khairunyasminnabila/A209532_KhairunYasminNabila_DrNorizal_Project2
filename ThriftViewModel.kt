package com.example.a209532_khairunyasminnabila_drnorizal_project2.viewmodel

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a209532_khairunyasminnabila_drnorizal_project2.api.ApiClient
import com.example.a209532_khairunyasminnabila_drnorizal_project2.api.OverpassElement
import com.example.a209532_khairunyasminnabila_drnorizal_project2.api.OverpassTags
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.CommunityItem
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.CommunityRepository
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.ThriftItem
import com.example.a209532_khairunyasminnabila_drnorizal_project2.data.ThriftRepository
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ThriftViewModel(
    private val repository: ThriftRepository,
    private val communityRepo: CommunityRepository = CommunityRepository()
) : ViewModel() {

    val thriftItems: StateFlow<List<ThriftItem>> = repository.allItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val communityItems: StateFlow<List<CommunityItem>> = communityRepo.getCommunityItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _nearbyShops = MutableStateFlow<List<OverpassElement>>(emptyList())
    val nearbyShops: StateFlow<List<OverpassElement>> = _nearbyShops

    private val _currentLocation = MutableStateFlow<android.location.Location?>(null)
    val currentLocation: StateFlow<android.location.Location?> = _currentLocation

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    var savedItemIds by mutableStateOf(setOf<Int>())
        private set

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation(context: Context, onDone: (Double, Double) -> Unit) {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                _currentLocation.value = location
                onDone(location.latitude, location.longitude)
            } else {
                onDone(3.139, 101.687)
            }
        }.addOnFailureListener {
            onDone(3.139, 101.687)
        }
    }

    fun findNearbyThriftShops(lat: Double, lon: Double) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val query = "[out:json];node[\"shop\"~\"second_hand|charity\"](around:10000,$lat,$lon);out;"
                val response = ApiClient.api.findThriftShops(query)
                if (response.elements.isNotEmpty()) {
                    _nearbyShops.value = response.elements
                } else {
                    _nearbyShops.value = demoShops(lat, lon)
                }
            } catch (e: Exception) {
                _nearbyShops.value = demoShops(lat, lon)
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun demoShops(lat: Double, lon: Double): List<OverpassElement> {
        return listOf(
            OverpassElement(
                id = 1,
                type = "node",
                lat = lat + 0.01,
                lon = lon + 0.01,
                tags = OverpassTags(
                    name = "Preloved Corner Thrift Store",
                    shop = "second_hand",
                    street = "Jalan Ampang",
                    city = "Kuala Lumpur",
                    opening_hours = "Mo-Sa 10:00-19:00"
                )
            ),
            OverpassElement(
                id = 2,
                type = "node",
                lat = lat - 0.01,
                lon = lon - 0.01,
                tags = OverpassTags(
                    name = "Vintage Finds Charity Shop",
                    shop = "charity",
                    street = "Jalan Bukit Bintang",
                    city = "Kuala Lumpur",
                    opening_hours = "Tu-Su 11:00-20:00"
                )
            ),
            OverpassElement(
                id = 3,
                type = "node",
                lat = lat + 0.02,
                lon = lon - 0.01,
                tags = OverpassTags(
                    name = "Eco Thrift Hub",
                    shop = "second_hand",
                    street = "Jalan Sultan",
                    city = "Kuala Lumpur",
                    opening_hours = "Daily 09:00-21:00"
                )
            )
        )
    }

    fun addItem(imageRes: Int, name: String, price: String, category: String, condition: String, size: String) {
        viewModelScope.launch {
            repository.insert(
                ThriftItem(
                    imageRes = imageRes, name = name, price = price,
                    category = category, condition = condition, size = size
                )
            )
        }
    }

    fun toggleSave(id: Int) {
        savedItemIds = if (id in savedItemIds) savedItemIds - id else savedItemIds + id
    }

    fun getItemById(id: Int): ThriftItem? {
        return thriftItems.value.find { it.id == id }
    }

    fun donateItem(item: ThriftItem) {
        viewModelScope.launch {
            communityRepo.donateItem(
                CommunityItem(
                    imageRes = item.imageRes, name = item.name, price = item.price,
                    category = item.category, condition = item.condition, size = item.size
                )
            )
        }
    }
}