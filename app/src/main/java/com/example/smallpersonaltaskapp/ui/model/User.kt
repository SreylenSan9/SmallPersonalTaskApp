package com.example.smallpersonaltaskapp.ui.model

data class User(
    val id : Int,
    val fullName : String,
    val email:String,
    val password : String,
    val profileImageUri: String? = null
)
