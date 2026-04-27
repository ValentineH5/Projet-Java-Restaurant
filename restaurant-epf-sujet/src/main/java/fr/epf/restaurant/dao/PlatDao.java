package fr.epf.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.IngredientQuantite;
import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.persistence.ConnectionManager;

public class PlatDao {
    private static PlatDao instance = null;

    private PlatDao() {}

    public static PlatDao getInstance() {
        if (instance == null) {
            instance = new PlatDao();
        }
        return instance;
    }

    private static final String FIND_ALL_QUERY =
        "SELECT id, nom, description, prix FROM PLAT";

    private static final String FIND_BY_ID_QUERY =
        "SELECT id, nom, description, prix FROM PLAT WHERE id = ?";

    private static final String FIND_INGREDIENTS_BY_PLAT =
        "SELECT ingredient_id, quantite_requise FROM PLAT_INGREDIENT WHERE plat_id = ?";


    public List<Plat> findAll() throws DaoException {
        List<Plat> plats = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL_QUERY)) {

            ResultSet result = statement.executeQuery();

            while (result.next()) {
                Plat p = mapRowToPlat(result);
                plats.add(p);
            }

            return plats;

        } catch (SQLException e) {
            throw new DaoException("Erreur lors de la récupération des plats", e);
        }
    }

    public Plat findById(long id) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID_QUERY)) {

            statement.setLong(1, id);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return mapRowToPlat(result);
            }

            return null;

        } catch (SQLException e) {
            throw new DaoException("Erreur lors de la recherche du plat", e);
        }
    }

    public List<IngredientQuantite> findIngredientsByPlatId(long platId) throws DaoException {
        List<IngredientQuantite> ingredients = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_INGREDIENTS_BY_PLAT)) {

            statement.setLong(1, platId);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                IngredientQuantite ingredientQuantite = new IngredientQuantite(
                    result.getLong("ingredient_id"),
                    result.getDouble("quantite_requise")
                );
                ingredients.add(ingredientQuantite);
            }

            return ingredients;

        } catch (SQLException e) {
            throw new DaoException("Erreur lors de la récupération des ingrédients du plat", e);
        }
    }

    private Plat mapRowToPlat(ResultSet result) throws SQLException {
        Plat plat = new Plat();
        plat.setId(result.getLong("id"));
        plat.setNom(result.getString("nom"));
        plat.setDescription(result.getString("description"));
        plat.setPrix(result.getDouble("prix"));
        return plat;
    }

}
