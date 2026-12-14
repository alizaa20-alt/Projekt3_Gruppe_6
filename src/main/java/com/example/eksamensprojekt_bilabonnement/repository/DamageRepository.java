package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.Damage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@Repository
public class DamageRepository {

    @Autowired
    DataSource dataSource;


    public void createDamage(Damage damage) {

        String sql = "INSERT INTO Damage (description, price, damage_report_id) VALUES (?, ?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, damage.getDescription());
            statement.setDouble(2, damage.getPrice());
            statement.setInt(3, damage.getDamageReportId());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public ArrayList<Damage> getDamagesByDamageReportId(int id) {
        String sql = "SELECT * FROM Damage WHERE damage_report_id = ?";
        ArrayList<Damage> damages = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Damage damage = new Damage(
                        resultSet.getInt("damage_id"),
                        resultSet.getString("description"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("damage_report_id")
                );

                damages.add(damage);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return damages;
    }

    public void editDamage(Damage damage) {

        String sql = "UPDATE Damage SET description = ?, price = ? WHERE damage_id = ? ";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, damage.getDescription());
            statement.setDouble(2, damage.getPrice());
            statement.setInt(3, damage.getDamageId());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteDamage(int damageId) {
        String sql = "DELETE FROM Damage WHERE damage_id = ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){

            statement.setInt(1, damageId);
            statement.executeUpdate();

        }catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
