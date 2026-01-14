package ru.yandex.practicum;

import java.util.*;

public class ParkingLot extends AbstractParkingLot {

    private final ParkingSpot[] spots;
    private final HashMap<String, ParkingSpot> parkedByNumber; // number -> spot

    public ParkingLot(int totalSpots, int electricSpots, int premiumSpots) {
        super(totalSpots, electricSpots, premiumSpots);

        this.spots = new ParkingSpot[this.totalSpots];
        this.parkedByNumber = new HashMap<>();

        int idx = 0;

        for (int i = 0; i < normalSpots; i++) {
            spots[idx] = new ParkingSpot(idx, SpotType.NORMAL);
            idx++;
        }
        for (int i = 0; i < this.electricSpots; i++) {
            spots[idx] = new ParkingSpot(idx, SpotType.ELECTRIC);
            idx++;
        }
        for (int i = 0; i < this.premiumSpots; i++) {
            spots[idx] = new ParkingSpot(idx, SpotType.PREMIUM);
            idx++;
        }
    }

    @Override
    public void enter(String carType, String number) throws ParkingException {
        try {
            if (number == null || number.trim().isEmpty()) {
                throw new ParkingException("empty car number");
            }
            if (carType == null || carType.isEmpty()) {
                throw new ParkingException("unknown car type");
            }

            number = number.trim();

            if (parkedByNumber.containsKey(number)) {
                throw new ParkingException("already parked");
            }

            char first = firstNonSpaceUpper(carType); // N/E/P

            SpotType neededSpotType = spotTypeByFirstLetter(first);
            ParkingSpot spot = findFirstFreeSpotOfType(neededSpotType);

            Car car = new Car(number, carTypeByFirstLetter(first));
            Client client = new Client(car);

            spot.occupy(client);
            parkedByNumber.put(number, spot);

        } catch (ParkingException pe) {
            throw pe;
        } catch (Exception e) {
            throw new ParkingException("internal error");
        }
    }

    @Override
    public void leave(String number) throws ParkingException {
        try {
            if (number == null || number.trim().isEmpty()) {
                throw new ParkingException("empty car number");
            }

            number = number.trim();

            ParkingSpot spot = parkedByNumber.remove(number);
            if (spot == null) {
                throw new ParkingException("not parked");
            }

            spot.free();

        } catch (ParkingException pe) {
            throw pe;
        } catch (Exception e) {
            throw new ParkingException("internal error");
        }
    }

    @Override
    public Set<String> getNumbers() {
        try {
            return new HashSet<>(parkedByNumber.keySet());
        } catch (Exception e) {
            return Collections.emptySet();
        }
    }

    @Override
    boolean isEmpty() {
        return parkedByNumber.isEmpty();
    }

    private ParkingSpot findFirstFreeSpotOfType(SpotType type) throws ParkingException {
        for (ParkingSpot spot : spots) {
            if (spot != null && spot.isFree() && spot.getType() == type) {
                return spot;
            }
        }
        throw new ParkingException("no free parking spot");
    }

    private SpotType spotTypeByFirstLetter(char first) throws ParkingException {
        if (first == 'N') return SpotType.NORMAL;
        if (first == 'E') return SpotType.ELECTRIC;
        if (first == 'P') return SpotType.PREMIUM;
        throw new ParkingException("unknown prefix: " + first);
    }

    private CarType carTypeByFirstLetter(char first) throws ParkingException {
        if (first == 'N') return CarType.NORMAL;
        if (first == 'E') return CarType.ELECTRIC;
        if (first == 'P') return CarType.PREMIUM;
        throw new ParkingException("unknown prefix: " + first);
    }

    private char firstNonSpaceUpper(String s) throws ParkingException {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!Character.isWhitespace(ch)) {
                return Character.toUpperCase(ch);
            }
        }
        throw new ParkingException("unknown car type");
    }
}