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
                        FuelType.valueOf(resultSet.getString("fuel_type")),
                        Transmission.valueOf(resultSet.getString("transmission")),
                        Status.valueOf(resultSet.getString("status"))

                    );

                cars.add(car);
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }

        return cars;
    }

    //Denne metode opdatere en bils status.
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

    public Car getCarById(int carId) {
        String sql = "SELECT * FROM Car WHERE car_id = ?";

        Car car = new Car();

        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, carId);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                car.setId(resultSet.getInt("car_id"));
                car.setLicensePlate(resultSet.getString("license_plate"));
                car.setVehicleNumber(resultSet.getString("vehicle_number"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setStatus(Status.valueOf(resultSet.getString("status")));
                car.setFuelType(FuelType.valueOf(resultSet.getString("fuel_type")));
                car.setTransmission(Transmission.valueOf(resultSet.getString("transmission")));
            }

        }catch(SQLException e) {
            e.printStackTrace();
        }

        return car;

    }

    //Henter alle de biler, der er i værksted.
    public ArrayList<Car> getCarsInWorkShop() {
        String sql = "SELECT * FROM Car WHERE status = ?";
        ArrayList<Car> carsInWorkShop = new ArrayList<>();

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "Værksted");
            ResultSet resultSet = statement.executeQuery();

            while(resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getInt("car_id"));
                car.setLicensePlate(resultSet.getString("license_plate"));
                car.setVehicleNumber(resultSet.getString("vehicle_number"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setStatus(Status.valueOf(resultSet.getString("status")));
                car.setFuelType(FuelType.valueOf(resultSet.getString("fuel_type")));
                car.setTransmission(Transmission.valueOf(resultSet.getString("transmission")));

                carsInWorkShop.add(car);
            }


        }catch(SQLException e) {
            e.printStackTrace();
        }

        return carsInWorkShop;
    }

    public ArrayList<Car> getAllCars() {
        String sql = "SELECT * FROM Car";

        ArrayList<Car> allCars = new ArrayList<>();

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Car car = new Car(
                        resultSet.getInt("car_id"),
                        resultSet.getString("license_plate"),
                        resultSet.getString("vehicle_number"),
                        resultSet.getString("brand"),
                        resultSet.getString("model"),
                        FuelType.valueOf(resultSet.getString("fuel_type")),
                        Transmission.valueOf(resultSet.getString("transmission")),
                        Status.valueOf(resultSet.getString("status"))
                );

                allCars.add(car);
            }

        }catch(SQLException e) {
            e.printStackTrace();
        }

        return allCars;
    }

    public void createCar(Car car) {
        String sql = "INSERT INTO Car(license_plate, vehicle_number, brand," +
                "model, fuel_type, transmission, status) VALUES(?, ?, ?, ?, ?, ?, ?)";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, car.getLicensePlate());
            statement.setString(2, car.getVehicleNumber());
            statement.setString(3, car.getBrand());
            statement.setString(4, car.getModel());
            statement.setString(5, car.getFuelType().name());
            statement.setString(6, car.getTransmission().name());
            statement.setString(7, car.getStatus().name());

            statement.executeUpdate();

        }catch(SQLException e) {
            e.printStackTrace();
        }
    }

    public void editCar(Car editedCar) {
        String sql = "UPDATE Car SET license_plate = ?, vehicle_number = ?, brand = ?," +
                     "model = ?, fuel_type = ?, transmission = ? WHERE car_id = ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, editedCar.getLicensePlate());
            statement.setString(2, editedCar.getVehicleNumber());
            statement.setString(3, editedCar.getBrand());
            statement.setString(4, editedCar.getModel());
            statement.setString(5, editedCar.getFuelType().name());
            statement.setString(6, editedCar.getTransmission().name());
            statement.setInt(7, editedCar.getId());

            statement.executeUpdate();

        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Denne metode gør det muligt at tjekke, om nummerpladen eller vognnummeret
    //allerede er i brug.
    public boolean carExists(String licensePlate, String vehicleNumber, int carId) {

        //Undersøger om nummerpladen eller vognummeret findes i databasen.
        //car_id != ? sikrer, at den bil man selv redigerer ikke tælles med.
        String sql = "SELECT * FROM Car WHERE (license_plate = ? OR vehicle_number = ?) " +
                    "AND car_id != ?";

        try(Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, licensePlate);
            statement.setString(2, vehicleNumber);
            statement.setInt(3, carId);

            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();
            //returnere true, hvis der findes et match.

        } catch (SQLException e) {
            e.printStackTrace();
        }

        //returnere false, hvis der ikke findes et match.
        return false;
    }

}