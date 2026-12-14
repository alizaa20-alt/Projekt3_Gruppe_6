package com.example.eksamensprojekt_bilabonnement.repository;

import com.example.eksamensprojekt_bilabonnement.model.DamageReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;

@Repository
public class DamageReportRepository {

    @Autowired
    DataSource dataSource;

    public int createDamageReport(DamageReport report) {
        String sql = "INSERT INTO Damage_report(rental_agreement_id, report_date, employee_id, total_price)" +
                "VALUES(?, ?, ?, ?)";

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, report.getRentalAgreementId());
            statement.setDate(2, Date.valueOf(report.getReportDate()));
            statement.setInt(3, report.getEmployeeId());
            statement.setDouble(4, report.getTotalPrice());

            statement.executeUpdate();

            ResultSet resultSet = statement.getGeneratedKeys();
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;

    }

    public ArrayList<DamageReport> getAllDamageRepports() {
        String sql = "SELECT * FROM Damage_report";

        ArrayList<DamageReport> damageReports = new ArrayList<>();

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {

            while(resultSet.next()) {
                DamageReport damageReport = new DamageReport(
                        resultSet.getInt("damage_report_id"),
                        resultSet.getInt("rental_agreement_id"),
                        resultSet.getDate("report_date").toLocalDate(),
                        resultSet.getInt("employee_id"),
                        resultSet.getDouble("total_price")
                );

                damageReports.add(damageReport);
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }

        return damageReports;
    }

    public DamageReport getDamageReportById(int id) {
        String sql = "SELECT * FROM Damage_report WHERE damage_report_id = ?";

        DamageReport damageReport = new DamageReport();

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                damageReport.setId(resultSet.getInt("damage_report_id"));
                damageReport.setRentalAgreementId(resultSet.getInt("rental_agreement_id"));
                damageReport.setReportDate(resultSet.getDate("report_date").toLocalDate());
                damageReport.setEmployeeId(resultSet.getInt("employee_id"));
                damageReport.setTotalPrice(resultSet.getDouble("total_price"));
            }


        }catch(SQLException e) {
            e.printStackTrace();
        }

        return damageReport;
    }

    public void updateDamageReport(DamageReport report) {
        String sql = "UPDATE Damage_report SET total_price = ? WHERE damage_report_id = ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, report.getTotalPrice());
            statement.setInt(2, report.getId());

            statement.executeUpdate();

        }catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
