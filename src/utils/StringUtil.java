/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package utils;


public class StringUtil {
    public static String ucFirst(String str){
        
        if(str == null) return null;
        
        return str.charAt(0) + str.substring(1);
    }
    
    public static String ucAll (String str){
        
        if(str == null) return null;
        
        String[] words = str.split(" ");
        String[] newWords = new String[words.length];
        
        for (int i = 0; i < words.length; i++) {
            newWords[i] = ucFirst(words[i].trim());
        }
        
        return String.join(" ", newWords);
    }
}
