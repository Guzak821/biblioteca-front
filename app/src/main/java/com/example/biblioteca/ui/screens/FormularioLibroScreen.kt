package com.example.biblioteca.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.biblioteca.data.model.Libro
import com.example.biblioteca.ui.viewmodel.LibroViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioLibroScreen(
    viewModel: LibroViewModel,
    libroExistente: Libro?,
    onGuardadoExitoso: () -> Unit,
    onCancelar: () -> Unit
) {
    var titulo by remember { mutableStateOf(libroExistente?.titulo ?: "") }
    var autor by remember { mutableStateOf(libroExistente?.autor ?: "") }
    var isbn by remember { mutableStateOf(libroExistente?.isbn ?: "") }
    var anio by remember { mutableStateOf(libroExistente?.anioPublicacion?.toString() ?: "") }
    var cantidad by remember { mutableStateOf(libroExistente?.cantidadDisponible?.toString() ?: "") }

    var errorTitulo by remember { mutableStateOf<String?>(null) }
    var errorAutor by remember { mutableStateOf<String?>(null) }
    var errorIsbn by remember { mutableStateOf<String?>(null) }
    var errorAnio by remember { mutableStateOf<String?>(null) }
    var errorCantidad by remember { mutableStateOf<String?>(null) }

    val cargando by viewModel.cargando
    val error by viewModel.error
    val operacionExitosa by viewModel.operacionExitosa

    LaunchedEffect(operacionExitosa) {
        if (operacionExitosa) {
            viewModel.resetOperacionExitosa()
            onGuardadoExitoso()
        }
    }

    fun validar(): Boolean {
        var valido = true

        errorTitulo = if (titulo.trim().length < 2) {
            valido = false; "El título debe tener al menos 2 caracteres"
        } else null

        errorAutor = if (autor.trim().length < 2) {
            valido = false; "El autor debe tener al menos 2 caracteres"
        } else null

        errorIsbn = if (isbn.trim().length < 5) {
            valido = false; "El ISBN debe tener al menos 5 caracteres"
        } else null

        val anioInt = anio.toIntOrNull()
        errorAnio = if (anioInt == null || anioInt < 1000 || anioInt > 2100) {
            valido = false; "Ingresa un año válido (ej. 2023)"
        } else null

        val cantidadInt = cantidad.toIntOrNull()
        errorCantidad = if (cantidadInt == null || cantidadInt < 0) {
            valido = false; "Ingresa una cantidad numérica válida"
        } else null

        return valido
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (libroExistente == null) "Agregar libro" else "Editar libro") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título") },
                isError = errorTitulo != null,
                supportingText = { errorTitulo?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = autor,
                onValueChange = { autor = it },
                label = { Text("Autor") },
                isError = errorAutor != null,
                supportingText = { errorAutor?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = isbn,
                onValueChange = { isbn = it },
                label = { Text("ISBN") },
                isError = errorIsbn != null,
                supportingText = { errorIsbn?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = anio,
                onValueChange = { anio = it.filter { c -> c.isDigit() } },
                label = { Text("Año de publicación") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = errorAnio != null,
                supportingText = { errorAnio?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it.filter { c -> c.isDigit() } },
                label = { Text("Cantidad disponible") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = errorCantidad != null,
                supportingText = { errorCantidad?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            error?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.align(androidx.compose.ui.Alignment.CenterHorizontally))
            } else {
                Row(modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = onCancelar,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancelar")
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Button(
                        onClick = {
                            if (validar()) {
                                val libro = Libro(
                                    id = libroExistente?.id,
                                    titulo = titulo.trim(),
                                    autor = autor.trim(),
                                    isbn = isbn.trim(),
                                    anioPublicacion = anio.toInt(),
                                    cantidadDisponible = cantidad.toInt()
                                )
                                viewModel.guardarLibro(libro)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Guardar")
                    }
                }
            }
        }
    }
}
