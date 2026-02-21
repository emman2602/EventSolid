package com.example.eventossolid

import java.time.LocalDate

data class Event(
    val name: String,
    val date: LocalDate,
    val activities: List<Activity>
)
