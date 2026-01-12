package com.universidad.gestor.services;

import com.universidad.gestor.models.Tarea;
import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Iterator;

public class GestorTareas {
    private Stack<Tarea> tareasPendientes;
    private Queue<Tarea> tareasCompletadas;

    public GestorTareas() {
        this.tareasPendientes = new Stack<>();
        this.tareasCompletadas = new LinkedList<>();
    }

    public void agregarTarea(String descripcion) {
        Tarea nuevaTarea = new Tarea(descripcion);
        tareasPendientes.push(nuevaTarea);
        System.out.println("Tarea agregada: \"" + descripcion + "\"");
    }

    public void marcarTareaComoCompletada() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes para marcar como completadas.");
        } else {
            Tarea tareaCompletada = tareasPendientes.pop();
            tareasCompletadas.add(tareaCompletada);
            System.out.println("Tarea completada: \"" + tareaCompletada.getDescripcion() + "\"");
        }
    }

    public void eliminarTareaPendiente() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes para eliminar.");
        } else {
            Tarea tareaEliminada = tareasPendientes.pop();
            System.out.println("Tarea eliminada: \"" + tareaEliminada.getDescripcion() + "\"");
        }
    }

    public void verTareasPendientes() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            System.out.println("\n--- Tareas Pendientes ---");
            Iterator<Tarea> iterador = tareasPendientes.iterator();
            while (iterador.hasNext()) {
                System.out.println("- " + iterador.next().getDescripcion());
            }
            System.out.println("-------------------------");
        }
    }

    public void verProximaTarea() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            Tarea proximaTarea = tareasPendientes.peek();
            System.out.println("Proxima tarea a realizar: \"" + proximaTarea.getDescripcion() + "\"");
        }
    }
}