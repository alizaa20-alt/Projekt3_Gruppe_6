package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.RentalAgreement;
import com.example.eksamensprojekt_bilabonnement.model.Status;
import com.example.eksamensprojekt_bilabonnement.model.SubscriptionType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.example.eksamensprojekt_bilabonnement.model.DashboardStats;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import javax.xml.crypto.Data;
import java.sql.*;
import java.util.ArrayList;

@Repository
public class RentalAgreementRepository {

    @Autowired
    DataSource dataSource;

    public void createRentalAgreement(RentalAgreement agreement) {

        String sql = "INSERT INTO Rental_agreement (employee_id, car_id, customer_id, pickup_location_id," +
                "return_location_id, subscription_type, price, start_date, end_date)" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, agreement.getEmployeeId());
            statement.setInt(2, agreement.getCarId());
            statement.setInt(3, agreement.getCustomerId());
            statement.setInt(4, agreement.getPickupLocationId());
            statement.setInt(5, agreement.getReturnLocationId());
            statement.setString(6, agreement.getSubscriptionType().name());
            statement.setDouble(7, agreement.getPrice());
            statement.setDate(8, Date.valueOf(agreement.getStartDate()));
            statement.setDate(9, Date.valueOf(agreement.getEndDate()));

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<RentalAgreement> getAllRentalAgreements() {
        ArrayList<RentalAgreement> rentalAgreements = new ArrayList<>();

        String sql = "SELECT * FROM Rental_agreement";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                RentalAgreement rentalAgreement = new RentalAgreement(
                        resultSet.getInt("rental_agreement_id"),
                        resultSet.getInt("employee_id"),
                        resultSet.getInt("car_id"),
                        resultSet.getInt("customer_id"),
                        resultSet.getInt("pickup_location_id"),
                        resultSet.getInt("return_location_id"),
                        SubscriptionType.valueOf(resultSet.getString("subscription_type")),
                        resultSet.getDouble("price"),
                        resultSet.getDate("start_date").toLocalDate(),
                        resultSet.getDate("end_date").toLocalDate()
                );

                rentalAgreements.add(rentalAgreement);
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rentalAgreements;
    }

    public RentalAgreement getRentalAgreementById(int id) {
        String sql = "SELECT * FROM Rental_agreement WHERE rental_agreement_id = ?";
        RentalAgreement rentalAgreement = new RentalAgreement();


        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                rentalAgreement.setId(resultSet.getInt("rental_agreement_id"));
                rentalAgreement.setEmployeeId(resultSet.getInt("employee_id"));
                rentalAgreement.setCarId(resultSet.getInt("car_id"));
                rentalAgreement.setCustomerId(resultSet.getInt("customer_id"));
                rentalAgreement.setPickupLocationId(resultSet.getInt("pickup_location_id"));
                rentalAgreement.setReturnLocationId(resultSet.getInt("return_location_id"));
                rentalAgreement.setSubscriptionType(SubscriptionType.valueOf(resultSet.getString("subscription_type")));
                rentalAgreement.setPrice(resultSet.getDouble("price"));
                rentalAgreement.setStartDate(resultSet.getDate("start_date").toLocalDate());
                rentalAgreement.setEndDate(resultSet.getDate("end_date").toLocalDate());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rentalAgreement;
    }

    public void editAgreement(RentalAgreement agreement) {

        String sql = "UPDATE Rental_agreement SET car_id = ?, customer_id = ?, pickup_location_id = ?," +
                "return_location_id = ?, subscription_type = ?, price = ?, start_date = ?, end_date = ?" +
                "WHERE rental_agreement_id = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, agreement.getCarId());
            statement.setInt(2, agreement.getCustomerId());
            statement.setInt(3, agreement.getPickupLocationId());
            statement.setInt(4, agreement.getReturnLocationId());
            statement.setString(5, agreement.getSubscriptionType().name());
            statement.setDouble(6, agreement.getPrice());
            statement.setDate(7, Date.valueOf(agreement.getStartDate()));
            statement.setDate(8, Date.valueOf(agreement.getEndDate()));
            statement.setInt(9, agreement.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
