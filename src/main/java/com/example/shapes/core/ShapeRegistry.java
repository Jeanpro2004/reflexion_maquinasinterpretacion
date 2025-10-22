package com.example.shapes.core;

import com.example.shapes.domain.Shape;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ShapeRegistry {
    private final Map<String, Shape> store = new ConcurrentHashMap<>();
    public void put(String id, Shape s) { store.put(id, s); }
    public Shape get(String id) { return store.get(id); }
    public Map<String, Shape> all() { return store; }
}
