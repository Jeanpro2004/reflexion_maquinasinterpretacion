package com.example.shapes.core;

import com.example.shapes.domain.Shape;

import java.lang.reflect.Constructor;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public class ShapeFactory {

    private static final String BUILTIN_PKG = "com.example.shapes.domain.";

    public static class Built {
        public final String id;
        public final Shape shape;
        public Built(String id, Shape shape) { this.id = id; this.shape = shape; }
    }

    public static Built create(String tipo, String id, String color, Map<String,Object> params) {
        try {
            String resolved = resolveClassName(tipo);
            Class<?> clazz = Class.forName(resolved);
            if (!Shape.class.isAssignableFrom(clazz)) {
                throw new IllegalArgumentException("La clase no implementa Shape: " + resolved);
            }
            String finalId = ("auto".equalsIgnoreCase(id) || id == null || id.isBlank())
                    ? UUID.randomUUID().toString() : id;

            String simple = clazz.getSimpleName().toLowerCase(Locale.ROOT);
            Constructor<?> ctor;
            Object instance;
            switch (simple) {
                case "circle" -> {
                    double radius = toDouble(params.getOrDefault("radius", params.get("radio")));
                    ctor = clazz.getConstructor(String.class, String.class, double.class);
                    instance = ctor.newInstance(finalId, color, radius);
                }
                case "rectangle" -> {
                    double width = toDouble(params.getOrDefault("width", params.get("ancho")));
                    double height = toDouble(params.getOrDefault("height", params.get("alto")));
                    ctor = clazz.getConstructor(String.class, String.class, double.class, double.class);
                    instance = ctor.newInstance(finalId, color, width, height);
                }
                case "triangle" -> {
                    double a = toDouble(params.get("a"));
                    double b = toDouble(params.get("b"));
                    double c = toDouble(params.get("c"));
                    ctor = clazz.getConstructor(String.class, String.class, double.class, double.class, double.class);
                    instance = ctor.newInstance(finalId, color, a, b, c);
                }
                default -> {
                    for (Constructor<?> c : clazz.getConstructors()) {
                        Class<?>[] types = c.getParameterTypes();
                        if (types.length >= 2 && types[0]==String.class && types[1]==String.class) {
                            Object[] args = new Object[types.length];
                            args[0] = finalId; args[1] = color;
                            for (int i=2;i<types.length;i++) {
                                if (types[i]==double.class || types[i]==Double.class) args[i] = 0.0d;
                                else args[i] = null;
                            }
                            instance = c.newInstance(args);
                            return new Built(finalId, (Shape) instance);
                        }
                    }
                    throw new IllegalArgumentException("No se encontró constructor compatible para " + resolved);
                }
            }
            return new Built(finalId, (Shape) instance);
        } catch (RuntimeException re) {
            throw re;
        } catch (Exception e) {
            throw new IllegalArgumentException("Error creando figura: " + e.getMessage(), e);
        }
    }

    private static double toDouble(Object o) {
        if (o == null) throw new IllegalArgumentException("Parámetro requerido faltante");
        if (o instanceof Number n) return n.doubleValue();
        return Double.parseDouble(o.toString());
    }

    private static String resolveClassName(String tipo) {
        if (tipo == null) throw new IllegalArgumentException("tipo requerido");
        String t = tipo.trim();
        if (t.contains(".")) return t;
        switch (t.toLowerCase(Locale.ROOT)) {
            case "circulo", "círculo" -> { return BUILTIN_PKG + "Circle"; }
            case "rectangulo", "rectángulo" -> { return BUILTIN_PKG + "Rectangle"; }
            case "triangulo", "triángulo" -> { return BUILTIN_PKG + "Triangle"; }
            default -> { return BUILTIN_PKG + Character.toUpperCase(t.charAt(0)) + t.substring(1); }
        }
    }
}
