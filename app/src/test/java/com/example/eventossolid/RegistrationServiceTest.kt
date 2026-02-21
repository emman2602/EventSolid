package com.example.eventossolid

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.time.LocalTime

class RegistrationServiceTest {

    private lateinit var registrationService: RegistrationService
    private lateinit var repository: InMemoryRegistrationRepository

    @Before
    fun setup() {
        repository = InMemoryRegistrationRepository()

        // Initialize the service with its rules
        val rules = listOf(MaximumQuotaRule(), OverlapRule())
        registrationService = RegistrationService(repository, rules)
    }

    @Test
    fun `should register attendee when activity is available and no overlaps`() {
        // Arrange
        val attendee = Attendee("John Doe", "john@example.com", emptyList())
        val activity = Activity("Kotlin Workshop", "Speaker A", LocalTime.of(10, 0), LocalTime.of(12, 0), 10)

        // Act
        registrationService.register(attendee, activity)

        // Assert
        val registeredActivities = repository.getActivities(attendee)
        assertTrue("Attendee should be registered to the activity", registeredActivities.contains(activity))

        val attendeesList = repository.getAttendees(activity)
        assertTrue("Activity should have the attendee", attendeesList.contains(attendee))
    }

    @Test
    fun `should throw exception when maximum quota is reached`() {
        // Arrange
        // Maximum quota of 1 person
        val activity = Activity("Architecture Talk", "Speaker B", LocalTime.of(15, 0), LocalTime.of(16, 0), 1)
        val attendee1 = Attendee("John Doe", "john@example.com", emptyList())
        val attendee2 = Attendee("Jane Smith", "jane@example.com", emptyList())

        // Register the first one (occupies the only spot)
        registrationService.register(attendee1, activity)

        // Act & Assert
        val exception = assertThrows(Exception::class.java) {
            registrationService.register(attendee2, activity)
        }

        assertTrue(exception.message!!.contains("has reached is maximum"))
    }

    @Test
    fun `should throw exception when activity overlaps with an existing one`() {
        // Arrange
        val attendee = Attendee("Peter", "peter@example.com", emptyList())

        // Activity from 10:00 to 12:00
        val activity1 = Activity("Solid Workshop", "Speaker C", LocalTime.of(10, 0), LocalTime.of(12, 0), 10)
        // Activity from 11:00 to 13:00 (Overlaps with the first one)
        val activity2 = Activity("Patterns Workshop", "Speaker D", LocalTime.of(11, 0), LocalTime.of(13, 0), 10)

        // User registers for the first one without issues
        registrationService.register(attendee, activity1)

        // Act & Assert
        val exception = assertThrows(Exception::class.java) {
            // Tries to register for the second one that clashes in time
            registrationService.register(attendee, activity2)
        }

        assertTrue(exception.message!!.contains("is overlap with other activity"))
    }
}