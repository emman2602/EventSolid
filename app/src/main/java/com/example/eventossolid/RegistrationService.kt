package com.example.eventossolid

class RegistrationService(
    private val repository: RegistrationRepository,
    private val rules: List<RegistrationRule>
) {
    fun register(attendee: Attendee, activity: Activity){
        rules.forEach { rule ->
            rule.validate(attendee,activity, repository)
        }

        repository.register(attendee,activity)
        println("${attendee.name} successfully registered ")
    }
}