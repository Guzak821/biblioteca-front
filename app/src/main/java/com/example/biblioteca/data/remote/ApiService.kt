package com.example.biblioteca.data.remote

import com.example.biblioteca.data.model.Libro
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @GET("api/libros")
    suspend fun obtenerLibros(): Response<List<Libro>>

    @GET("api/libros/{id}")
    suspend fun obtenerLibro(@Path("id") id: Int): Response<Libro>

    @POST("api/libros")
    suspend fun crearLibro(@Body libro: Libro): Response<Libro>

    @PUT("api/libros/{id}")
    suspend fun actualizarLibro(@Path("id") id: Int, @Body libro: Libro): Response<Libro>

    @DELETE("api/libros/{id}")
    suspend fun eliminarLibro(@Path("id") id: Int): Response<Unit>
}
