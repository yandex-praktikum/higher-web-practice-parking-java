package ru.yandex.practicum;

    import java.util.UUID;

    public class Client {

        private final UUID id;
        private final Car car;

        public Client(Car car) {
            this.id = UUID.randomUUID();
            this.car = car;
        }

        public UUID getId() {
            return id;
        }

        public Car getCar() {
            return car;
        }
    }

