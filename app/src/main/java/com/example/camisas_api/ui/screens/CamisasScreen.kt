
package com.example.camisas_api.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.camisas_api.ViewModel.CamisaViewModel
import com.example.camisas_api.model.domain.Camisa
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CamisasScreen(navController: NavController, viewModel: CamisaViewModel = hiltViewModel()) {
    val camisas by viewModel.camisas.observeAsState(emptyList())

    // State for the dialog visibility
    var showDialog by remember { mutableStateOf(false) }

    // State for the input fields
    var nombre by remember { mutableStateOf("") }
    var talla by remember { mutableStateOf("") }
    var color by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    // State to track the camisa being edited
    var selectedCamisa by remember { mutableStateOf<Camisa?>(null) }

    // Function to reset all input fields and close the dialog
    fun clearAndCloseDialog() {
        nombre = ""
        talla = ""
        color = ""
        precio = ""
        selectedCamisa = null
        showDialog = false
    }

    // Effect to load camisas initially
    LaunchedEffect(Unit) {
        viewModel.loadCamisas()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestión de Camisas") },
                actions = {
                    IconButton(onClick = {
                        FirebaseAuth.getInstance().signOut()
                        navController.navigate("login") {
                            popUpTo("home") { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Cerrar Sesión")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                selectedCamisa = null // Ensure we are in 'add' mode
                nombre = ""
                talla = ""
                color = ""
                precio = ""
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Camisa")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(camisas) { camisa ->
                CamisaCard(
                    camisa = camisa,
                    onEdit = {
                        selectedCamisa = it
                        nombre = it.nombre
                        talla = it.talla
                        color = it.color
                        precio = it.precio.toString()
                        showDialog = true
                    },
                    onDelete = { viewModel.deleteCamisa(it.id) }
                )
            }
        }
    }

    if (showDialog) {
        EditCamisaDialog(
            nombre = nombre,
            onNombreChange = { nombre = it },
            talla = talla,
            onTallaChange = { talla = it },
            color = color,
            onColorChange = { color = it },
            precio = precio,
            onPrecioChange = { precio = it },
            isEditing = selectedCamisa != null,
            onSaveClick = {
                val camisaToSave = Camisa(
                    id = selectedCamisa?.id ?: 0, // Use existing ID if editing
                    nombre = nombre,
                    talla = talla,
                    color = color,
                    precio = precio.toDoubleOrNull() ?: 0.0,
                    // Use tipoId from existing camisa or default to 1L for new ones
                    tipoId = selectedCamisa?.tipoId ?: 1L
                )

                if (selectedCamisa == null) {
                    viewModel.addCamisa(camisaToSave)
                } else {
                    viewModel.updateCamisa(camisaToSave)
                }
                clearAndCloseDialog()
            },
            onDismiss = { clearAndCloseDialog() }
        )
    }
}

@Composable
private fun EditCamisaDialog(
    nombre: String,
    onNombreChange: (String) -> Unit,
    talla: String,
    onTallaChange: (String) -> Unit,
    color: String,
    onColorChange: (String) -> Unit,
    precio: String,
    onPrecioChange: (String) -> Unit,
    isEditing: Boolean,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = if (isEditing) "Editar Camisa" else "Añadir Camisa", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = nombre,
                    onValueChange = onNombreChange,
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = talla,
                    onValueChange = onTallaChange,
                    label = { Text("Talla") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = color,
                    onValueChange = onColorChange,
                    label = { Text("Color") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = precio,
                    onValueChange = onPrecioChange,
                    label = { Text("Precio") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancelar")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = onSaveClick) {
                        Text(if (isEditing) "Actualizar" else "Añadir")
                    }
                }
            }
        }
    }
}

@Composable
private fun CamisaCard(
    camisa: Camisa,
    onEdit: (Camisa) -> Unit,
    onDelete: (Camisa) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = camisa.nombre, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Talla: ${camisa.talla}")
            Text(text = "Color: ${camisa.color}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "${camisa.precio}€", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { onDelete(camisa) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar Camisa", tint = MaterialTheme.colorScheme.error)
                }
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedButton(onClick = { onEdit(camisa) }) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar", modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Editar")
                }
            }
        }
    }
}
