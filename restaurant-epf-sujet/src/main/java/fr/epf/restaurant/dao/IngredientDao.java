package fr.epf.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.persistence.ConnectionManager;

public class IngredientDao {

    private static IngredientDao instance = null;

    private IngredientDao() {}

    public static IngredientDao getInstance() {
        if (instance == null) {
            instance = new IngredientDao();
        }
        return instance;
    }

    private static final String FIND_ALL_QUERY =
        "SELECT id, nom, unite, stock_actuel, seuil_alerte FROM INGREDIENT";

    private static final String FIND_BY_ID_QUERY =
        "SELECT id, nom, unite, stock_actuel, seuil_alerte FROM INGREDIENT WHERE id = ?";

    private static final String UPDATE_STOCK_QUERY =
        "UPDATE INGREDIENT SET stock_actuel = ? WHERE id = ?";

    private static final String FIND_SOUS_SEUIL_QUERY =
        "SELECT id, nom, unite, stock_actuel, seuil_alerte FROM INGREDIENT WHERE stock_actuel < seuil_alerte";


    public List<Ingredient> findAll() throws DaoException {
        List<Ingredient> ingredients = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL_QUERY)) {

            ResultSet result = statement.executeQuery();

            while (result.next()) {
                Ingredient ingredient = mapRowToIngredient(result);
                ingredients.add(ingredient);
            }

            return ingredients;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la récupération des ingrédients", exception);
        }
    }

    public Ingredient findById(long id) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID_QUERY)) {

            statement.setLong(1, id);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return mapRowToIngredient(result);
            }

            return null;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la recherche de l'ingrédient", exception);
        }
    }

    public int updateStock(long id, double nouveauStock) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_STOCK_QUERY)) {

            statement.setDouble(1, nouveauStock);
            statement.setLong(2, id);

            return statement.executeUpdate();

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la mise à jour du stock", exception);
        }
    }

    public List<Ingredient> findSousSeuil() throws DaoException {
        List<Ingredient> ingredients = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_SOUS_SEUIL_QUERY)) {

            ResultSet result = statement.executeQuery();

            while (result.next()) {
                Ingredient ingredient = mapRowToIngredient(result);
                ingredients.add(ingredient);
            }

            return ingredients;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la récupération des alertes stock", exception);
        }
    }

    private Ingredient mapRowToIngredient(ResultSet result) throws SQLException {
        Ingredient ingredient = new Ingredient();
        ingredient.setId(result.getLong("id"));
        ingredient.setNom(result.getString("nom"));
        ingredient.setUnite(result.getString("unite"));
        ingredient.setStockActuel(result.getDouble("stock_actuel"));
        ingredient.setSeuilAlerte(result.getDouble("seuil_alerte"));
        return ingredient;
    }
}