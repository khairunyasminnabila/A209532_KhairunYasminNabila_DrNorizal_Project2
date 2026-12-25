package com.example.a209532_khairunyasminnabila_drnorizal_project2.api

import retrofit2.http.GET
import retrofit2.http.Query

interface OverpassApi {
    @GET("api/interpreter")
    suspend fun findThriftShops(
        @Query("data") data: String
    ): OverpassResponse
}

data class OverpassResponse(
    val elements: List<OverpassElement> = emptyList()
)

data class OverpassElement(
    val id: Long = 0,
    val type: String = "",
    val lat: Double? = null,
    val lon: Double? = null,
    val tags: OverpassTags? = null
)

data class OverpassTags(
    val name: String? = null,
    val shop: String? = null,
    @com.google.gson.annotations.SerializedName("addr:street")
    val street: String? = null,
    @com.google.gson.annotations.SerializedName("addr:city")
    val city: String? = null,
    val phone: String? = null,
    val opening_hours: String? = null
)