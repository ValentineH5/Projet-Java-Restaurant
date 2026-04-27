package fr.epf.restaurant.controller;

import java.util.List;

public class CreerCommandeFournisseurRequest {
    private int fournisseurId;
    private List<LigneCommandeFournisseur> lignes;
    //LigneCommandeFournisseur lignes;

    public CreerCommandeFournisseurRequest(int fournisseurId, LigneCommandeFournisseur lignes) {
        this.fournisseurId = fournisseurId;
        // this.lignes = lignes;
        this.lignes.add(lignes);
    }

    public int getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(int fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public List<LigneCommandeFournisseur> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeFournisseur> lignes) {
        this.lignes = lignes;
    }

}
