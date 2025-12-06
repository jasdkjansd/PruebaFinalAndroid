package com.benjamin.crudproducto;

public class Producto {
    // En Firestore el ID es un String
    private String id;
    private String nombre;
    private String descripcion;

    // Constructor vacío OBLIGATORIO para Firebase
    public Producto() {
    }

    public Producto(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}