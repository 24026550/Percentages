/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package percentage.percentages.java;

/**
 *
 * @author 24026550
 */

public class Percentages.java {

    public static void main(String[] args) {

        double number1 = 2.0;
        double number2 = 5.0;

        computePercent(number1, number2);
        computePercent(number2, number1);
    }

    public static void computePercent(double first, double second) {

        double percent = (first / second) * 100;

        System.out.println(first + " is " + percent + " percent of " + second + ".");
    }
}    
  
