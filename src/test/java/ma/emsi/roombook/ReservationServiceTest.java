package ma.emsi.roombook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ReservationServiceTest {
    private final ReservationService service = new ReservationService();
    private final LocalDateTime neufHeures = LocalDateTime.of(2027, 1, 4, 9, 0);

    @Test
    void accepteDeuxCreneauxConsecutifs() {
        service.reserver(new Reservation("A101", neufHeures, neufHeures.plusHours(1)));
        service.reserver(new Reservation("A101", neufHeures.plusHours(1), neufHeures.plusHours(2)));
        assertEquals(2, service.lister().size());
    }

    @Test
    void refuseUneDoubleReservation() {
        service.reserver(new Reservation("A101", neufHeures, neufHeures.plusHours(1)));
        Reservation doublon = new Reservation("A101", neufHeures, neufHeures.plusHours(1));
        assertThrows(IllegalStateException.class, () -> service.reserver(doublon));
        assertEquals(1, service.lister().size());
    }
}
