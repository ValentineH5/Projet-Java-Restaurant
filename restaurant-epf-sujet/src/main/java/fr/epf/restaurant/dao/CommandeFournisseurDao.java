package fr.epf.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.CommandeFournisseur;
import fr.epf.restaurant.model.LigneCommandeFournisseur;
import fr.epf.restaurant.persistence.ConnectionManager;

public class CommandeFournisseurDao {

    private static CommandeFournisseurDao instance = null;

    private CommandeFournisseurDao() {}

    public static CommandeFournisseurDao getInstance() {
        if (instance == null) {
            instance = new CommandeFournisseurDao();
        }
        return instance;
    }

    private static final String INSERT_COMMANDE =
        "INSERT INTO COMMANDE_FOURNISSEUR(fournisseur_id) VALUES(?)";

    private static final String INSERT_LIGNE =
        "INSERT INTO LIGNE_COMMANDE_FOURNISSEUR " +
        "(commande_fournisseur_id, ingredient_id, quantite_commandee, prix_unitaire) " +
        "VALUES (?, ?, ?, ?)";

    public long create(CommandeFournisseur commande) throws DaoException {
        try (Connection c = ConnectionManager.getConnection()) {
            c.setAutoCommit(false);

            PreparedStatement ps = c.prepareStatement(INSERT_COMMANDE, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, commande.getFournisseurId());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            long id = keys.getLong(1);

            for (LigneCommandeFournisseur l : commande.getLignes()) {
                PreparedStatement psL = c.prepareStatement(INSERT_LIGNE);
                psL.setLong(1, id);
                psL.setLong(2, l.getIngredientId());
                psL.setDouble(3, l.getQuantite());
                psL.setDouble(4, l.getPrixUnitaire());
                psL.executeUpdate();
            }

            c.commit();
            return id;

        } catch (SQLException e) {
            throw new DaoException("Erreur commande fournisseur", e);
        }
    }
}