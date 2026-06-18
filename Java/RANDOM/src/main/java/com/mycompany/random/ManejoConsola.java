/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.random;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class ManejoConsola {

    public static void main(String[] args) {
        //Introducir valores por consola
        var consola = new Scanner(System.in); //in - input - entrada de datos
        System.out.print("Escribe tu nombre: ");
        var nombre = consola.nextLine();
        System.out.println("nombre = " + nombre);
    }
}
