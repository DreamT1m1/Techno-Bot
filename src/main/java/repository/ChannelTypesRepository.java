package repository;

import database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ChannelTypesRepository {

    public boolean isChannelSaved(String id) throws SQLException {
        try (Connection connection = Database.getDataSource().getConnection()) {
            String sql = """
                    SELECT EXISTS (
                        SELECT 1
                        FROM channel_types
                        WHERE channel_id = ?
                    )
                    """;
            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getBoolean(1);
                }
            }
        }
        return false;
    }

    public void save (String id, String description, String type) throws SQLException {
        try (Connection connection = Database.getDataSource().getConnection()) {
            String sql = """
                    INSERT INTO channel_types
                        (channel_id, description, type)
                    VALUES (?, ?, ?)
                    """;
            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, id);
            preparedStatement.setString(2, description);
            preparedStatement.setString(3, type);

            preparedStatement.executeUpdate();
        }
    }
}
