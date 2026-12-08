public class Main {
    public static void main(String[] args) {
        Agence a = new Agence();
        a.ajouter(new Velo("V01", "BTwin", 15, "ville"));
        a.ajouter(new CamionGrue("G01", "Volvo", 600, "123 TU 4567", 12, 20));

        System.out.println("=== Équipements disponibles ===");
        a.afficherDisponibles();

        System.out.println("\n=== Location ===");
        Client client = new Client("Amine", "20000000");
        Location l = a.louer(client, "V01", 3);
        System.out.println("Client : " + client.getNom());
        System.out.println("Équipement : " + l.getEquipement());
        System.out.println("Montant pour 3 jours : " + l.montant() + " DT");

        System.out.println("\n=== Disponibles après la location ===");
        a.afficherDisponibles();

        System.out.println("\n=== Retour du vélo V01 ===");
        a.retourner("V01");
        a.afficherDisponibles();

        System.out.println("\n=== Suppression de V01 ===");
        System.out.println("Supprimé : " + a.supprimer("V01"));
        a.afficherDisponibles();
    }
}
