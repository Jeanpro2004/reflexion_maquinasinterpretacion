package com.example.shapes.domain;

public final class Circle extends AbstractShape {
    private double radius;
    public Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0) throw new IllegalArgumentException("Radio inválido");
        this.radius = radius;
    }
    public double getRadius() { return radius; }
    @Override public double area() { return Math.PI * radius * radius; }
    @Override public double perimetro() { return 2 * Math.PI * radius; }
}
