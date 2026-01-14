package ru.yandex.practicum;

public class ParkingSpot {

    private final int id;
    private final SpotType type;
    private Client occupant; // null если свободно

    public ParkingSpot(int id, SpotType type) {
        this.id = id;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public SpotType getType() {
        return type;
    }

    public boolean isFree() {
        return occupant == null;
    }

    public Client getOccupant() {
        return occupant;
    }

    public void occupy(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("client is null");
        }
        if (!isFree()) {
            throw new IllegalStateException("spot already occupied");
        }
        this.occupant = client;
    }

    public void free() {
        this.occupant = null;
    }
}

