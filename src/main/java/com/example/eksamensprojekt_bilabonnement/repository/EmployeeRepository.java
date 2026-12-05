package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.Employee;
import com.example.eksamensprojekt_bilabonnement.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class EmployeeRepository {

    @Autowired
    DataSource dataSource;

    public Employee login(String username, String password) {
        String sql = "SELECT * FROM Employee WHERE username = ? AND password = ?";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Employee employee = new Employee();

                employee.setId(resultSet.getInt("employee_id"));
                employee.setUsername(resultSet.getString("username"));
                employee.setPassword(resultSet.getString("password"));
                employee.setRole(Role.valueOf(resultSet.getString("role")));

                return employee;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM Employee WHERE employee_id = ?";
        Employee employee = new Employee();

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                employee.setId(resultSet.getInt("employee_id"));
                employee.setUsername(resultSet.getString("username"));
                employee.setPassword(resultSet.getString("password"));
                employee.setRole(Role.valueOf(resultSet.getString("role")));
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }

        return employee;
    }
}
