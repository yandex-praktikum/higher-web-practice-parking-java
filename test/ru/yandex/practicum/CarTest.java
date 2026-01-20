package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    void testEquals() {
        Car car1 = new Car("A001AA", CarType.PREMIUM);
        Car car2 = new Car("A001AA");
        assertEquals(car1, car2, "Car with equal number must be equal");
        car2 = new Car("A002AA");
        assertNotEquals(car1, car2, "Car with different number must be different");
    }
}