/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasrian;

/**
 *
 * @author nfali
 */
public class KonversiSuhu {
    public static void main(String[] args) {
        double C = 10, F = 15, R = 5;

        // a. Celcius ↔ Fahrenheit
        double CtoF = (C * 9/5) + 32;
        double FtoC = (F - 32) * 5/9;

        // b. Celcius ↔ Reamur
        double CtoR = C * 4/5;
        double RtoC = R * 5/4;

        // c. Fahrenheit ↔ Reamur
        double FtoR = (F - 32) * 4/9;
        double RtoF = (R * 9/4) + 32;

        System.out.println("Celcius ke Fahrenheit = " + CtoF);
        System.out.println("Fahrenheit ke Celcius = " + FtoC);
        System.out.println("Celcius ke Reamur = " + CtoR);
        System.out.println("Reamur ke Celcius = " + RtoC);
        System.out.println("Fahrenheit ke Reamur = " + FtoR);
        System.out.println("Reamur ke Fahrenheit = " + RtoF);
    }
}