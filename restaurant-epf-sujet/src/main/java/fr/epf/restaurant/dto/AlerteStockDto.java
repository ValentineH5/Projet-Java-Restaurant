package fr.epf.restaurant.dto;

public class AlerteStockDto {
    private Long ingredientId;
    private String nom;
    private double stockActuel;
    private double seuilAlerte;

    public AlerteStockDto() {}

    public AlerteStockDto(Long ingredientId, String nom, double stockActuel, double seuilAlerte) {
        this.ingredientId = ingredientId;
        this.nom = nom;
        this.stockActuel = stockActuel;
        this.seuilAlerte = seuilAlerte;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getStockActuel() {
        return stockActuel;
    }

    public void setStockActuel(double stockActuel) {
        this.stockActuel = stockActuel;
    }

    public double getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(double seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }
}
