package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.Car;
import com.example.eksamensprojekt_bilabonnement.model.FuelType;
import com.example.eksamensprojekt_bilabonnement.model.Status;
import com.example.eksamensprojekt_bilabonnement.model.Transmission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@Repository
public class CarRepository {

    @Autowired
    DataSource dataSource;

    public ArrayList<Car> getAllAvailableCars() {
        ArrayList<Car> cars = new ArrayList<>();

        String sql = "SELECT * FROM Car WHERE status = 'Ledig'";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {

            while(resultSet.next()) {
                Car car = new Car(
                        resultSet.getInt("car_id"),
                        resultSet.getString("license_plate"),
                        resultSet.getString("vehicle_number"),
                        resultSet.getString("brand"),
                        resultSet.getString("model"),
                        Status.valueOf(resultSet.getString("status")),
                        FuelType.valueOf(resultSet.getString("fuel_type")),
                        Transmission.valueOf(resultSet.getString("transmission"))

                );

                cars.add(car);
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }

        return cars;
    }

    public void updateCarStatus(int carId, Status status) {
        String sql = "UPDATE Car SET status = ? WHERE car_id = ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status.name());
            statement.setInt(2, carId);

            statement.executeUpdate();


        }catch(SQLException e) {
            e.printStackTrace();
        }

    }

}