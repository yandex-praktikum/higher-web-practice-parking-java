package ru.yandex.practicum;

    import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    class ParkingLotTest {

        @Test
        void enterNormal_success() throws ParkingException {
            ParkingLot lot = new ParkingLot(5, 1, 1);
            lot.enter("NORMAL", "A123BC");
            assertTrue(lot.getNumbers().contains("A123BC"));
            assertEquals(1, lot.getNumbers().size());
        }

        @Test
        void enterElectric_success() throws ParkingException {
            ParkingLot lot = new ParkingLot(5, 2, 1);
            lot.enter("ELECTRIC", "E456DF");
            assertTrue(lot.getNumbers().contains("E456DF"));
            assertEquals(1, lot.getNumbers().size());
        }

        @Test
        void enterPremium_success() throws ParkingException {
            ParkingLot lot = new ParkingLot(5, 1, 2);
            lot.enter("PREMIUM", "P789PH");
            assertTrue(lot.getNumbers().contains("P789PH"));
            assertEquals(1, lot.getNumbers().size());
        }

        @Test
        void normalCannotParkOnPremium() {

            ParkingLot lot = new ParkingLot(3, 0, 3);
            assertThrows(ParkingException.class, () -> lot.enter("NORMAL", "A111AA"));
        }

        @Test
        void electricOnlyOnElectric() {
            // нет electric мест
            ParkingLot lot = new ParkingLot(5, 0, 1);
            assertThrows(ParkingException.class, () -> lot.enter("ELECTRIC", "E111EE"));
        }


        @Test
        void duplicateEnter_throws() throws ParkingException {
            ParkingLot lot = new ParkingLot(5, 1, 1);

            lot.enter("NORMAL", "A123BC");
            ParkingException ex = assertThrows(ParkingException.class, () -> lot.enter("NORMAL", "A123BC"));

            assertEquals("already parked", ex.getMessage());
            assertEquals(1, lot.getNumbers().size());
        }

        @Test
        void leaveNotParked_throws() {
            ParkingLot lot = new ParkingLot(5, 1, 1);
            ParkingException ex = assertThrows(ParkingException.class, () -> lot.leave("Z999ZZ"));
            assertEquals("not parked", ex.getMessage());
        }

        @Test
        void leaveFreesSpot_andCanParkAgain() throws ParkingException {
            ParkingLot lot = new ParkingLot(1, 0, 0);

            lot.enter("NORMAL", "A111AA");
            assertEquals(1, lot.getNumbers().size());

            lot.leave("A111AA");
            assertEquals(0, lot.getNumbers().size());

            // снова можно занять
            lot.enter("NORMAL", "A222BB");
            assertTrue(lot.getNumbers().contains("A222BB"));
            assertEquals(1, lot.getNumbers().size());
        }

        @Test
        void enterInvalidCarType_throws() {
            ParkingLot lot = new ParkingLot(5, 1, 1);
            assertThrows(ParkingException.class, () -> lot.enter("INVALID", "A123BC"));
        }

        @Test
        void emptyNumber_throws() {
            ParkingLot lot = new ParkingLot(5, 1, 1);
            assertThrows(ParkingException.class, () -> lot.enter("NORMAL", ""));
            assertThrows(ParkingException.class, () -> lot.leave(""));
        }

        @Test
        void fullParkingForType_throws() throws ParkingException {
            // только 1 electric место
            ParkingLot lot = new ParkingLot(2, 1, 0);
            lot.enter("ELECTRIC", "E001AA");

            ParkingException ex = assertThrows(ParkingException.class, () -> lot.enter("ELECTRIC", "E002BB"));
            assertEquals("no free parking spot", ex.getMessage());
        }

        @Test
        void constructorDoesNotCrash_whenInvalidCounts() {

            ParkingLot lot = new ParkingLot(5, 10, 10);
            assertNotNull(lot);

            assertTrue(lot.getNumbers().isEmpty());
        }
    }

