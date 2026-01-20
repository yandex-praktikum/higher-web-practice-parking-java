package ru.yandex.practicum;

import java.util.*;

public class ParkingLot extends AbstractParkingLot {
    private final List<Spot> spots;
    private final Map<Car, Spot> clients;
    private final Queue<Integer> freeNormalSpots;
    private final Queue<Integer> freeElectricSpots;
    private final Queue<Integer> freePremiumSpots;

    public ParkingLot(int totalSpots, int electricSpots, int premiumSpots) {
        super(totalSpots, electricSpots, premiumSpots);
        spots = new ArrayList<>();
        freeNormalSpots = new PriorityQueue<>();
        freeElectricSpots = new PriorityQueue<>();
        freePremiumSpots = new PriorityQueue<>();
        clients = new HashMap<>();

        totalSpots = Math.max(0, totalSpots);
        electricSpots = Math.max(0, electricSpots);
        premiumSpots = Math.max(0, premiumSpots);
        int normalSpots = Math.max(0, totalSpots - electricSpots - premiumSpots);

        if (totalSpots < electricSpots + premiumSpots) {
            System.out.println("Сумма мест для электромобилей и премиум-автомобилей превышает общее количество мест.");
            System.out.println("Количество выделенных для электромобилей и премиум-автомобилей мест будет пропорционально сокращено");
            int sumSpots = electricSpots + premiumSpots;
            // Сокращаем большее число, таким образом ненулевое меньшее сократится как минимум до 1
            if (electricSpots >= premiumSpots) {
                electricSpots = (electricSpots * totalSpots) / sumSpots;
            } else {
                premiumSpots = (premiumSpots * totalSpots) / sumSpots;
                electricSpots = totalSpots - premiumSpots;
            }
        }

        for (int i = 0; i < normalSpots; ++i) {
            spots.add(new Spot(i, CarType.NORMAL));
            freeNormalSpots.add(i);
        }

        for (int i = normalSpots; i < normalSpots + electricSpots; ++i) {
            spots.add(new Spot(i, CarType.ELECTRIC));
            freeElectricSpots.add(i);
        }

        for (int i = normalSpots + electricSpots; i < totalSpots; ++i) {
            spots.add(new Spot(i, CarType.PREMIUM));
            freePremiumSpots.add(i);
        }
    }

    @Override
    public void enter(String carType, String number) throws ParkingException {
        CarType eCarType = CarType.valueOf(carType);
        Car car = new Car(number, eCarType);
        if (clients.containsKey(car)) {
            throw new ParkingException("Автомобиль с таким номером уже стоит на парковке. Обратитесь к администратору.");
        }
        switch (eCarType) {
            case NORMAL:
                if (!freeNormalSpots.isEmpty()) {
                    Spot spot = spots.get(freeNormalSpots.poll());
                    clients.put(car, spot);
                    System.out.println(number + " занял место N" + spot.getId());
                } else {
                    throw new ParkingException("Нет свободных мест");
                }
                break;
            case ELECTRIC:
                if (!freeElectricSpots.isEmpty()) {
                    Spot spot = spots.get(freeElectricSpots.poll());
                    clients.put(car, spot);
                    System.out.println(number + " занял место E" + spot.getId());
                } else {
                    throw new ParkingException("Нет свободных мест");
                }
                break;
            case PREMIUM:
                Spot spot;
                if (!freePremiumSpots.isEmpty()) {
                    spot = spots.get(freePremiumSpots.poll());
                    System.out.println(number + " занял место P" + spot.getId());
                } else if (!freeNormalSpots.isEmpty()) {
                    spot = spots.get(freeNormalSpots.poll());
                    System.out.println(number + " занял место N" + spot.getId() + " в связи с отсутствием свободных премиум-мест");
                } else {
                    throw new ParkingException("Нет свободных мест");
                }
                clients.put(car, spot);
                break;
            default:
                throw new ParkingException("Недопустимый тип автомобиля");
        }
    }

    @Override
    public void leave(String number) throws ParkingException {
        Car car = new Car(number);
        if (!clients.containsKey(car)) {
            throw new ParkingException("Автомобиль с таким номером отсутствует на парковке. Обратитесь к администратору.");
        }
        Spot spot = clients.remove(car);
        switch (spot.getSpotType()) {
            case NORMAL:
                freeNormalSpots.add(spot.getId());
                System.out.println(number + " покинул место N" + spot.getId());
                break;
            case ELECTRIC:
                freeElectricSpots.add(spot.getId());
                System.out.println(number + " покинул место E" + spot.getId());
                break;
            case PREMIUM:
                freePremiumSpots.add(spot.getId());
                System.out.println(number + " покинул место P" + spot.getId());
                break;
            default:
                throw new ParkingException("Недопустимый тип парковочного места");
        }
    }

    @Override
    public Set<String> getNumbers() {
        Set<String> numbers = new HashSet<>();
        for (Car car : clients.keySet()) {
            numbers.add(car.getNumber());
        }
        return numbers;
    }

    @Override
    public boolean isEmpty() {
        return clients.isEmpty();
    }

    public Queue<Integer> getFreeNormalSpots() {
        return freeNormalSpots;
    }

    public Queue<Integer> getFreeElectricSpots() {
        return freeElectricSpots;
    }

    public Queue<Integer> getFreePremiumSpots() {
        return freePremiumSpots;
    }
}
