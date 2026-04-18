public class Service {
    private String nom;
    private String categorie;
    private String localisation;
    private double prix;
    private boolean disponible;

    public Service(String nom, String categorie, String localisation, double prix, boolean disponible) {
        this.nom = nom;
        this.categorie = categorie;
        this.localisation = localisation;
        this.prix = prix;
        this.disponible = disponible;
    }

    public boolean correspondARecherche(String motCle) {
        if (motCle == null) return false;

        motCle = motCle.toLowerCase();

        return nom.toLowerCase().contains(motCle)
                || categorie.toLowerCase().contains(motCle)
                || localisation.toLowerCase().contains(motCle);
    }

    public boolean filtrerCombine(String localisation, String categorie, double prixMax) {
        if (!disponible) return false;

        if (localisation != null && !this.localisation.equalsIgnoreCase(localisation)) return false;
        if (categorie != null && !this.categorie.equalsIgnoreCase(categorie)) return false;
        if (prixMax > 0 && this.prix > prixMax) return false;

        return true;
    }

    @Override
    public String toString() {
        return nom + " | " + categorie + " | " + localisation + " | " + prix + " DT";
    }
}