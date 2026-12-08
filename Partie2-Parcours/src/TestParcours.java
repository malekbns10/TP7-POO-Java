public class TestParcours {
    public static void main(String[] args) {
        Parcours p1 = new Parcours("Médina", "Mahdia", 2);
        Parcours p2 = new Parcours("Ribat", "Monastir", 3);
        ParcoursGuide p3 = new ParcoursGuide("Amphithéâtre", "El Jem", 4, "Sami");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        p1.setDuree(5);
        System.out.println(p1);
    }
}
