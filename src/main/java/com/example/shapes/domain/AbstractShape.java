package com.example.shapes.domain;

public abstract class AbstractShape implements Shape {
    private final String id;
    private String color;

    protected AbstractShape(String id, String color) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID no puede ser vacío");
        this.id = id;
        this.color = (color == null || color.isBlank()) ? "sin-color" : color;
    }
    public String getId() { return id; }
    public String getColor() { return color; }
    public void setColor(String color) {
        if (color == null || color.isBlank()) throw new IllegalArgumentException("Color inválido");
        this.color = color;
    }
    @Override public String nombre() { return getClass().getSimpleName(); }
    @Override public String toString() { return nombre() + "[id=" + id + ", color=" + color + "]"; }
}
