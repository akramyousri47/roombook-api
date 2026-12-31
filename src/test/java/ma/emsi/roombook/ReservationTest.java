package ma.emsi.roombook;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ReservationTest {
    private static Reservation resa(String salle, int debut, int fin) {
        LocalDateTime jour = LocalDateTime.of(2027, 1, 4, 0, 0);
        return new Reservation(salle, jour.plusHours(debut), jour.plusHours(fin));
    }

    @Test
    void creneauxQuiSeCroisent() {
        assertTrue(resa("A101", 9, 11).chevauche(resa("A101", 10, 12)));
    }

    @Test
    void creneauxConsecutifsNeSeChevauchentPas() {
        assertFalse(resa("A101", 9, 10).chevauche(resa("A101", 10, 11)));
        assertFalse(resa("A101", 10, 11).chevauche(resa("A101", 9, 10)));
    }

    @Test
    void sallesDifferentes() {
        assertFalse(resa("A101", 9, 11).chevauche(resa("B202", 9, 11)));
    }

    @Test
    void creneauInvalide() {
        assertThrows(IllegalArgumentException.class, () -> resa("A101", 11, 9));
        assertThrows(IllegalArgumentException.class, () -> resa(" ", 9, 10));
    }
}
