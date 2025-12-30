/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package main;

import models.User;
import exceptions.ModelCreationException;
import exceptions.NoConnectionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import managers.DatabaseManager;

public class Main {
    public static void main(String[] args){
        DatabaseManager.init();
        try {
            User test = User.create("Test", "TheTester", "testing3", "test","test3@gmail.com", null, null);
            System.out.println(test.toString() + "\t\t User From Creation");
            test.drop();
            System.out.println("User deleted");
            
            User fromFind = User.find(5);
            System.out.println(fromFind.toString() + "\t\t User From Find");
        } catch (ModelCreationException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        } catch (NoConnectionException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }  catch (Exception ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
    }
}
