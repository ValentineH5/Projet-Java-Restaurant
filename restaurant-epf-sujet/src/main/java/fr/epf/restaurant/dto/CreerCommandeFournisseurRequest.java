package fr.epf.restaurant.dto;

import java.util.List;

public class CreerCommandeFournisseurRequest {
    private Long fournisseurId;
    private List<LigneCommandeRequest> lignes;

    public CreerCommandeFournisseurRequest() {
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long clientId) {
        this.fournisseurId = clientId;
    }

    public List<LigneCommandeRequest> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeRequest> lignes) {
        this.lignes = lignes;
    }
}
