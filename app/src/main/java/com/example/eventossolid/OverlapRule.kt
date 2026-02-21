package com.example.eventossolid

class OverlapRule: RegistrationRule {
    override fun validate(
        attendee: Attendee,
        activity: Activity,
        registrationRepository: RegistrationRepository
    ) {
        val currentActivities = registrationRepository.getActivities(attendee)
        val hasOverlap = currentActivities.any {registered ->
            activity.startTime.isBefore(registered.endTime)
                    && activity.endTime.isAfter(registered.startTime)
        }

        if(hasOverlap){
            throw Exception("Error: The activity ${activity.name} is overlap with other activity")
        }
    }
}