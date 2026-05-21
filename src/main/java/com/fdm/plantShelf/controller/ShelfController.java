package com.fdm.plantShelf.controller;

import com.fdm.plantShelf.model.Shelf;
import com.fdm.plantShelf.service.ShelfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/shelves")
public class ShelfController {

    @Autowired
    private ShelfService shelfService;

    @GetMapping
    public List<Shelf> getAllFavouritePlants() {
        return shelfService.findAllShelves();
    }

    @GetMapping("/{id}")
    public Shelf getFavouritePlant(@PathVariable("id") Long shelfId) {
        return shelfService.findShelfById(shelfId);
    }

    @PostMapping
    public ResponseEntity<Shelf> addPlantToShelf(@RequestBody Shelf shelf) {
        shelf.setAddedDate(LocalDate.now());
        Shelf savedShelf = shelfService.saveShelf(shelf);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("{id}").buildAndExpand(savedShelf.getPlant().getPlantId()).toUri();

        return ResponseEntity.created(location).body(savedShelf);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Shelf> updateFavoritePlant(@PathVariable("id") Long shelfId, @RequestBody Shelf shelf) {
        Shelf updatedShelf = shelfService.updateFavoritePlant(shelfId, shelf);
        return ResponseEntity.ok(updatedShelf);
    }

    @DeleteMapping("/{id}")
    public Shelf deletePlantFromShelf(@PathVariable("id") Long shelfId) {
        return shelfService.deletePlantFromShelf(shelfId);
    }

}
