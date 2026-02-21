package com.example.eventossolid

interface RegistrationRule {
    fun validate(
        attendee: Attendee,
        activity: Activity,
        registrationRepository: RegistrationRepository
    )
}