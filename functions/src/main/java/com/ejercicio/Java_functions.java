package com.ejercicio;

public class Java_functions {

    public static void hello() {
        System.out.println(" Hola a todos. Bienvenidos");
    }

    public static String hello2(String msg){
        return msg;
    }

    public static void add1(){
        int num1, num2;
        num1 = 10;
        num2 = 20;
        System.out.println("La suma con F1 es: " + (num1 +  num2));
    }

    public static void add2(int p, int q){
        System.out.println("La suma con F2 es: " + (p +  q));
    }

    public static int add3(int z, int w){
        int t;
        t = z + w;
        return t;
    }

    public static int add4(int z, int w){
        return z + w;
    }

    public static void loop1(){
        for(int i=1; i<=10; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        int n1, n2, mi_variable;
        String message = "¡¡¡ Hola Santiago !!!";

        n1 = 50;
        n2 = 20;

        int number1 = 1;
        int number2 = 2;

        hello();
        add1();
        add2(n1, n2);

        mi_variable = add3(number1, number2);
        System.out.println("La suma con F3 con variable es: " + mi_variable);

        System.out.println("La suma con F3 sin variable es: " + add3(number1, number2));
        System.out.println(hello2(message));

        loop1();
    }
}
