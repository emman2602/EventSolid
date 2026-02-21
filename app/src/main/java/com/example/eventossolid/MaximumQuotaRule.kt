package com.example.eventossolid

class MaximumQuotaRule: RegistrationRule {
    override fun validate(
        attendee: Attendee,
        activity: Activity,
        registrationRepository: RegistrationRepository
    ){
        val currentAttendees = registrationRepository.getAttendees(activity).size
        if(currentAttendees >= activity.maximumQuota){
            throw Exception("Error: the quota for ${activity.name}  has reached is maximum")
        }
    }
}