package fr.epf.restaurant.model;

import java.time.LocalDateTime;
import java.util.List;


public class CommandeClient {
    private Long id;
    private Long clientId;
    private LocalDateTime dateCommande;
    private String statut;
    private List<LigneCommandeClient> lignes;

    public CommandeClient() {}

    public CommandeClient(Long id, Long clientId, LocalDateTime dateCommande, String statut) {
        this.id = id;
        this.clientId = clientId;
        this.dateCommande = dateCommande;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public List<LigneCommandeClient> getLignes() {
        return lignes;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setLignes(List<LigneCommandeClient> lignes) {
        this.lignes = lignes;
    }

}

