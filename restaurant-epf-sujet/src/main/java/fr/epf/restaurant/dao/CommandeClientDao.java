package fr.epf.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.LigneCommandeClient;
import fr.epf.restaurant.persistence.ConnectionManager;

public class CommandeClientDao {

    private static CommandeClientDao instance = null;

    private CommandeClientDao() {}

    public static CommandeClientDao getInstance() {
        if (instance == null) {
            instance = new CommandeClientDao();
        }
        return instance;
    }

    private static final String INSERT_COMMANDE =
        "INSERT INTO COMMANDE_CLIENT(client_id) VALUES(?)";

    private static final String INSERT_LIGNE =
        "INSERT INTO LIGNE_COMMANDE_CLIENT(commande_client_id, plat_id, quantite) VALUES(?, ?, ?)";

    public long create(CommandeClient commande) throws DaoException {
        try (Connection c = ConnectionManager.getConnection()) {
            c.setAutoCommit(false);

            PreparedStatement ps = c.prepareStatement(INSERT_COMMANDE, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, commande.getClientId());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (!keys.next()) {
                throw new DaoException("Erreur ID");
            }

            long id = keys.getLong(1);

            for (LigneCommandeClient l : commande.getLignes()) {
                PreparedStatement psL = c.prepareStatement(INSERT_LIGNE);
                psL.setLong(1, id);
                psL.setLong(2, l.getPlatId());
                psL.setInt(3, l.getQuantite());
                psL.executeUpdate();
            }

            c.commit();
            return id;

        } catch (SQLException e) {
            throw new DaoException("Erreur création commande client", e);
        }
    }
}