package com.example.camisas_api.model.dto

import com.google.gson.annotations.SerializedName

data class CamisasDto(
    val id: Int,
    val nombre: String,
    val talla: String,
    val color: String,
    val precio: Double,
    // El nombre del campo en el JSON es probablemente "tipoId", 
    // pero usamos SerializedName para estar seguros.
    @SerializedName("tipoId")
    val tipoId: Long? = null
)
