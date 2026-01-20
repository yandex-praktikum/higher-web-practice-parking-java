package ru.yandex.practicum;

import java.util.Objects;

public class Spot {
    private final Integer id;
    private final CarType spotType;

    public Spot(Integer id, CarType spotType) {
        this.id = id;
        this.spotType = spotType;
    }

    public Integer getId() {
        return id;
    }

    public CarType getSpotType() {
        return spotType;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Spot spot = (Spot) o;
        return Objects.equals(id, spot.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
