package fr.epf.restaurant.controller;

import fr.epf.restaurant.model.CommandeFournisseur;
import fr.epf.restaurant.service.CommandeFournisseurService;

public class CommandeFournisseurController {

    private final CommandeFournisseurService service = new CommandeFournisseurService();

    public long create(CommandeFournisseur c) throws Exception {
        return service.creer(c);
    }

    public void recevoir(CommandeFournisseur c) throws Exception {
        service.recevoir(c);
    }
}