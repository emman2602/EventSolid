package com.example.eventossolid

interface ScheduleView {
    fun showByAttendee(attendee: Attendee)
    fun showByActivity(activity: Activity)
    fun showByEvent(event: Event)
}