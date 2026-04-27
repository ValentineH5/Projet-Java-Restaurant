package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.Ingredient;

import java.util.List;

public class StockService {

    private final IngredientDao ingredientDao = IngredientDao.getInstance();

    public void consommer(long ingredientId, double quantite) throws DaoException {
        Ingredient i = ingredientDao.findById(ingredientId);
        ingredientDao.updateStock(ingredientId, i.getStockActuel() - quantite);
    }

    public void ajouter(long ingredientId, double quantite) throws DaoException {
        Ingredient i = ingredientDao.findById(ingredientId);
        ingredientDao.updateStock(ingredientId, i.getStockActuel() + quantite);
    }

    public List<Ingredient> alertes() throws DaoException {
        return ingredientDao.findSousSeuil();
    }
}