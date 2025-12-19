package edu.mce.aravindkumar.mobileshop.repositories;

import edu.mce.aravindkumar.mobileshop.interfaces.MobileCRUD;
import edu.mce.aravindkumar.mobileshop.models.Mobile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MobileRepository implements MobileCRUD {

    private List<Mobile> mobiles = new ArrayList<>();

    private static final String URL = "jdbc:mysql://localhost:3306/mobile_db";
    private static final String USER = "root";
    private static final String PASS = "cse123";

    @Override
    public int createMobile(Mobile mobile) {
        String query =
                "INSERT INTO mobile (brand, model, year_launched, price) VALUES (?, ?, ?, ?)";

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());

            return ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error creating mobile: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public List<Mobile> readMobiles() {

        mobiles.clear();
        String query = "SELECT id, brand, model, year_launched, price FROM mobile";

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                mobiles.add(
                        new Mobile(
                                rs.getLong("id"),
                                rs.getString("brand"),
                                rs.getString("model"),
                                rs.getInt("year_launched"),
                                rs.getDouble("price")
                        )
                );
            }

        } catch (SQLException e) {
            System.err.println("Error reading mobiles: " + e.getMessage());
        }

        return mobiles;
    }

    @Override
    public int updateMobiles(Mobile mobile) {
        String query =
                "UPDATE mobile SET brand=?, model=?, year_launched=?, price=? WHERE id=?";

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());
            ps.setLong(5, mobile.getId());

            return ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error updating mobile: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public int deleteMobiles(Long id) {
        String query = "DELETE FROM mobile WHERE id=1010";

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setLong(1, id);
            return ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error deleting mobile: " + e.getMessage());
            return 0;
        }
    }
    // Delete by ID


    @Override
    public Mobile readMobile(Long id) {

        String query =
                "SELECT id, brand, model, year_launched, price FROM mobile WHERE id=?";

        try (
                Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Mobile(
                        rs.getLong("id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year_launched"),
                        rs.getDouble("price")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error reading mobile: " + e.getMessage());
        }

        return null;
    }





}
