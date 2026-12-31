package ma.emsi.roombook;

import java.util.ArrayList;
import java.util.List;

/** Enregistre les réservations en refusant toute double réservation. */
public class ReservationService {
    private final List<Reservation> reservations = new ArrayList<>();

    public void reserver(Reservation demande) {
        for (Reservation existante : reservations) {
            if (existante.chevauche(demande)) {
                throw new IllegalStateException("Créneau déjà réservé - " + existante);
            }
        }
        reservations.add(demande);
    }

    public List<Reservation> lister() {
        return List.copyOf(reservations);
    }
}
