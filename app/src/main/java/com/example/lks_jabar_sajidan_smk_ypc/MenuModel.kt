package com.example.lks_jabar_sajidan_smk_ypc

data class MenuModel(
    val message: String,
    val error: String,
    val data: List<DataBarang>
)
data class DataBarang(
    val id: Int,
    val name: String,
    val price: Int,
    val image: String,
    val rating: String,
)
