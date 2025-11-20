package com.example.camisas_api.model.domain

data class Camisa(
    val id: Int,
    val nombre: String,
    val talla: String,
    val color: String,
    val precio: Double,
    val tipoId: Long
)
