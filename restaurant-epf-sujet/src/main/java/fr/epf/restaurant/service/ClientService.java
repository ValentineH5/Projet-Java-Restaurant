package fr.epf.restaurant.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.epf.restaurant.dao.ClientDao;
import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.exception.ServiceException;
import fr.epf.restaurant.model.Client;

@Service
public class ClientService {

    private ClientDao clientDao;
    public static ClientService instance;

    private ClientService() {
        this.clientDao = ClientDao.getInstance();
    }

    public static ClientService getInstance() {
        if (instance == null) {
            instance = new ClientService();
        }

        return instance;
    }

    public long create(Client client) throws ServiceException {
        validateClient(client);

        // Transformation : nom en MAJUSCULES
        client.setNom(client.getNom().toUpperCase());

        try {
            return clientDao.create(client);
        } catch (DaoException e) {
            throw new ServiceException("Erreur lors de la création du client", e);
        }
    }

    public Client findById(long id) throws ServiceException {
        try {
            return clientDao.findById(id);
        } catch (DaoException e) {
            throw new ServiceException("Erreur lors de la recherche du client par ID", e);
        }
    }

    public List<Client> findAll() throws ServiceException {
        try {
            return clientDao.findAll();
        } catch (DaoException e) {
            throw new ServiceException("Erreur lors de la récupération de tous les clients", e);
        }
    }

    private void validateClient(Client client) throws ServiceException {
        if (client.getNom() == null || client.getNom().trim().isEmpty()) {
            throw new ServiceException("Le nom du client est obligatoire");
        }
        if (client.getPrenom() == null || client.getPrenom().trim().isEmpty()) {
            throw new ServiceException("Le prénom du client est obligatoire");
        }
    }
}