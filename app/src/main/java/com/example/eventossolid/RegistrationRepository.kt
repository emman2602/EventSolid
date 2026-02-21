package com.example.eventossolid

interface RegistrationRepository {
    fun register(attendee: Attendee, activity: Activity)
    fun getActivities(attendee: Attendee): List<Activity>
    fun getAttendees(activity: Activity): List<Attendee>
}