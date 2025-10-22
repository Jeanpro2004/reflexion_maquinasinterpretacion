package com.example.shapes.domain;

public final class Triangle extends AbstractShape {
    private double a, b, c;
    public Triangle(String id, String color, double a, double b, double c) {
        super(id, color);
        if (!valida(a,b,c)) throw new IllegalArgumentException("Triángulo inválido");
        this.a=a; this.b=b; this.c=c;
    }
    private static boolean valida(double a, double b, double c) {
        return a>0 && b>0 && c>0 && a+b>c && a+c>b && b+c>a;
    }
    @Override public double perimetro() { return a+b+c; }
    @Override public double area() {
        double s = perimetro()/2.0;
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }
}
