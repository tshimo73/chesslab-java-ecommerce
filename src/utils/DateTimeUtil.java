/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


public class DateTimeUtil {
    public static LocalDateTime getDateTime(String str){
        String date, time;
        String[] datetime = str.split(" ");
        
        date = datetime[0];
        time = datetime[1];
        
        return LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(time));
    }
}
