/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.random;

/**
 *
 * @author admin
 */
import java.util.Scanner;

public class LeerTiposDatos {

    public static void main(String[] args) {
        var consola = new Scanner(System.in);

        System.out.println("Ingrese su nombre: ");
        var nombre = consola.nextLine();
        System.out.println("Nombre: " + nombre);
        System.out.println("Ingrese su edad: ");
        var edad = consola.nextInt();
        System.out.println("Edad: " + edad);
        System.out.println("Ingrese su altura: ");
        var altura = consola.nextDouble();
        System.out.println("Altura: " + altura);
        System.out.println("Ingrese sus apellidos: ");
        consola.nextLine();
        var apellidos = consola.nextLine();
        System.out.println("Apellidos: " + apellidos);

        //Otra forma de leer los datos sin saltarse es utilizando nextLine() y luego convertir a dato numerico
        System.out.println("++++++++++++++++++++++++++++");
        System.out.println("Ingrese su nombreCast: ");
        var nombreCast = consola.nextLine();
        System.out.println("Nombre Cast: " + nombreCast);
        System.out.println("Ingrese su edad: ");
        var edadCast = Integer.parseInt(consola.nextLine());
        System.out.println("Edad Cast: " + edadCast);

    }
}
