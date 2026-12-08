public class TestString {
    public static void main(String[] args) {
        String ville = "Mahdia";
        String activite = "Visite guidée";
        String texte = "Java et la POO";

        // 1. Longueur de la chaîne ville
        System.out.println("1. Longueur : " + ville.length());

        // 2. Premier caractère de ville
        System.out.println("2. Premier caractère : " + ville.charAt(0));

        // 3. Les trois premiers caractères
        System.out.println("3. Trois premiers : " + ville.substring(0, 3));

        // 4. Concaténation de ville et activite
        System.out.println("4. Concaténation : " + ville + " - " + activite);

        // 5. Comparaison de deux chaînes
        System.out.println("5. ville égale à activite ? " + ville.equals(activite));

        // 6. Conversion d'un nombre en String
        int nombre = 25;
        String s = String.valueOf(nombre);
        System.out.println("6. Nombre en String : " + s);

        // 7. Conversion d'une chaîne en entier
        String annee = "2026";
        int n = Integer.parseInt(annee);
        System.out.println("7. Chaîne en entier : " + n);

        // 8. ville en majuscules
        System.out.println("8. Majuscules : " + ville.toUpperCase());

        // 9. Copie de ville dans une autre variable
        String copie = ville;
        System.out.println("9. Copie : " + copie);
    }
}
