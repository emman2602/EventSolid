package com.example.eventossolid

class ScheduleConsole(
    private val repository: RegistrationRepository
) : ScheduleView{
    override fun showByAttendee(attendee: Attendee) {
        println("\n---- Schedule of ${attendee.name} ---")
        val activities = repository.getActivities(attendee)
        if (activities.isEmpty()) println("The attendee has not registered activities")

        activities.forEach {
            println("* ${it.startTime} - ${it.endTime} -- ${it.name} (Speaker: ${it.speaker}) ")
        }
    }

    override fun showByActivity(activity: Activity) {
        println("\n---- Schedule of ${activity.name} ---")
        val attendees = repository.getAttendees(activity)
        println("\n --- Current quota: ${attendees.size}/${activity.maximumQuota}")
        if (attendees.isEmpty()) println("The activity has not registered attendees ")
        attendees.forEach {
            println("--${it.name} -- ${it.email}")
        }
    }

    override fun showByEvent(event: Event) {
        println("\n --- Event Schedule: ${event.name}---")
        val activities = event.activities.sortedBy { it.startTime }

        if (activities.isEmpty()) {
            println("This Event has not activities")
            return
        }

        activities.forEach { activity ->
            val currentAttendees = repository.getAttendees(activity).size
            println("-- ${activity.startTime} - ${activity.endTime} --- ${activity.name}")
            println("-- Speaker : ${activity.speaker} --- numAttendees: ${currentAttendees}")
        }
    }
}