package com.example.vaultx.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vaultx.components.DocumentCard
import com.example.vaultx.model.Document
import com.example.vaultx.viewmodel.DocumentUiState
import com.example.vaultx.viewmodel.DocumentViewModel

@Composable
fun DashboardScreen(
    viewModel: DocumentViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {

        is DocumentUiState.Loading -> {
            LoadingScreen()
        }

        is DocumentUiState.Success -> {
            DashboardContent(
                documents = state.documents,
                onSearch = { query ->
                    viewModel.searchDocuments(query)
                }
            )
        }

        is DocumentUiState.Error -> {
            ErrorScreen(
                message = state.message,
                onRetry = {
                    viewModel.retry()
                }
            )
        }
    }
}


@Composable
private fun DashboardContent(
    documents: List<Document>,
    onSearch: (String) -> Unit
) {

    var searchQuery by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {

        Spacer(
            modifier = Modifier.height(45.dp)
        )

        // Main Heading
        Text(
            text = "VaultX",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        // Subtitle
        Text(
            text = "Your documents, safe & organized",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { query ->
                searchQuery = query
                onSearch(query)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            singleLine = true,
            placeholder = {
                Text(
                    text = "Search documents...",
                    fontSize = 15.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = MaterialTheme.colorScheme.secondary
                )
            },
            shape = MaterialTheme.shapes.medium,
            colors = TextFieldDefaults.colors(
                focusedContainerColor =
                    MaterialTheme.colorScheme.surface,

                unfocusedContainerColor =
                    MaterialTheme.colorScheme.surface,

                disabledContainerColor =
                    MaterialTheme.colorScheme.surface,

                focusedIndicatorColor =
                    MaterialTheme.colorScheme.primary,

                unfocusedIndicatorColor =
                    MaterialTheme.colorScheme.outline
            )
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        // Documents Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "My Documents",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "${documents.size}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = "Stored securely in your digital locker",
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        // Documents
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(
                bottom = 24.dp
            )
        ) {

            items(
                items = documents,
                key = { document ->
                    document.id
                }
            ) { document ->

                DocumentCard(
                    document = document
                )
            }
        }
    }
}