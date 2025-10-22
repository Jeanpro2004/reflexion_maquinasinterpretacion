package com.example.shapes.core;

import com.example.shapes.domain.Shape;
import groovy.lang.GroovyClassLoader;
import org.springframework.stereotype.Service;

@Service
public class GroovyLoaderService {
    private final GroovyClassLoader loader = new GroovyClassLoader(this.getClass().getClassLoader());
    public Class<? extends Shape> loadShapeClass(String source) throws Exception {
        Class<?> c = loader.parseClass(source);
        if (!Shape.class.isAssignableFrom(c)) {
            throw new IllegalArgumentException("La clase cargada no implementa Shape");
        }
        @SuppressWarnings("unchecked")
        Class<? extends Shape> cast = (Class<? extends Shape>) c;
        return cast;
    }
}
