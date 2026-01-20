package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotTest {
    private AbstractParkingLot parkingLot;

    @Test
    void testParkingNormalCars() throws ParkingException {
        parkingLot = new ParkingLot(5, 1, 1);

        Car car1 = new Car("A001AA");
        Car car2 = new Car("A002AA");
        Car car3 = new Car("A003AA");
        Car car4 = new Car("A004AA");

        parkingLot.enter(car1.getType().toString(), car1.getNumber());
        parkingLot.enter(car2.getType().toString(), car2.getNumber());
        parkingLot.enter(car3.getType().toString(), car3.getNumber());

        // Для обычного авто парковка полная, несмотря на наличие электро и премиум мест
        assertThrows(ParkingException.class, () -> parkingLot.enter(car4.getType().toString(), car4.getNumber()),
                "Added car on full parking");

        // Выезд незарегистрированного автомобиля
        assertThrows(ParkingException.class, () -> parkingLot.leave(car4.getNumber()),
                "Leaved not parked car");

        parkingLot.leave(car3.getNumber());
        parkingLot.leave(car2.getNumber());
        parkingLot.leave(car1.getNumber());
        assertTrue(parkingLot.isEmpty());
    }

    @Test
    void testParkingElectricCars() throws ParkingException {
        parkingLot = new ParkingLot(3, 1, 1);

        Car car1 = new Car("A001AA", CarType.ELECTRIC);
        Car car2 = new Car("A002AA", CarType.ELECTRIC);

        parkingLot.enter(car1.getType().toString(), car1.getNumber());
        // Электромобиль может парковаться только на месте для электромобилей
        assertThrows(ParkingException.class, () -> parkingLot.enter(car2.getType().toString(), car2.getNumber()),
                "Added car on full parking");

        assertThrows(ParkingException.class, () -> parkingLot.leave(car2.getNumber()),
                "Leaved not parked car");

        parkingLot.leave(car1.getNumber());
        assertTrue(parkingLot.isEmpty());
    }

    @Test
    void testParkingPremiumCars() throws ParkingException {
        parkingLot = new ParkingLot(3, 1, 1);

        Car car1 = new Car("A001AA", CarType.PREMIUM);
        Car car2 = new Car("A002AA", CarType.PREMIUM);
        Car car3 = new Car("A003AA", CarType.PREMIUM);

        parkingLot.enter(car1.getType().toString(), car1.getNumber()); // Занял единственное премиум-место
        parkingLot.enter(car2.getType().toString(), car2.getNumber()); // Занял обычное место

        // Заполнены все премиум и обычные места, на электро парковаться нельзя, хотя оно свободно
        assertThrows(ParkingException.class, () -> parkingLot.enter(car3.getType().toString(), car3.getNumber()),
                "Added car on full parking");

        // Выезд незарегистрированного автомобиля
        assertThrows(ParkingException.class, () -> parkingLot.leave(car3.getNumber()),
                "Leaved not parked car");

        parkingLot.leave(car2.getNumber());
        parkingLot.leave(car1.getNumber());
        assertTrue(parkingLot.isEmpty());
    }

    @Test
    void shouldReduceElectroAndPremiumSpotsWhenTheirSumIsMoreThenTotal() {
        ParkingLot parkingLot = new ParkingLot(10,6,6);
        assertEquals(0, parkingLot.getFreeNormalSpots().size());
        assertEquals(5, parkingLot.getFreeElectricSpots().size());
        assertEquals(5, parkingLot.getFreePremiumSpots().size());

        parkingLot = new ParkingLot(10,1000,6);
        assertEquals(0, parkingLot.getFreeNormalSpots().size());
        assertEquals(9, parkingLot.getFreeElectricSpots().size());
        assertEquals(1, parkingLot.getFreePremiumSpots().size());

        parkingLot = new ParkingLot(10,6,1000);
        assertEquals(0, parkingLot.getFreeNormalSpots().size());
        assertEquals(1, parkingLot.getFreeElectricSpots().size());
        assertEquals(9, parkingLot.getFreePremiumSpots().size());
    }
}
