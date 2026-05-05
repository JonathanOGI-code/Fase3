package com.example.fase3app.model

data class Service(
    val id: Int,
    val title: String,
    val shortDescription: String,
    val longDescription: String,
    val category: String,
    val estimatedTime: String,
    val priority: String
)