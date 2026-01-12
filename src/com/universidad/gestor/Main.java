package com.universidad.gestor;

import com.universidad.gestor.services.GestorTareas;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 6) {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese la descripcion de la nueva tarea: ");
                        String descripcion = scanner.nextLine();
                        gestor.agregarTarea(descripcion);
                        break;
                    case 2:
                        gestor.marcarTareaComoCompletada();
                        break;
                    case 3:
                        gestor.eliminarTareaPendiente();
                        break;
                    case 4:
                        gestor.verTareasPendientes();
                        break;
                    case 5:
                        gestor.verProximaTarea();
                        break;
                    case 6:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida. Por favor, intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero.");
            }
            System.out.println(); 
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("======================================");
        System.out.println("   Sistema de Gestion de Tareas");
        System.out.println("======================================");
        System.out.println("1. Agregar nueva tarea pendiente");
        System.out.println("2. Marcar proxima tarea como completada");
        System.out.println("3. Eliminar proxima tarea pendiente");
        System.out.println("4. Ver todas las tareas pendientes");
        System.out.println("5. Ver proxima tarea a realizar");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opcion: ");
    }
}