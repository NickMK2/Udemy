/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.random;

/**
 *
 * @author nicol
 */
public class MasConcatenacionCadenas {

    public static void main(String[] args) {
        var cadena1 = "Hola";
        var cadena2 = "Mundo";
        var cadena3 = cadena1 + " " + cadena2;
        System.out.println("cadena3 = " + cadena3);

        //Metodo concat
        cadena3 = cadena1.concat("👽👌").concat(cadena2);
        System.out.println("cadena3 = " + cadena3);

        //Metodo StringBuilder
        var constructorCadenas = new StringBuilder();
        constructorCadenas.append(cadena1);
        constructorCadenas.append("😂");
        constructorCadenas.append(cadena2);
        System.out.println("constructorCadenas = " + constructorCadenas);
        var resultado = constructorCadenas.toString();
        System.out.println("resultado = " + resultado);
    }

}
