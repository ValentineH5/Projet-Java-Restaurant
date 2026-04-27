package fr.epf.restaurant.model;

public class IngredientQuantite {
    private Long ingredientId;
    private double quantite;

    public IngredientQuantite(Long ingredientId, double quantite) {
        this.ingredientId = ingredientId;
        this.quantite = quantite;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public double getQuantite() {
        return quantite;
    }
}
