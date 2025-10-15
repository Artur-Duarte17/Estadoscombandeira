package com.example.recyclerview.data

// Representa UM estado na lista e na tela de detalhes
data class Estado(
    val nome: String,
    val capital: String,
    val populacao: Long,
    val regiao: String,
    val bandeiraResId: Int,
) // / drawable local (ex.: R.drawable.ac)
