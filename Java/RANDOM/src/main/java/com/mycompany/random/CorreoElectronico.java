package com.mycompany.random;

public class CorreoElectronico {

    public static void main(String[] args) {

        System.out.println("*** Generador de Email ***");

        // Nombre usuario
        var nombreUsuario = "    Nicolas Segura Herrera  ";
        System.out.println("Nombre Usuario: " + nombreUsuario.trim());

        var nombreUsuarioNormalizado = nombreUsuario
                .strip()
                .toLowerCase()
                .replace(" ", ".");

        System.out.println("Nombre usuario normalizado: " + nombreUsuarioNormalizado);
        System.out.println();

        // Nombre empresa
        var nombreEmpresa = "Global Mentoring";
        System.out.println("Nombre de la empresa: " + nombreEmpresa);

        var extensionDominio = ".com.mx";
        System.out.println("Extension del dominio: " + extensionDominio);

        var dominioEmailNormalizado = "@" + nombreEmpresa
                .strip()
                .toLowerCase()
                .replace(" ", "") + extensionDominio;

        System.out.println("Dominio de email normalizado: " + dominioEmailNormalizado);
        System.out.println("");

        // Email completo
        var email = nombreUsuarioNormalizado + dominioEmailNormalizado;

        System.out.println("Email final generado: " + email);
    }
}
