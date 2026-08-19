package com.example.vaultx.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vaultx.model.Document
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DocumentViewModel : ViewModel() {

    // UI ki current state
    private val _uiState =
        MutableStateFlow<DocumentUiState>(
            DocumentUiState.Loading
        )

    // UI sirf StateFlow ko observe karegi
    val uiState: StateFlow<DocumentUiState> =
        _uiState.asStateFlow()


    // Hamare sample documents
    private val allDocuments = listOf(

        Document(
            id = 1,
            title = "CNIC",
            documentType = "CNIC",
            dateAdded = "August 10, 2026",
            status = "Secure"
        ),

        Document(
            id = 2,
            title = "University Student Card",
            documentType = "University Card",
            dateAdded = "August 11, 2026",
            status = "Secure"
        ),

        Document(
            id = 3,
            title = "Android Development Certificate",
            documentType = "Certificate",
            dateAdded = "August 12, 2026",
            status = "Verified"
        ),

        Document(
            id = 4,
            title = "Semester Transcript",
            documentType = "Transcript",
            dateAdded = "August 13, 2026",
            status = "Secure"
        ),

        Document(
            id = 5,
            title = "Internship Certificate",
            documentType = "Certificate",
            dateAdded = "August 14, 2026",
            status = "Verified"
        )
    )


    // App start hote hi documents load honge
    init {
        loadDocuments()
    }


    // Documents load karne ka function
//    fun loadDocuments() {
//
//        // Pehle Loading state
//        _uiState.value = DocumentUiState.Loading
//
//        viewModelScope.launch {
//
//            // Real API/database ki jagah
//            // abhi 2 seconds ka loading effect
//            delay(2000)
//
//            // Loading ke baad Success
//            _uiState.value =
//                DocumentUiState.Success(
//                    documents = allDocuments
//                )
//        }
//    }
    private fun loadDocuments() {

        _uiState.value = DocumentUiState.Loading

        viewModelScope.launch {

            delay(2000)

            _uiState.value = DocumentUiState.Error(
                message = "Unable to load documents"
            )
        }
    }



    // Retry button ke liye
    fun retry() {

        _uiState.value = DocumentUiState.Loading

        viewModelScope.launch {

            delay(1000)

            _uiState.value = DocumentUiState.Success(
                documents = allDocuments
            )
        }
    }
    fun searchDocuments(query: String) {

        val currentState = _uiState.value

        if (currentState !is DocumentUiState.Success) {
            return
        }

        if (query.isBlank()) {

            _uiState.value =
                DocumentUiState.Success(
                    documents = allDocuments
                )

            return
        }

        val filteredDocuments =
            allDocuments.filter { document ->

                document.title.contains(
                    query,
                    ignoreCase = true
                ) ||
                        document.documentType.contains(
                            query,
                            ignoreCase = true
                        )
            }

        _uiState.value =
            DocumentUiState.Success(
                documents = filteredDocuments
            )
    }
}