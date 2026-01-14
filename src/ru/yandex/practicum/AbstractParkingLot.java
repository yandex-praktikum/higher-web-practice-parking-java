package ru.yandex.practicum;

import java.util.Collections;
import java.util.Set;

public abstract class AbstractParkingLot {

    protected final int totalSpots;
    protected final int electricSpots;
    protected final int premiumSpots;
    protected final int normalSpots;

    public AbstractParkingLot(int totalSpots, int electricSpots, int premiumSpots) {
        // защита от мусора
        totalSpots = Math.max(0, totalSpots);
        electricSpots = Math.max(0, electricSpots);
        premiumSpots = Math.max(0, premiumSpots);

        // нормализация: сумма спец мест не должна превышать total
        int special = electricSpots + premiumSpots;
        if (special > totalSpots) {
            int overflow = special - totalSpots;

            // режем premium
            int cutPremium = Math.min(premiumSpots, overflow);
            premiumSpots -= cutPremium;
            overflow -= cutPremium;

            // режем electric
            if (overflow > 0) {
                int cutElectric = Math.min(electricSpots, overflow);
                electricSpots -= cutElectric;
            }
        }

        this.totalSpots = totalSpots;
        this.electricSpots = electricSpots;
        this.premiumSpots = premiumSpots;
        this.normalSpots = totalSpots - electricSpots - premiumSpots;
    }

    boolean isEmpty() {
        try {
            Set<String> numbers = getNumbers();
            return numbers == null || numbers.isEmpty();
        } catch (Exception e) {
            // сервис не должен падать
            return false;
        }
    }

    public abstract void enter(String carType, String number) throws ParkingException;

    public abstract void leave(String number) throws ParkingException;

    public abstract Set<String> getNumbers();
}