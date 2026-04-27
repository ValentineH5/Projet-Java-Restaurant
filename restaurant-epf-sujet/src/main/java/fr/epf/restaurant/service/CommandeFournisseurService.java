package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.CommandeFournisseur;
import fr.epf.restaurant.model.LigneCommandeFournisseur;


public class CommandeFournisseurService {

    private final CommandeFournisseurDao dao = CommandeFournisseurDao.getInstance();
    private final StockService stockService = new StockService();

    public long creer(CommandeFournisseur c) throws DaoException {
        return dao.create(c);
    }

    public void recevoir(CommandeFournisseur c) throws DaoException {
        for (LigneCommandeFournisseur l : c.getLignes()) {
            stockService.ajouter(l.getIngredientId(), l.getQuantite());
        }
    }
}