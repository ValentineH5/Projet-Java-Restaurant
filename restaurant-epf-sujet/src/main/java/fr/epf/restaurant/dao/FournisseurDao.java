package fr.epf.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.Fournisseur;
import fr.epf.restaurant.model.CatalogueItem;
import fr.epf.restaurant.persistence.ConnectionManager;

public class FournisseurDao {

    private static FournisseurDao instance = null;

    private FournisseurDao() {}

    public static FournisseurDao getInstance() {
        if (instance == null) {
            instance = new FournisseurDao();
        }
        return instance;
    }

    private static final String FIND_ALL_QUERY =
        "SELECT id, nom, contact, email FROM FOURNISSEUR";

    private static final String FIND_BY_ID_QUERY =
        "SELECT id, nom, contact, email FROM FOURNISSEUR WHERE id = ?";

    private static final String FIND_CATALOGUE_QUERY =
        """
        SELECT fi.ingredient_id, i.nom, i.unite, fi.prix_unitaire
        FROM FOURNISSEUR_INGREDIENT fi
        JOIN INGREDIENT i ON fi.ingredient_id = i.id
        WHERE fi.fournisseur_id = ?
        """;

    public List<Fournisseur> findAll() throws DaoException {
        List<Fournisseur> fournisseurs = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_ALL_QUERY)) {

            ResultSet result = statement.executeQuery();

            while (result.next()) {
                fournisseurs.add(mapRowToFournisseur(result));
            }

            return fournisseurs;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la récupération des fournisseurs", exception);
        }
    }

    public Fournisseur findById(long id) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BY_ID_QUERY)) {

            statement.setLong(1, id);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return mapRowToFournisseur(result);
            }

            return null;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la recherche du fournisseur", exception);
        }
    }

    public List<CatalogueItem> findCatalogueByFournisseurId(long fournisseurId) throws DaoException {
        List<CatalogueItem> catalogue = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_CATALOGUE_QUERY)) {

            statement.setLong(1, fournisseurId);
            ResultSet result = statement.executeQuery();

            while (result.next()) {
                CatalogueItem item = new CatalogueItem();
                item.setIngredientId(result.getLong("ingredient_id"));
                item.setIngredientNom(result.getString("nom"));
                item.setIngredientUnite(result.getString("unite"));
                item.setPrixUnitaire(result.getDouble("prix_unitaire"));

                catalogue.add(item);
            }

            return catalogue;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la récupération du catalogue", exception);
        }
    }

    private Fournisseur mapRowToFournisseur(ResultSet result) throws SQLException {
        Fournisseur fournisseur = new Fournisseur();
        fournisseur.setId(result.getLong("id"));
        fournisseur.setNom(result.getString("nom"));
        fournisseur.setContact(result.getString("contact"));
        fournisseur.setEmail(result.getString("email"));
        return fournisseur;
    }
}
