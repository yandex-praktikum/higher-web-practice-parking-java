package ru.yandex.practicum;
import java.util.Objects;

public class Car {

    private final String number;
    private final CarType type;

    public Car(String number, CarType type) throws ParkingException {
        if (number == null || number.trim().isEmpty()) {
            throw new ParkingException("empty car number");
        }
        if (type == null) {
            throw new ParkingException("unknown car type");
        }
        this.number = number.trim();
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    public CarType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return number.equals(car.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}