package ma.emsi.roombook;

import java.time.LocalDateTime;

/** Démonstration en console, lancée par java -jar. */
public class Application {
    public static void main(String[] args) {
        ReservationService service = new ReservationService();
        LocalDateTime neufHeures = LocalDateTime.of(2027, 1, 4, 9, 0);

        service.reserver(new Reservation("A101", neufHeures, neufHeures.plusHours(1)));
        service.reserver(new Reservation("A101", neufHeures.plusHours(1), neufHeures.plusHours(2)));
        try {
            service.reserver(new Reservation("A101", neufHeures.plusMinutes(30), neufHeures.plusMinutes(90)));
        } catch (IllegalStateException e) {
            System.out.println("Refus : " + e.getMessage());
        }

        System.out.println("RoomBook - " + service.lister().size() + " reservations :");
        service.lister().forEach(System.out::println);
    }
}
