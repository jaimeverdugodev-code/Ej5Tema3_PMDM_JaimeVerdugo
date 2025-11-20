package com.example.camisas_api.model.mapper

import com.example.camisas_api.model.domain.Camisa
import com.example.camisas_api.model.dto.CamisasDto

fun CamisasDto.toDomain(): Camisa {
    return Camisa(
        id = id,
        nombre = nombre,
        talla = talla,
        color = color,
        precio = precio,
        tipoId = tipoId ?: 1L // Assume a default if the API doesn't send it.
    )
}

fun Camisa.toDto(): CamisasDto {
    return CamisasDto(
        id = id,
        nombre = nombre,
        talla = talla,
        color = color,
        precio = precio,
        tipoId = tipoId
    )
}
