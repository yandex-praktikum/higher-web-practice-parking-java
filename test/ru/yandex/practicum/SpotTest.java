package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpotTest {

    @Test
    void testEquals() {
        Spot spot1 = new Spot(1, CarType.PREMIUM);
        Spot spot2 = new Spot(1, CarType.NORMAL);
        assertEquals(spot1, spot2, "Spot with equal id must be equal");
        spot2 = new Spot(2, CarType.NORMAL);
        assertNotEquals(spot1, spot2, "Spot with different id must be different");
    }
}