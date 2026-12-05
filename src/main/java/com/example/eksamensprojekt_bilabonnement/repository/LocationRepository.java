package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.Location;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@Repository
public class LocationRepository {

    @Autowired
    DataSource dataSource;

    public ArrayList<Location> getAllLocations() {
        ArrayList<Location> locations = new ArrayList<>();

        String sql = "SELECT * FROM Location";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {

            while(resultSet.next()) {
                Location location = new Location(
                        resultSet.getInt("location_id"),
                        resultSet.getString("city"),
                        resultSet.getString("street_name"),
                        resultSet.getInt("street_number")
                );

                locations.add(location);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return locations;
    }

    public Location getLocationById(int id) {
        String sql = "SELECT * FROM Location WHERE location_id = ?";
        Location location = new Location();

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                location.setId(resultSet.getInt("location_id"));
                location.setCity(resultSet.getString("city"));
                location.setStreet_name(resultSet.getString("street_name"));
                location.setStreet_number(resultSet.getInt("street_number"));
            }

        }catch(SQLException e) {
            e.printStackTrace();
        }

        return location;
    }
}
