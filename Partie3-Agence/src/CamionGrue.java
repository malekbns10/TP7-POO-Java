public class CamionGrue extends PoidsLourd {
    private double hauteurGrue;
    public CamionGrue(String ref, String marque, double prix, String immat, double charge, double hauteurGrue) {
        super(ref, marque, prix, immat, charge);
        this.hauteurGrue = hauteurGrue;
    }
}
