package com.example.shapes.api;

import com.example.shapes.core.GroovyLoaderService;
import com.example.shapes.core.ShapeFactory;
import com.example.shapes.core.ShapeRegistry;
import com.example.shapes.domain.Shape;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ShapeController {

    private final ShapeRegistry registry;
    private final GroovyLoaderService groovy;

    public ShapeController(ShapeRegistry registry, GroovyLoaderService groovy) {
        this.registry = registry;
        this.groovy = groovy;
    }

    @PostMapping("/shapes")
    public ResponseEntity<?> createShape(@RequestBody CreateShapeRequest req) {
        ShapeFactory.Built built = ShapeFactory.create(req.tipo, req.id, req.color, req.params);
        registry.put(built.id, built.shape);
        Shape s = built.shape;
        String color = (s instanceof com.example.shapes.domain.AbstractShape ashp)? ((com.example.shapes.domain.AbstractShape) s).getColor() : "n/a";
        return ResponseEntity.ok(new ShapeResponse(built.id, s.nombre(), color, s.area(), s.perimetro()));
    }

    @GetMapping("/shapes/{id}")
    public ResponseEntity<?> getShape(@PathVariable String id) {
        Shape s = registry.get(id);
        if (s == null) return ResponseEntity.notFound().build();
        String color = (s instanceof com.example.shapes.domain.AbstractShape ashp)? ((com.example.shapes.domain.AbstractShape) s).getColor() : "n/a";
        return ResponseEntity.ok(new ShapeResponse(id, s.nombre(), color, s.area(), s.perimetro()));
    }

    @PostMapping("/plugins/groovy")
    public ResponseEntity<?> loadGroovy(@RequestBody GroovySourceRequest req) throws Exception {
        Class<? extends Shape> clazz = groovy.loadShapeClass(req.source);
        return ResponseEntity.ok(Map.of("loaded", clazz.getName()));
    }

    @PostMapping("/plugins/groovy/url")
    public ResponseEntity<?> loadGroovyFromUrl(@RequestBody LoadFromUrlRequest req) throws Exception {
        RestTemplate rt = new RestTemplate();
        String source = rt.getForObject(req.url, String.class);
        Class<? extends Shape> clazz = groovy.loadShapeClass(source);
        return ResponseEntity.ok(Map.of("loaded", clazz.getName(), "fromUrl", req.url));
    }
}
