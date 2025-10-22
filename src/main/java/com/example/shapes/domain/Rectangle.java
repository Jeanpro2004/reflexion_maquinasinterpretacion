package com.example.shapes.domain;

public final class Rectangle extends AbstractShape {
    private double width;
    private double height;
    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Lados inválidos");
        this.width = width; this.height = height;
    }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    @Override public double area() { return width * height; }
    @Override public double perimetro() { return 2 * (width + height); }
}
