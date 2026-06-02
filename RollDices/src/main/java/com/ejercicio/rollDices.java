package com.ejercicio;
import java.util.Random;
import java.util.Scanner;

public class rollDices {
    public static void main(String[] args) {
        Random aleatorio = new Random();

        int vidas = 5;
        int nroLanzamiento = 0;
        int rachasIguales = 0;
        int totalPares = 0;
        int totalImpares = 0;
        int totalDadosIguales = 0;

        System.out.println("   BIENVENIDO AL SISTEMA ");

        System.out.println("Jugador registrado con " + vidas + " vidas iniciales.\n");

        while (vidas > 0 && rachasIguales < 3) {

            nroLanzamiento++;
            System.out.print("L" + nroLanzamiento );

            int[] resultadoDados = lanzarDados(aleatorio);

            int Dice1 = resultadoDados[0];
            int Dice2 = resultadoDados[1];

            int suma = Dice1 + Dice2;
            System.out.print("Dados: [" + Dice1 + ", " + Dice2 + "] | Suma: " + suma);

            if (Dice1 == Dice2) {
                rachasIguales++;
                totalDadosIguales++;
            } else {
                rachasIguales = 0;
            }

            if (Dice1 == 6 && Dice2 == 6) {
                vidas++;
                System.out.print("Par de 6  Ganas +1 vida ");
            }

            if (suma % 2 != 0) {

                vidas--;
                totalImpares++;
                System.out.print("Suma IMPAR (-1 Vida). Vidas restantes: " + vidas);
            } else {

                totalPares++;
                System.out.print("Suma PAR (El juego continúa normalmente)");
            }

            System.out.println();
        }

        if (rachasIguales == 3) {
            System.out.println("Conseguiste dados iguales en 3 lanzamientos consecutivos.");
        } else if (vidas <= 0) {
            System.out.println("Te has quedado sin vidas. El juego ha terminado. ");
        }
        System.out.println("-------------------------------------------------------------");


        System.out.println("INFORME FINAL DEL JUEGO  ");
        System.out.println("o Número total de lanzamientos: " + nroLanzamiento);
        System.out.println("o Total de tiros con suma par generados: " + totalPares);
        System.out.println("o Total de tiros con suma impar generados: " + totalImpares);
        System.out.println("o Total de tiros con dados iguales generados: " + totalDadosIguales);

    }

    public static int[] lanzarDados(Random aleatorio) {
        int[] dados = new int[2];

        dados[0] = aleatorio.nextInt(6) + 1;
        dados[1] = aleatorio.nextInt(6) + 1;

        return dados;
    }
}
