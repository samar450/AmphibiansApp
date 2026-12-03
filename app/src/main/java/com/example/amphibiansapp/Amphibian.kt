package com.example.amphibiansapp

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class Amphibian(
    val name: String,
    val type: String,
    val description: String,
    @SerialName("img_src")
    val imgSrc: String
)