public class Main {
    public static void main(String[] args) {

        Service s1 = new Service("Chirurgie esthétique", "Chirurgie", "Tunis", 1500, true);
        Service s2 = new Service("Greffe capillaire", "Beauté", "Sousse", 1200, true);

        // 🔍 Recherche
        System.out.println("=== Recherche ===");
        if (s1.correspondARecherche("chirurgie")) {
            System.out.println(s1);
        }

        // 🎯 Filtrage
        System.out.println("\n=== Filtrage ===");
        if (s1.filtrerCombine("Tunis", null, 2000)) {
            System.out.println(s1);
        }
        if (s2.filtrerCombine("Tunis", null, 2000)) {
            System.out.println(s2);
        }
    }
}