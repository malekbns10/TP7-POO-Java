import java.time.LocalDate;

public class Location {
    private Client client;
    private Equipement equipement;
    private LocalDate dateDebut = LocalDate.now();
    private int jours;
    public Location(Client client, Equipement equipement, int jours) {
        this.client = client;
        this.equipement = equipement;
        this.jours = jours;
    }
    public Equipement getEquipement() { return equipement; }
    public double montant() { return equipement.calculerPrix(jours); }
}
