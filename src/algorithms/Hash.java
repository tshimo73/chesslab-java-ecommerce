/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package algorithms;



public class Hash {
    public static String generateHash(String password){
        int hash = 0;
        
        for(char c : password.toCharArray()){
            hash += (int) c;
        }
        
        return Math.abs(hash % 10000) + "";
    }
    
    public static boolean check(String password, String hashedPassword){
        return generateHash(password).equals(hashedPassword);
    }
}
