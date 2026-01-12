package com.universidad.gestor.models;

public class Tarea {
    private String descripcion;
    private int id;
    private static int contador = 0;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.id = ++contador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "ID: " + id + " - Descripcion: " + descripcion;
    }
}