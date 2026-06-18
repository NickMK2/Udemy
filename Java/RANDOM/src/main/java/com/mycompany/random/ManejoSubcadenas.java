/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.random;

/**
 *
 * @author nicol
 */
public class ManejoSubcadenas {

    public static void main(String[] args) {
        var cadena1 = "Hola Mundo Mundo";
        System.out.println("cadena1 = " + cadena1);

        var subCadena1 = cadena1.substring(0, 4);
        System.out.println("subcadena1 = " + subCadena1);
        var subCadena2 = cadena1.substring(5);
        System.out.println("subcadena2 = " + subCadena2);

        var indice1 = cadena1.indexOf("Hola");
        System.out.println("indice1 = " + indice1);
        var indice2 = cadena1.lastIndexOf("Mundo");
        System.out.println("indice2 = " + indice2);
        var indice3 = cadena1.lastIndexOf("Hola");
        System.out.println("indice3 = " + indice3);
        var indiceNull = cadena1.indexOf("java");
        System.out.println("indiceNull = " + indiceNull);

        //Reemplazar subcadenas
        var cadena = "Hola Mundo";
        System.out.println("cadena = " + cadena);
        var nuevaCadena = cadena1.replace("Mundo", "A Todos");
        System.out.println("nuevaCadena = " + nuevaCadena);
        var nuevaCadenaAdios = cadena1.replace("Hola", "Adios");
        System.out.println("nuevaCadenaAdios = " + nuevaCadenaAdios);
        
        System.out.println(cadena1.replace("Mundo", "Gente"));
        var nuevaCadena2 = cadena1.replace("Mundo", "Papito");
        System.out.println("nuevaCadena2 = " + nuevaCadena2);
    }
}
