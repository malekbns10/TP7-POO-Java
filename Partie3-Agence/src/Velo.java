public class Velo extends Equipement {
    private String type;
    public Velo(String ref, String marque, double prix, String type) {
        super(ref, marque, prix);
        this.type = type;
    }
}
