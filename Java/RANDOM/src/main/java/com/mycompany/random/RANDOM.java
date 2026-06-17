/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.random;

/**
 *
 * @author nicol
 */
public class RANDOM {

    public static void main(String[] args) {
        var cadena1 = "Java";
        var cadena2 = "Java";
        var cadena3 = new String("Java");
        var cadena4 = "JAVA";
        var cadena5 = "JAVA";

        System.out.println("cadena3 = " + cadena3);
        System.out.println(cadena1 == cadena2);
        System.out.println(cadena1 == cadena3);
        System.out.println(cadena1.equals(cadena3));

        System.out.println(cadena1 == cadena4);
        System.out.println(cadena2 == cadena4);
        System.out.println(cadena4 == cadena5);

    }
}
