package com.example.shapes.api;

public class ShapeResponse {
    public String id;
    public String tipo;
    public String color;
    public double area;
    public double perimetro;
    public ShapeResponse(String id, String tipo, String color, double area, double perimetro) {
        this.id = id; this.tipo = tipo; this.color = color; this.area = area; this.perimetro = perimetro;
    }
}
