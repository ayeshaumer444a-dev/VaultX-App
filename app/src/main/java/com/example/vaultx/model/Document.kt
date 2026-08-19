package com.example.vaultx.model

data class Document(
    val id: Int,
    val title: String,
    val documentType: String,
    val dateAdded: String,
    val status: String
)