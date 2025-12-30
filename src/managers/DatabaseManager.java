/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseManager {

    //Private cars
    private static boolean isInitialised = false;
    private static String url = (isInitialised) ? "jdbc:mysql://localhost:3306/" : "jdbc:mysql://localhost:3306/chesslab",
            user = "laraveluser",
            pass = "l@r@v3luser";
    private static Connection conn;

    /**
     * Initializes the database with its relevant tables
     *
     */
    public static void init() {

        if (!isInitialised) {
            try {
                conn = DriverManager.getConnection(url, user, pass);
                Statement stmt = conn.createStatement();
                

                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS chesslab");

                stmt.executeUpdate("""
                                    CREATE TABLE IF NOT EXISTS chesslab.users(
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
                                   )
                                   """);
                stmt.executeUpdate("""
                                   CREATE TABLE IF NOT EXISTS chesslab.products (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       name VARCHAR(100) NOT NULL,
                                       description TEXT,
                                       price DECIMAL(10,2) NOT NULL,
                                       stock INT NOT NULL,
                                       image_url VARCHAR(255), 
                                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                                   )
                                   """);

                stmt.executeUpdate("""
                                      CREATE TABLE IF NOT EXISTS chesslab.orders (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           user_id INT NOT NULL,
                                           product_id INT NOT NULL,
                                           amount DECIMAL(10,2) NOT NULL,
                                           status ENUM('pending', 'paid', 'shipped', 'delivered', 'cancelled') DEFAULT 'pending',
                                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                           FOREIGN KEY(user_id) REFERENCES chesslab.users(id),
                                           FOREIGN KEY(product_id) REFERENCES chesslab.products(id)
                                   )
                                   """);

                stmt.executeUpdate("""
                                   CREATE TABLE IF NOT EXISTS chesslab.payments (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       order_id INT NOT NULL,
                                       amount DECIMAL(10,2) NOT NULL,
                                       method ENUM('card', 'paypal', 'eft') NOT NULL,
                                       status ENUM('pending', 'completed', 'failed') DEFAULT 'pending',
                                       paid_at TIMESTAMP,
                                       FOREIGN KEY(order_id) REFERENCES orders(id)
                                   )
                                   """);

                isInitialised = true;
                System.out.println("Database initialised.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Database already initialised.");
        }
    }
    
    /**
     * Has the database initialised
     * 
     * @return a boolean value
     */
    public static boolean getIsInitialised(){
        return isInitialised;
    }
    
    /**
     * Gets the database url
     * 
     * @return the database url
     */
    public static String getUrl(){
        return url;
    }
    
    /**
     * Returns the database connection
     * @return 
     */
    public static Connection getConn(){
        try {
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException ex) {
            Logger.getLogger(DatabaseManager.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
}
