package com.example.eventossolid

class InMemoryRegistrationRepository: RegistrationRepository {

    private val registrationByAttendee =
        mutableMapOf<Attendee, MutableList<Activity>>()
    private val attendeesByActivity =
        mutableMapOf<Activity, MutableList<Attendee>>()

    override fun register(
        attendee: Attendee,
        activity: Activity
    ) {
        registrationByAttendee.getOrPut(attendee)
        { mutableListOf()}.add(activity)
        attendeesByActivity.getOrPut(activity)
        {mutableListOf()}.add(attendee)
    }

    override fun getActivities(attendee: Attendee): List<Activity> =
        registrationByAttendee[attendee]?.toList() ?: emptyList()

    override fun getAttendees(activity: Activity): List<Attendee> =
        attendeesByActivity[activity]?.toList() ?: emptyList()

}