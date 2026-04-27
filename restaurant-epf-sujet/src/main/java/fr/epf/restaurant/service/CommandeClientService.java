package fr.epf.restaurant.service;

import java.util.List;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dao.PlatDao;
import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.IngredientQuantite;
import fr.epf.restaurant.model.LigneCommandeClient;


public class CommandeClientService {

    private final CommandeClientDao dao = CommandeClientDao.getInstance();
    private final PlatDao platDao = PlatDao.getInstance();
    private final StockService stockService = new StockService();

    public long creer(CommandeClient c) throws DaoException {
        return dao.create(c);
    }

    public void preparer(CommandeClient c) throws DaoException {
        for (LigneCommandeClient l : c.getLignes()) {
            List<IngredientQuantite> ingredients = platDao.findIngredientsByPlatId(l.getPlatId());
            for (IngredientQuantite iq : ingredients) {
                stockService.consommer(iq.getIngredientId(), iq.getQuantite() * l.getQuantite());
            }
        }
    }
}