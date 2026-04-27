package fr.epf.restaurant.controller;

import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.service.CommandeClientService;

public class CommandeClientController {

    private final CommandeClientService service = new CommandeClientService();

    public long create(CommandeClient c) throws Exception {
        return service.creer(c);
    }

    public void preparer(CommandeClient c) throws Exception {
        service.preparer(c);
    }
}