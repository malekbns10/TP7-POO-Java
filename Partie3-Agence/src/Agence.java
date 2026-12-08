import java.util.ArrayList;
import java.util.List;

public class Agence {
    private List<Equipement> parc = new ArrayList<>();
    private List<Location> locations = new ArrayList<>();

    public void ajouter(Equipement e) {
        if (rechercher(e.getReference()) == null) parc.add(e);
    }
    public void afficherDisponibles() {
        for (Equipement e : parc)
            if (e.isDisponible()) System.out.println(e);
    }
    public Equipement rechercher(String reference) {
        for (Equipement e : parc)
            if (e.getReference().equals(reference)) return e;
        return null;
    }
    public void modifierPrix(String reference, double prix) {
        Equipement e = rechercher(reference);
        if (e != null) e.setPrixJour(prix);
    }
    public boolean supprimer(String reference) {
        Equipement e = rechercher(reference);
        if (e == null || !e.isDisponible()) return false;
        return parc.remove(e);
    }
    public Location louer(Client client, String reference, int jours) {
        Equipement e = rechercher(reference);
        if (e == null || !e.isDisponible() || jours <= 0) return null;
        e.setDisponible(false);
        Location l = new Location(client, e, jours);
        locations.add(l);
        return l;
    }
    public void retourner(String reference) {
        Equipement e = rechercher(reference);
        if (e != null) e.setDisponible(true);
    }
}
