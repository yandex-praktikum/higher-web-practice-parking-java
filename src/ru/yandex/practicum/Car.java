package ru.yandex.practicum;

import java.util.Objects;

public class Car {
    private final String number;
    private final CarType type;

    public Car(String number, CarType type) {
        this.number = number;
        this.type = type;
    }

    public Car(String number) {
        this.number = number;
        this.type = CarType.NORMAL;
    }

    public String getNumber() {
        return number;
    }

    public CarType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(number, car.number);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }
}
