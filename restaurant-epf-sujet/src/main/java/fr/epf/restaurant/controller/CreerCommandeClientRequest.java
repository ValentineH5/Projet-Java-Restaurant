package fr.epf.restaurant.controller;

import java.util.List;

public class CreerCommandeClientRequest {
    private int clientId;
    private List<LigneCommandeClient> lignes;
    //LigneCommandeClient lignes;

    public CreerCommandeClientRequest(int clientId, LigneCommandeClient lignes) {
        this.clientId = clientId;
        this.lignes.add(lignes);
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public List<LigneCommandeClient> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeClient> lignes) {
        this.lignes = lignes;
    }

}
