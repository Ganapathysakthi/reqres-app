package com.example.reqresapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.reqresapp.viewmodel.UserViewModel

@Composable
fun UserListScreen(viewModel: UserViewModel) {
    var query by remember { mutableStateOf("") }
    val users by viewModel.search(query).collectAsState()

    Column {
        OutlinedTextField(
            value = query, onValueChange = { query = it },
            label = { Text("Search by name/email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        )
        Divider()
        LazyColumn {
            items(users) { user ->
                ListItem(
                    leadingContent = {
                        Image(
                            painter = rememberAsyncImagePainter(user.avatar),
                            contentDescription = null,
                            modifier = Modifier.size(48.dp).clip(CircleShape)
                        )
                    },
                    headlineContent = { Text("${user.firstName} ${user.lastName}") },
                    supportingContent = { Text(user.email) }
                )
                Divider()
            }
        }
    }
}