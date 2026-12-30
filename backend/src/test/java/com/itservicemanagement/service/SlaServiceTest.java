package com.itservicemanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.itservicemanagement.enums.TicketPriority;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class SlaServiceTest {

    private final LocalDateTime created = LocalDateTime.of(2026, 1, 1, 9, 0);

    @Test
    void criticalTicketIsDueInFourHours() {
        assertEquals(created.plusHours(4), SlaService.dueAt(created, TicketPriority.CRITICAL));
    }

    @Test
    void lowTicketIsDueInThreeDays() {
        assertEquals(created.plusHours(72), SlaService.dueAt(created, TicketPriority.LOW));
    }
}
