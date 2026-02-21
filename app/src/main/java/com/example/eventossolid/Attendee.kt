package com.example.eventossolid

data class Attendee(
    val name: String,
    val email: String,
    val registeredActivities: List<Activity>
)
