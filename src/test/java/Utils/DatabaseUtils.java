package Utils;

import TestData.UserData;

import java.sql.*;

public class DatabaseUtils {

    private static final String TABLE = "FinalAssessmsntGift";

    private DatabaseUtils(){


    }

    public static boolean isEnabled(){

        return Boolean.parseBoolean(ConfigReader.getOptional("db.enabled", "false"));

    }

    private static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                ConfigReader.getRequired("db.dburl"),
                ConfigReader.getRequired("db.dbusername"),
                ConfigReader.getRequired("db.dbpassword"));

    }

    public static void insertUser(UserData user){

        if (!isEnabled()){
            return;
        }
        String sql = "INSERT INTO " + TABLE
                + " (email, password_hash, firstName, lastName) VALUES (?, ?, ?, ?)";

        try(Connection connection = getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, user.getEmail());
            statement.setString(2, user.getPassword());
            statement.setString(3, user.getFirstName());
            statement.setString(4, user.getLastName());
            statement.execute();

        } catch (SQLException e){
            throw  new IllegalStateException("Could not insert " + user.getEmail() + " into " + TABLE, e);

        }
    }

    public static UserData findLatestUser(){
        String sql = "SELECT email, password_hash FROM " + TABLE + " ORDER BY user_id DESC LIMIT 1";
        try(Connection connection = getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery()){
            if (rs.next()){
                return UserData.forLogin(rs.getString("email"), rs.getString("password_hash"));
            }
            throw new IllegalStateException("No saved user found in " + TABLE);

        } catch (SQLException e){
            throw new IllegalStateException("Could not read a user from " + TABLE, e);
        }
    }
}
