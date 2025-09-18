package com.example.lks_jabar_sajidan_smk_ypc

data class AkunResponse(
    val message: String,
    val error: String,
    val data: DataProfile?
)
data class DataProfile(
    val id: Int,
    val username: String,
    val fullname: String,
    val address: String,
)
