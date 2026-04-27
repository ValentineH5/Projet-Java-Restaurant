package fr.epf.restaurant.dto;

public class LigneCommandeRequest {
    private Long platId;
    private int quantite;

    public LigneCommandeRequest() {}

    public Long getPlatId() {
        return platId;
    }

    public void setPlatId(Long platId) {
        this.platId = platId;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

}
