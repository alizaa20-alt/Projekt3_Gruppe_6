package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@Repository
public class CustomerRepository {

    @Autowired
    DataSource dataSource;

    public ArrayList<Customer> getAllCustomers() {
        ArrayList<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM Customer";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Customer customer = new Customer(
                        resultSet.getInt("customer_id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone_number")
                );

                customers.add(customer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customers;
    }

    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM Customer WHERE customer_id = ?";
        Customer customer = new Customer();

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                customer.setId(resultSet.getInt("customer_id"));
                customer.setFirstName(resultSet.getString("first_name"));
                customer.setLastName(resultSet.getString("last_name"));
                customer.setEmail(resultSet.getString("email"));
                customer.setPhoneNumber(resultSet.getString("phone_number"));
            }

        }catch(SQLException e) {
            e.printStackTrace();
        }

        return customer;
    }

    public void createCustomer(Customer customer) {
        String sql = "INSERT INTO Customer(first_name, last_name, email, phone_number)" +
                     "VALUES(?, ?, ?, ?)";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, customer.getFirstName());
            statement.setString(2, customer.getLastName());
            statement.setString(3, customer.getEmail());
            statement.setString(4, customer.getPhoneNumber());

            statement.executeUpdate();

        }catch(SQLException e) {
            e.printStackTrace();
        }
    }

    //Denne metode undersøger, om en email allerede er i brug.
    //Når man opretter en kunde undersøges alle emails.
    //Når man redigere en kunde undersøges alle emails, undtagen den kunde man redigere.
    // Dette er for at sikre, at man ikke bruger den samme email.
    public boolean emailExists(String email, int id) {
        String sql = "SELECT * FROM Customer WHERE email = ? AND customer_id != ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);
            statement.setInt(2, id);

            ResultSet resultSet = statement.executeQuery();

            return resultSet.next();

        }catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public void editCustomer(Customer editedCustomer) {
        String sql = "UPDATE Customer SET first_name = ?, last_name = ?, " +
                "email = ?, phone_number = ? WHERE customer_id = ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, editedCustomer.getFirstName());
            statement.setString(2, editedCustomer.getLastName());
            statement.setString(3, editedCustomer.getEmail());
            statement.setString(4, editedCustomer.getPhoneNumber());
            statement.setInt(5, editedCustomer.getId());

            statement.executeUpdate();

        }catch(SQLException e) {
            e.printStackTrace();
        }
    }
}