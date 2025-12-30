/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package enums;


public enum UserRole {
    BUYER("buyer"),
    SELLER("seller"),
    ADMIN("admin"),
    GUEST("guest");
    
    private final String value;
    
    UserRole(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    public static UserRole fromValue(String val) throws IllegalArgumentException{
        for(UserRole role : values()){
            if(role.value.equalsIgnoreCase(val)){
                return role;
            }
        }
        
        throw new IllegalArgumentException("Unknown user role: " + val);
    }
}