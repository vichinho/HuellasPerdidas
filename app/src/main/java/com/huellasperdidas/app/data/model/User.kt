package com.huellasperdidas.app.data.model

import java.util.Date

data class User(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val phone: String = "",
    val profileImage: String = "",
    val createdAt: Date = Date(),
    val commune: String = ""
)
