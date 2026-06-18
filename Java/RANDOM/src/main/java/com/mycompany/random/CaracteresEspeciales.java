/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.random;

/**
 *
 * @author admin
 */
public class CaracteresEspeciales {

    public static void main(String[] args) {
        //Caracteres especiales
        var cadena1 = """
                      Hola
                      Mundo
                      """;

        System.out.println("cadena1 = " + cadena1);

        //Imprimir salto de linea con \n
        var cadena2 = "Hola\n Mundo";

        System.out.println("cadena2 = " + cadena2);

        // '\t' - tabulador
        var cadena3 = "\tHola \tMundo";
        System.out.println("cadena3 = " + cadena3);

        //Comilla simple \'
        var cadena4 = "Hola \'Mundo\'";
        System.out.println("cadena4 = " + cadena4);

        //Comilla doble \"
        cadena4 = "Hola \"Mundo\"";
        System.out.println("cadena4 = " + cadena4);

        // caracter de diagonal inversa \\
        var cadena5 = "Hola \\\\ Mundo";
        System.out.println("cadena5 = " + cadena5);
        cadena5 = "\\\\ (-*-) //";
        System.out.println("cadena5 = " + cadena5);
    }
}
