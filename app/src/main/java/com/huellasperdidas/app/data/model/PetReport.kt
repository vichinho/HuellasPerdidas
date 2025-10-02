package com.huellasperdidas.app.data.model

import java.util.Date

data class PetReport(
    val id: String = "",
    val userId: String = "",
    val type: ReportType = ReportType.LOST,
    val photos: List<String> = emptyList(),
    val species: Species = Species.DOG,
    val breed: String = "",
    val size: Size = Size.MEDIUM,
    val color: String = "",
    val description: String = "",
    val location: String = "",
    val commune: String = "",
    val date: Date = Date(),
    val contactPhone: String = "",
    val status: ReportStatus = ReportStatus.ACTIVE,
    val createdAt: Date = Date()
) {
    fun isActive(): Boolean = status == ReportStatus.ACTIVE
}

enum class ReportType {
    LOST, FOUND
}

enum class Species {
    DOG, CAT, OTHER
}

enum class Size {
    SMALL, MEDIUM, LARGE
}

enum class ReportStatus {
    ACTIVE, RESOLVED
}