/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import util.DBConnection;

/**
 *
 * @author Nur Fadhilah
 */
public class UserDAO {
   // From Lab 12: authenticateUser
    public String authenticateUser(User userBean) {
        String email = userBean.getEmail();
        String password = userBean.getPassword();

        Connection con = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            con = DBConnection.createConnection();
            String query = "SELECT email, password, role, fullName, userId FROM Users WHERE email = ? AND password = ?";
            statement = con.prepareStatement(query);
            statement.setString(1, email);
            statement.setString(2, password);
            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                userBean.setUserId(resultSet.getString("userId"));
                userBean.setFullName(resultSet.getString("fullName"));
                userBean.setRole(resultSet.getString("role"));
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (resultSet != null) resultSet.close(); } catch (SQLException e) {}
            try { if (statement != null) statement.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
        return "Invalid user credentials";
    }

    // Check duplicate email before registering
    public boolean isEmailExists(String email) {
        Connection con = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            con = DBConnection.createConnection();
            String query = "SELECT email FROM Users WHERE email = ?";
            statement = con.prepareStatement(query);
            statement.setString(1, email);
            resultSet = statement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (resultSet != null) resultSet.close(); } catch (SQLException e) {}
            try { if (statement != null) statement.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
        return false;
    }

    // From Lab 13: registerUser
    public String registerUser(User userBean) {
        if (isEmailExists(userBean.getEmail())) {
            return "Email is already registered!";
        }

        Connection con = null;
        PreparedStatement preparedStatement = null;

        try {
            con = DBConnection.createConnection();
            String query = "INSERT INTO Users (fullName, email, password, role, matricStaffId, accountStatus) VALUES (?, ?, ?, ?, ?, 'Active')";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, userBean.getFullName());
            preparedStatement.setString(2, userBean.getEmail());
            preparedStatement.setString(3, userBean.getPassword());
            preparedStatement.setString(4, userBean.getRole());
            preparedStatement.setString(5, userBean.getMatricStaffId());

            int i = preparedStatement.executeUpdate();
            if (i != 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (preparedStatement != null) preparedStatement.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
        return "Oops.. Something went wrong there..!";
    }
}
