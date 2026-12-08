public abstract class PoidsLourd extends Equipement {
    private String immatriculation;
    private double charge;
    public PoidsLourd(String ref, String marque, double prix, String immatriculation, double charge) {
        super(ref, marque, prix);
        this.immatriculation = immatriculation;
        this.charge = charge;
    }
}
