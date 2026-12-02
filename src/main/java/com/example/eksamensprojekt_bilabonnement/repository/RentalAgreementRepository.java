package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.RentalAgreement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class RentalAgreementRepository {

    @Autowired
    DataSource dataSource;

    public void createRentalAgreement(RentalAgreement agreement) {

        String sql = "INSERT INTO Rental_agreement (employee_id, car_id, customer_id, pickup_location_id," +
                "return_location_id, subscription_type, price, start_date, end_date)" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection connection = dataSource.getConnection();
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


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
