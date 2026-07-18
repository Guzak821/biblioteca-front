package com.example.biblioteca.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.biblioteca.data.model.Libro
import com.example.biblioteca.data.repository.LibroRepository
import com.example.biblioteca.data.repository.ResultadoApi
import kotlinx.coroutines.launch

class LibroViewModel : ViewModel() {

    private val repository = LibroRepository()

    // Lista de libros
    private val _libros = mutableStateOf<List<Libro>>(emptyList())
    val libros: State<List<Libro>> = _libros

    // Estado de carga
    private val _cargando = mutableStateOf(false)
    val cargando: State<Boolean> = _cargando

    // Mensaje de error
    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    // Libro seleccionado para editar
    private val _libroSeleccionado = mutableStateOf<Libro?>(null)
    val libroSeleccionado: State<Libro?> = _libroSeleccionado

    // Evento de operación exitosa (para navegar de regreso)
    private val _operacionExitosa = mutableStateOf(false)
    val operacionExitosa: State<Boolean> = _operacionExitosa

    init {
        cargarLibros()
    }

    fun cargarLibros() {
        viewModelScope.launch {
            _cargando.value = true
            _error.value = null
            when (val resultado = repository.obtenerLibros()) {
                is ResultadoApi.Exito -> _libros.value = resultado.datos
                is ResultadoApi.Error -> _error.value = resultado.mensaje
            }
            _cargando.value = false
        }
    }

    fun seleccionarLibro(libro: Libro?) {
        _libroSeleccionado.value = libro
    }

    fun guardarLibro(libro: Libro) {
        viewModelScope.launch {
            _cargando.value = true
            _error.value = null
            _operacionExitosa.value = false

            val resultado = if (libro.id == null) {
                repository.crearLibro(libro)
            } else {
                repository.actualizarLibro(libro.id, libro)
            }

            when (resultado) {
                is ResultadoApi.Exito -> {
                    _operacionExitosa.value = true
                    cargarLibros()
                }
                is ResultadoApi.Error -> _error.value = resultado.mensaje
            }
            _cargando.value = false
        }
    }

    fun eliminarLibro(id: Int) {
        viewModelScope.launch {
            _cargando.value = true
            _error.value = null
            when (val resultado = repository.eliminarLibro(id)) {
                is ResultadoApi.Exito -> cargarLibros()
                is ResultadoApi.Error -> _error.value = resultado.mensaje
            }
            _cargando.value = false
        }
    }

    fun limpiarError() {
        _error.value = null
    }

    fun resetOperacionExitosa() {
        _operacionExitosa.value = false
    }
}
