/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TallerProgramacion;

import java.util.Scanner;

public class TallerProgramacion {

    public static void main(String[] args) {

        try (var sc = new Scanner(System.in)) {
            int contador = 0;
            int acumulador = 0;
            int numero;
            
            char respuesta;
            
            do {
                
                System.out.print("Ingrese un número: ");
                numero = sc.nextInt();
                
                acumulador = acumulador + numero;
                
                contador++;
                
                System.out.print("¿Desea ingresar otro número? (s/n): ");
                respuesta = sc.next().charAt(0);
                
            } while (respuesta == 's' || respuesta == 'S');
            
            System.out.println("\nRESULTADOS");
            System.out.println("Cantidad de números ingresados: " + contador);
            System.out.println("Suma total: " + acumulador);
        }
    }
}
