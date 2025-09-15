package com.example.touristguideapi.controller;

import com.example.touristguideapi.model.TouristAttraction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.touristguideapi.service.TouristService;

import java.util.List;

@RestController
@RequestMapping("/attractions")
public class TouristController {
    private final TouristService service;
    public TouristController(TouristService service) {this.service= service;}

    @GetMapping
    public ResponseEntity<List<TouristAttraction>> list(){
        return ResponseEntity.ok(service.all());
    }

    @GetMapping("/{name}")
    public ResponseEntity<?> get(@PathVariable("name") String name){
        return service.one(name)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.status(HttpStatus.NOT_FOUND).body("not found"));
    }

    @PostMapping("/{name}/update")
    public ResponseEntity<?> update(@PathVariable ("name") String name, @RequestParam("description") String description) {
        return service.one(name)
                .<ResponseEntity<?>>map(existing -> ResponseEntity.ok(service.save(name, description)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("not found"));
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestParam("name") String name, @RequestParam("description") String description){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(name, description));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<?> delete(@PathVariable("name") String name){
        return service.remove(name) ? ResponseEntity.noContent().build()
                                    : ResponseEntity.status(HttpStatus.NOT_FOUND).body("not found");
    }
}
