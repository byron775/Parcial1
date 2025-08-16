/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg10notas;

import java.util.Scanner;

/**
 *
 * @author mayqm
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        double suma = 0;
        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese la notaa " + i + ": ");
            double nota = sc.nextDouble();
            suma += nota;
        }
        
        double promedio = suma / 10;
        System.out.println("Promedio: " + promedio);
        
        if (promedio > 7) {
            System.out.println("PROMOCIONADO :)");
        } else if (promedio >= 4 && promedio <= 7) {
            
            System.out.println("REGULAR :l");
        } else {
            System.out.println("REPROBADO :(");
        }
    }
}
    
    

