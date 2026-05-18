/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package informeascii;

/**
 *
 * @author ASUS
 */
public class InformeASCII {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("INFORME ASCII");
        System.out.println("---------------------------");
        System.out.println("Caracter\tCodigo");

        for (int i = 32; i <= 126; i++) {
            System.out.println((char)i + "\t\t" + i);
        }
    }
    
}
