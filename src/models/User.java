/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import exceptions.ModelCreationException;
import exceptions.NoConnectionException;
import java.time.LocalDateTime;
import managers.DatabaseManager;
import algorithms.Hash;
import enums.UserRole;
import utils.StringUtil;
import utils.DateTimeUtil;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class User {

    /*
    id INT AUTO_INCREMENT PRIMARY KEY,
                                        username varchar(50) not null unique,
                                        password varchar(255) not null,
                                        email varchar(150) not null unique,
                                        first_name varchar(50) not null,
                                        last_name varchar(50) not null,
                                        role enum('buyer', 'seller', 'admin') default 'buyer',
                                        phone varchar(50),
                                        address text,
                                        created_at timestamp default current_timestamp
     */
    private int id;
    private String username, firstName, lastName, phone, address, email,
            password;
    private UserRole role;
    private LocalDateTime createdAt;

    public User(int id, String firstName, String lastName, String username,
            String email, UserRole role,
            String phone, String address, LocalDateTime createdAt) {

        if (!DatabaseManager.getIsInitialised()) {
            DatabaseManager.init();
        }

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
        this.phone = phone;
        this.address = address;
        this.username = username;
        this.createdAt = createdAt;
    }

    public User() {
        this.id = -1;
        this.firstName = "Guest";
        this.lastName = "";
        this.email = "guest@example.org";
        this.role = enums.UserRole.GUEST;
        this.phone = phone;
        this.address = address;
        this.username = username;
        this.createdAt = createdAt;
    }

    /**
     *
     * @param attrs (firstName, lastName, username, password, email, phone,
     * address)
     * @return User
     * @throws ModelCreationException
     */
    public static User create(String... attrs) throws ModelCreationException, NoConnectionException {

        if (attrs.length == 0 || attrs.length > 7) {
            throw new ModelCreationException("Invalid number of user attributes. Refer to javadoc.");
        }

        String url = DatabaseManager.getUrl();
        Connection conn = DatabaseManager.getConn();

        if (conn == null) {
            throw new NoConnectionException("Connection to database failed.");
        }

        PreparedStatement stmt;
        try {
            stmt = conn.prepareStatement("""
                                             insert into chesslab.users (first_name, last_name, username, password, email, phone, address)
                                             values (?, ?, ?, ?, ?, ?, ?)
                                             """, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, StringUtil.ucAll(attrs[0])); // firstName
            stmt.setString(2, StringUtil.ucAll(attrs[1])); // lastName
            stmt.setString(3, attrs[2].toLowerCase()); // username
            stmt.setString(4, Hash.generateHash(attrs[3])); // password
            stmt.setString(5, attrs[4]); // email
            stmt.setString(6, attrs[5]); // phone
            stmt.setString(7, StringUtil.ucAll(attrs[6])); // address

            int affected = stmt.executeUpdate();
            if (affected != 1) {
                throw new ModelCreationException("User insert failed");
            }

            System.out.println("User Created.");

            ResultSet keys = stmt.getGeneratedKeys();
            if (!keys.next()) {
                throw new ModelCreationException("Failed to retrieve generated user ID");
            }

            int userId = keys.getInt(1);

            stmt.close();

            PreparedStatement stmt2 = conn.prepareStatement("select id, first_name, last_name, email, username, role, phone, address, created_at from users where id = ?");
            stmt2.setInt(1, userId);

            ResultSet res = stmt2.executeQuery();

            if (!res.next()) {
                throw new ModelCreationException("User was created but could not be retrieved");
            }

            return new User(
                    res.getInt("id"),
                    res.getString("first_name"),
                    res.getString("last_name"),
                    res.getString("username"),
                    res.getString("email"),
                    UserRole.fromValue(res.getString("role")),
                    res.getString("phone"),
                    res.getString("address"),
                    DateTimeUtil.getDateTime(res.getString("created_at"))
            );

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static User find(long id) throws NoConnectionException, Exception {
        Connection conn = DatabaseManager.getConn();

        if (conn == null) {
            throw new NoConnectionException("Connection to database failed.");
        }

        try {

            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM USERS WHERE id = ?");
            stmt.setLong(1, id);

            ResultSet res = stmt.executeQuery();
            
            if (!res.next()) {
                throw new Exception("User not found.");
            }
            
            return new User(
                    res.getInt("id"),
                    res.getString("first_name"),
                    res.getString("last_name"),
                    res.getString("username"),
                    res.getString("email"),
                    UserRole.fromValue(res.getString("role")),
                    res.getString("phone"),
                    res.getString("address"),
                    DateTimeUtil.getDateTime(res.getString("created_at"))
            );

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void drop() throws NoConnectionException {

        try {
            Connection conn = DatabaseManager.getConn();

            if (conn == null) {
                throw new NoConnectionException("No Connection");
            }

            PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE id = ?");
            stmt.setInt(1, getId());
            stmt.execute();

            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(User.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public String toString() {

        return "[" + this.firstName + ", " + this.lastName + ", " + this.email
                + ", " + this.username + "]";
    }

}
