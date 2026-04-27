package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.ClientDao;
import fr.epf.restaurant.model.Client;
import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clients")

public class ClientController {

    private final ClientDao dao = ClientDao.getInstance();

    public List<Client> getAll() throws Exception {
        return dao.findAll();
    }

    public long create(Client c) throws Exception {
        return dao.create(c);
    }
}