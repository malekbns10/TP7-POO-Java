public class TestTrajet {
    public static void main(String[] args) {
        TrajetGuidé t = new TrajetGuidé("El Jem", 42, "Sami");
        System.out.println(t);
        System.out.println(t.getDestination());
        System.out.println(t.getDistance());
    }
}
