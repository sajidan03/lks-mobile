package com.example.lks_jabar_sajidan_smk_ypc

data class DaftarResponse(
    val message: String,
    val error: String,
    val data: DataDaftar?
)
data class DataDaftar(
//    val id: Int,
////    val username: String,
////    val fullname: String,
////    val address: String,
    val token: String,
)
