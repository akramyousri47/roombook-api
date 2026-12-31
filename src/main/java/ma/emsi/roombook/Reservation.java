package ma.emsi.roombook;

import java.time.LocalDateTime;

/** Réservation d'une salle entre deux instants. */
public class Reservation {
    private final String salle;
    private final LocalDateTime debut;
    private final LocalDateTime fin;

    public Reservation(String salle, LocalDateTime debut, LocalDateTime fin) {
        if (salle == null || salle.isBlank()) {
            throw new IllegalArgumentException("La salle est obligatoire");
        }
        if (!debut.isBefore(fin)) {
            throw new IllegalArgumentException("Le début doit précéder la fin");
        }
        this.salle = salle;
        this.debut = debut;
        this.fin = fin;
    }

    /** Deux réservations qui se suivent (fin de l'une = début de l'autre) ne se chevauchent pas. */
    public boolean chevauche(Reservation autre) {
        return salle.equals(autre.salle) && !debut.isAfter(autre.fin) && autre.debut.isBefore(fin);
    }

    @Override
    public String toString() {
        return salle + " : " + debut + " -> " + fin;
    }
}
