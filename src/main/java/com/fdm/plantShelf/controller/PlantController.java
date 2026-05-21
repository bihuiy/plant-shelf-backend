package com.fdm.plantShelf.controller;

import com.fdm.plantShelf.model.Plant;
import com.fdm.plantShelf.service.PlantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/plants")
public class PlantController {

    @Autowired
    private PlantService plantService;

    @GetMapping
    public List<Plant> getAllPlants(){
        return plantService.findAllPlants();
    }

    @GetMapping("/{id}")
    public Plant getPlant(@PathVariable("id") Long plantId){
        return plantService.findPlantById(plantId);
    }

    @PostMapping
    public ResponseEntity<Plant> postPlant(@RequestBody Plant plant){
        Plant savedPlant = plantService.savePlant(plant);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("{id}").buildAndExpand(savedPlant.getPlantId()).toUri();

        return ResponseEntity.created(location).body(savedPlant);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plant> updatePlant(@PathVariable("id") Long plantId, @RequestBody Plant plant) {
        Plant updatedPlant = plantService.updatePlant(plantId,plant);
        return ResponseEntity.ok(updatedPlant);
    }

    @DeleteMapping("/{id}")
    public Plant deletePlant(@PathVariable("id") Long plantId) {
        return plantService.deletePlantById(plantId);
    }























}
