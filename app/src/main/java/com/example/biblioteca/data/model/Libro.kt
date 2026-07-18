package com.example.biblioteca.data.model

import com.google.gson.annotations.SerializedName

data class Libro(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("titulo") val titulo: String,
    @SerializedName("autor") val autor: String,
    @SerializedName("isbn") val isbn: String,
    @SerializedName("anio_publicacion") val anioPublicacion: Int,
    @SerializedName("cantidad_disponible") val cantidadDisponible: Int
)
