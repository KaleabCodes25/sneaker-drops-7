package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/sneakers")
@CrossOrigin
public class SneakerController {
    private final SneakerService sneakerService;


    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> search(@RequestParam(required = false) String brand,
                                @RequestParam(required = false) BigDecimal minPrice,
                                @RequestParam(required = false) BigDecimal maxPrice,
                                @RequestParam(required = false) Boolean limited
                                ){
        return sneakerService.search(brand,minPrice,maxPrice,limited);
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id){
        Sneaker sneaker = sneakerService.getById(id);

        if(id <= 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The id must be 1 or more not " + id);
        }

        if(sneaker == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with this " + id);
        }
        return sneaker;
    }

    @PostMapping
    public ResponseEntity<Sneaker> create(@Valid @RequestBody Sneaker sneaker){
        Sneaker saved = sneakerService.create(sneaker);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable int id, @Valid @RequestBody Sneaker sneaker) {
        Sneaker updated = sneakerService.update(id, sneaker);

        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return updated;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean deleted = sneakerService.delete(id);

        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }


        return ResponseEntity.noContent().build();
    }


}
