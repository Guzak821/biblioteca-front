package com.example.biblioteca.data.repository

import com.example.biblioteca.data.model.Libro
import com.example.biblioteca.data.remote.RetrofitInstance
import java.io.IOException

// Clase sellada para representar el resultado de cada operación
sealed class ResultadoApi<out T> {
    data class Exito<T>(val datos: T) : ResultadoApi<T>()
    data class Error(val mensaje: String) : ResultadoApi<Nothing>()
}

class LibroRepository {

    private val api = RetrofitInstance.api

    suspend fun obtenerLibros(): ResultadoApi<List<Libro>> {
        return try {
            val response = api.obtenerLibros()
            if (response.isSuccessful && response.body() != null) {
                ResultadoApi.Exito(response.body()!!)
            } else {
                ResultadoApi.Error("Error del servidor: ${response.code()}")
            }
        } catch (e: IOException) {
            ResultadoApi.Error("No hay conexión a Internet o el servidor no responde")
        } catch (e: Exception) {
            ResultadoApi.Error("Error al procesar los datos: ${e.message}")
        }
    }

    suspend fun crearLibro(libro: Libro): ResultadoApi<Libro> {
        return try {
            val response = api.crearLibro(libro)
            if (response.isSuccessful && response.body() != null) {
                ResultadoApi.Exito(response.body()!!)
            } else {
                ResultadoApi.Error("No se pudo crear el libro: ${response.code()}")
            }
        } catch (e: IOException) {
            ResultadoApi.Error("No hay conexión a Internet o el servidor no responde")
        } catch (e: Exception) {
            ResultadoApi.Error("Error al procesar los datos: ${e.message}")
        }
    }

    suspend fun actualizarLibro(id: Int, libro: Libro): ResultadoApi<Libro> {
        return try {
            val response = api.actualizarLibro(id, libro)
            if (response.isSuccessful && response.body() != null) {
                ResultadoApi.Exito(response.body()!!)
            } else {
                ResultadoApi.Error("No se pudo actualizar el libro: ${response.code()}")
            }
        } catch (e: IOException) {
            ResultadoApi.Error("No hay conexión a Internet o el servidor no responde")
        } catch (e: Exception) {
            ResultadoApi.Error("Error al procesar los datos: ${e.message}")
        }
    }

    suspend fun eliminarLibro(id: Int): ResultadoApi<Unit> {
        return try {
            val response = api.eliminarLibro(id)
            if (response.isSuccessful) {
                ResultadoApi.Exito(Unit)
            } else {
                ResultadoApi.Error("No se pudo eliminar el libro: ${response.code()}")
            }
        } catch (e: IOException) {
            ResultadoApi.Error("No hay conexión a Internet o el servidor no responde")
        } catch (e: Exception) {
            ResultadoApi.Error("Error al procesar los datos: ${e.message}")
        }
    }
}
