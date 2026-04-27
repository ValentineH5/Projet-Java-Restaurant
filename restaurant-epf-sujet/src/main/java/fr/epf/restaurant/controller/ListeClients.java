package fr.epf.restaurant.controller;

import java.util.List;

import fr.epf.restaurant.model.Client;

public class ListeClients {
    private List<Client> listeClients;

    public ListeClients() {
    }

    public ListeClients(List<Client> listeClients) {
        this.listeClients = listeClients;
    }

    public List<Client> ajoutClient(Client client) {
        listeClients.add(client);
        return listeClients;
    }

    public List<Client> getListeClients() {
        return listeClients;
    }

}
