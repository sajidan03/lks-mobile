package com.example.lks_jabar_sajidan_smk_ypc

data class LoginResponse(
    val message: String,
    val error: String,
    val data: DataUser?
)
data class DataUser(
    val token: String,
)
