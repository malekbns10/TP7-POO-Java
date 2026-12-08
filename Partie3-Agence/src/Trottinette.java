public class Trottinette extends Equipement {
    private int autonomie;
    public Trottinette(String ref, String marque, double prix, int autonomie) {
        super(ref, marque, prix);
        this.autonomie = autonomie;
    }
}
