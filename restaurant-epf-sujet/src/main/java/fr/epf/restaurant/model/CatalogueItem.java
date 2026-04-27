package fr.epf.restaurant.model;

public class CatalogueItem {
    private long ingredientId;
    private String ingredientNom;
    private String ingredientUnite;
    private double prixUnitaire;

    public long getIngredientId() {
        return ingredientId;
    }
    public void setIngredientId(long ingredientId) {
        this.ingredientId = ingredientId;
    }
    public String getIngredientNom() {
        return ingredientNom;
    }
    public void setIngredientNom(String ingredientNom) {
        this.ingredientNom = ingredientNom;
    }
    public String getIngredientUnite() {
        return ingredientUnite;
    }
    public void setIngredientUnite(String ingredientUnite) {
        this.ingredientUnite = ingredientUnite;
    }
    public double getPrixUnitaire() {
        return prixUnitaire;
    }
    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

}
