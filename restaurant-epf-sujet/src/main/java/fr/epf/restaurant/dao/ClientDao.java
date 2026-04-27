package fr.epf.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fr.epf.restaurant.exception.DaoException;
import fr.epf.restaurant.model.Client;
import fr.epf.restaurant.persistence.ConnectionManager;

public class ClientDao {

    private static ClientDao instance = null;

    private ClientDao() {}

    public static ClientDao getInstance() {
        if (instance == null) {
            instance = new ClientDao();
        }
        return instance;
    }

    private static final String CREATE_CLIENT_QUERY =
        "INSERT INTO CLIENT(nom, prenom, email, telephone) VALUES(?, ?, ?, ?)";

    private static final String FIND_CLIENT_QUERY =
        "SELECT id, nom, prenom, email, telephone FROM CLIENT WHERE id=?";

    private static final String FIND_CLIENTS_QUERY =
        "SELECT id, nom, prenom, email, telephone FROM CLIENT";

    private static final String DELETE_CLIENT_QUERY =
        "DELETE FROM CLIENT WHERE id=?";

    public long create(Client client) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                 CREATE_CLIENT_QUERY, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, client.getNom());
            statement.setString(2, client.getPrenom());
            statement.setString(3, client.getEmail());
            statement.setString(4, client.getTelephone());

            statement.executeUpdate();

            ResultSet generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getLong(1);
            } else {
                throw new DaoException("Aucun ID généré pour le client");
            }

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la création du client", exception);
        }
    }

    public Client findById(long id) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_CLIENT_QUERY)) {

            statement.setLong(1, id);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return mapRowToClient(result);
            }

            return null;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la recherche du client", exception);
        }
    }

    public List<Client> findAll() throws DaoException {
        List<Client> clients = new ArrayList<>();

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_CLIENTS_QUERY)) {

            ResultSet result = statement.executeQuery();

            while (result.next()) {
                Client client = mapRowToClient(result);
                clients.add(client);
            }

            return clients;

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la récupération des clients", exception);
        }
    }

    public int delete(long id) throws DaoException {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_CLIENT_QUERY)) {

            statement.setLong(1, id);
            return statement.executeUpdate();

        } catch (SQLException exception) {
            throw new DaoException("Erreur lors de la suppression du client", exception);
        }
    }

    private Client mapRowToClient(ResultSet result) throws SQLException {
        Client client = new Client();
        client.setId(result.getLong("id"));
        client.setNom(result.getString("nom"));
        client.setPrenom(result.getString("prenom"));
        client.setEmail(result.getString("email"));
        client.setTelephone(result.getString("telephone"));
        return client;
    }
}