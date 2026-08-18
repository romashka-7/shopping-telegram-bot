package com.blv.shoppingbot.repository;

import com.blv.shoppingbot.config.DatabaseConnection;
import com.blv.shoppingbot.model.ShoppingItem;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcShoppingRepository implements ShoppingRepository {

    private final DatabaseConnection databaseConnection;

    public JdbcShoppingRepository(DatabaseConnection databaseConnection) {
        this.databaseConnection = databaseConnection;
    }

    @Override
    public ShoppingItem save(long chatId, String name, BigDecimal price) {

        String sql = """
                INSERT INTO shopping_items (chat_id, name, price)
                VALUES (?, ?, ?)
                """;

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(
                        sql,
                        Statement.RETURN_GENERATED_KEYS
                )
        ) {

            statement.setLong(1, chatId);
            statement.setString(2, name);
            statement.setBigDecimal(3, price);

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {

                if (keys.next()) {

                    long id = keys.getLong(1);

                    return new ShoppingItem(
                            id,
                            chatId,
                            name,
                            price,
                            1
                    );
                }
            }

            throw new IllegalStateException(
                    "Database did not return generated id"
            );

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Failed to save shopping item",
                    e
            );
        }
    }

    @Override
    public List<ShoppingItem> findAllByChatId(long chatId) {

        String sql = """
                SELECT id, chat_id, name, price, quantity
                FROM shopping_items
                WHERE chat_id = ?
                ORDER BY id
                """;

        List<ShoppingItem> items = new ArrayList<>();

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setLong(1, chatId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    ShoppingItem item = new ShoppingItem(
                            resultSet.getLong("id"),
                            resultSet.getLong("chat_id"),
                            resultSet.getString("name"),
                            resultSet.getBigDecimal("price"),
                            resultSet.getInt("quantity")
                    );

                    items.add(item);
                }
            }

            return items;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Failed to load shopping items",
                    e
            );
        }
    }

    @Override
    public boolean deleteById(long chatId, long id) {

        String sql = """
                DELETE FROM shopping_items
                WHERE id = ? AND chat_id = ?
                """;

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setLong(1, id);
            statement.setLong(2, chatId);

            int affectedRows = statement.executeUpdate();

            return affectedRows > 0;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Failed to delete shopping item",
                    e
            );
        }
    }

    @Override
    public void deleteAllByChatId(long chatId) {

        String sql =
                "DELETE FROM shopping_items WHERE chat_id = ?";
        String resetSql =
                "ALTER TABLE shopping_items AUTO_INCREMENT = 1";

        try (
                Connection connection =
                        databaseConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setLong(1, chatId);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public boolean updateQuantity(long chatId, long id, int quantity) {

        String sql = """
            UPDATE shopping_items
            SET quantity = ?
            WHERE id = ? AND chat_id = ?
            """;

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, quantity);
            statement.setLong(2, id);
            statement.setLong(3, chatId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}