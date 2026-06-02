package com.ejercicio;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado= new Scanner (System.in);

        String respuesta = "s";
        while (respuesta.equalsIgnoreCase("s")){

            System.out.println("ingresa tu nombre: ");
            String Nombre = teclado.nextLine();

            System.out.println("ingresa email: ");
            String Imail = teclado.nextLine();

            System.out.println("ingresa tu contraseña: ");
            String Pswr = teclado.nextLine();

            System.out.println("ingresa tu edad: ");
            int Edad = teclado.nextInt();

            System.out.println("ingresa  tu numero de cedula: ");
            int cedula = teclado.nextInt();

            teclado.nextLine();


        }

    }
}