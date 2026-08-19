/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package percentage.percentages2;

/**
 *
 * @author 24026550
 */
import java.util.Scanner;

public class Percentages2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = input.nextDouble();

        computePercent(number1, number2);
        computePercent(number2, number1);

        input.close();
    }

    public static void computePercent(double first, double second) {

        double percent = (first / second) * 100;

        System.out.println(first + " is " + percent + " percent of " + second + ".");
    }
}