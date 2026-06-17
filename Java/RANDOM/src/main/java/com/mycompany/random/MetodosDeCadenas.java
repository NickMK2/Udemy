/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.random;

/**
 *
 * @author nicol
 */
public class MetodosDeCadenas {

    public static void main(String[] args) {
        var cadena1 = "Hola Mundo";
        var longitudCadena = cadena1.length();
        System.out.println("longitudCadena = " + longitudCadena);
        var nuevaCadena = cadena1.replace('o', 'a');
        System.out.println("nuevaCadena = " + nuevaCadena);

        var mayusculas = cadena1.toUpperCase();
        System.out.println("mayusculas = " + mayusculas);

        var minusculas = cadena1.toLowerCase();
        System.out.println("minusculas = " + minusculas);
        
        var cadena2 = "   Leo Reyes     ";
        System.out.println("cadena2 = " + cadena2);
        System.out.println("cadena2 = " + cadena2.trim());
    }
}
