package com.ejercicio;

import java.util.ArrayList;
import java.util.Scanner;

public class Java_arraydata {

    public static void mainMenu(){
        System.out.println("::: MENÚ PRINCIPAL :::\n"
                + "[1]. Crear/registrar usuario \n"
                + "[2]. Listar usuarios \n"
                + "[3]. Buscar usuario \n"
                + "[4]. Actualizar usuario \n"
                + "[5]. Eliminar usuario \n"
                + "[6]. Salir \n"
                + ".::: Presione una opción: ");
    }

    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);

        ArrayList<String> identNumbers = new ArrayList<>();
        ArrayList<String> firstNames = new ArrayList<>();
        ArrayList<String> lastNames = new ArrayList<>();
        ArrayList<String> emails = new ArrayList<>();
        ArrayList<Integer> ages = new ArrayList<>();

        String firstname, lastname, email, key, ident_number;
        int age, opt;
        boolean menu_status = true;

        while(menu_status){
            mainMenu();
            opt = data.nextInt();
            data.nextLine();

            switch (opt) {
                case 1:
                    System.out.println("::: REGISTER NEW USER :::");

                    System.out.println("\nUser Nro.: " + (firstNames.size()+1));
                    System.out.println("Identification number: ");
                    ident_number=data.nextLine();
                    System.out.println("First name: ");
                    firstname=data.nextLine();
                    System.out.println("Last name: ");
                    lastname=data.nextLine();
                    System.out.println("Email: ");
                    email=data.nextLine();
                    System.out.println("Age: ");
                    age=data.nextInt();
                    data.nextLine();
                    identNumbers.add(ident_number);
                    firstNames.add(firstname);
                    lastNames.add(lastname);
                    emails.add(email);
                    ages.add(age);
                    System.out.println("\nUser has been registered successfully !!!");
                    System.out.println("\nPress any key to back to main menu.");
                    key=data.nextLine();

                    break;

                case 2:
                    System.out.println("Total de usuarios: " + firstNames.size());
                    if (firstNames.size() == 0) {
                        System.out.println("¡¡¡ No hay usuarios registrados !!!");
                    } else {
                        for (int j = 0; j < firstNames.size(); j += 1) {
                            System.out.println("Usuario " + (j + 1) + ": "
                                    + identNumbers.get(j) + " | "
                                    + firstNames.get(j) + " | "
                                    + lastNames.get(j) + " | "
                                    + emails.get(j) + " | "
                                    + ages.get(j));
                        }
                    }
                    System.out.println("\nPresione cualquier tecla para regresar al menú principal.");
                    key = data.nextLine();
                    break;

                case 3:
                    System.out.println(" Buscar Usuario");
                    System.out.println("Ingrese el número de identificación a buscar: ");
                    String buscarIdent = data.nextLine();

                    int posicionBusqueda = identNumbers.indexOf(buscarIdent);

                    if (posicionBusqueda == -1) {
                        System.out.println("\n El usuario con esa identificación no existe.");
                    } else {
                        System.out.println("\n USUARIO ENCONTRADO ");
                        System.out.println("Identificación : " + identNumbers.get(posicionBusqueda));
                        System.out.println("Nombre         : " + firstNames.get(posicionBusqueda));
                        System.out.println("Apellido       : " + lastNames.get(posicionBusqueda));
                        System.out.println("Correo         : " + emails.get(posicionBusqueda));
                        System.out.println("Edad           : " + ages.get(posicionBusqueda));
                    }

                    System.out.println("\nPresione cualquier tecla para regresar al menú principal.");
                    key = data.nextLine();
                    break;

                case 4:
                    System.out.println(" Actualiza usuario  ");
                    System.out.println("Ingrese el número de identificación del usuario a modificar: ");
                    String actualizarIdent = data.nextLine();

                    int posicionActualizar = identNumbers.indexOf(actualizarIdent);

                    if (posicionActualizar == -1) {
                        System.out.println("\n[ERROR] El usuario con esa identificación no existe.");
                    } else {
                        System.out.println("\n::: Usuario encontrado. Ingrese los nuevos datos :::");

                        System.out.println("Nuevo primer nombre: ");
                        String nuevoNombre = data.nextLine();
                        System.out.println("Nuevo apellido: ");
                        String nuevoApellido = data.nextLine();
                        System.out.println("Nuevo correo electrónico: ");
                        String nuevoEmail = data.nextLine();
                        System.out.println("Nueva edad: ");
                        int nuevaEdad = data.nextInt();
                        data.nextLine();

                        firstNames.set(posicionActualizar, nuevoNombre);
                        lastNames.set(posicionActualizar, nuevoApellido);
                        emails.set(posicionActualizar, nuevoEmail);
                        ages.set(posicionActualizar, nuevaEdad);

                        System.out.println("\n El usuario ha sido actualizado con éxito ");
                    }

                    System.out.println("\nPresione cualquier tecla para regresar al menú principal.");
                    key = data.nextLine();
                    break;

                case 5:
                    System.out.println(" eliminar usuario ");
                    System.out.println("Ingrese el número de identificación del usuario a eliminar: ");
                    String eliminarIdent = data.nextLine();

                    int posicionEliminar = identNumbers.indexOf(eliminarIdent);

                    if (posicionEliminar == -1) {
                        System.out.println("\n[ERROR] El usuario con esa identificación no existe.");
                    } else {
                        identNumbers.remove(posicionEliminar);
                        firstNames.remove(posicionEliminar);
                        lastNames.remove(posicionEliminar);
                        emails.remove(posicionEliminar);
                        ages.remove(posicionEliminar);

                        System.out.println("\n El usuario ha sido eliminado correctamente");
                    }

                    System.out.println("\nPresione cualquier tecla para regresar al menú principal.");
                    key = data.nextLine();
                    break;

                case 6:
                    System.out.println("Adiós, adiós");
                    menu_status = false;
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    break;
            }
        }
    }
}