package com.example.vaultx.viewmodel

import com.example.vaultx.model.Document

sealed interface DocumentUiState {

    data object Loading : DocumentUiState

    data class Success(
        val documents: List<Document>
    ) : DocumentUiState

    data class Error(
        val message: String
    ) : DocumentUiState
}