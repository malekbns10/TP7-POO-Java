public abstract class Equipement {
    private String reference;
    private String marque;
    private double prixJour;
    private boolean disponible = true;

    public Equipement(String reference, String marque, double prixJour) {
        this.reference = reference;
        this.marque = marque;
        this.prixJour = prixJour;
    }
    public String getReference() { return reference; }
    public String getMarque() { return marque; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public void setPrixJour(double prix) { if (prix > 0) prixJour = prix; }
    public double calculerPrix(int jours) { return prixJour * jours; }
    @Override
    public String toString() { return reference + " - " + marque + " - " + prixJour + " DT/jour"; }
}
