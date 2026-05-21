package com.fdm.plantShelf.service;

import com.fdm.plantShelf.exceptions.PlantNotFoundException;
import com.fdm.plantShelf.model.Plant;
import com.fdm.plantShelf.repo.PlantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlantService {

    @Autowired
    private PlantRepo plantRepo;

    public List<Plant> findAllPlants() {
        return plantRepo.findAll();
    }

    public Plant findPlantById(Long plantId) {
        return plantRepo.findById(plantId).orElseThrow(() -> new PlantNotFoundException(plantId));
    }

    public Plant savePlant(Plant plant) {
        return plantRepo.save(plant);
    }

    public Plant updatePlant(Long plantId, Plant plant) {
        Plant existingPlant = plantRepo.findById(plantId).orElseThrow(() -> new PlantNotFoundException(plantId));

        if (plant.getName() != null) {
            existingPlant.setName(plant.getName());
        }
        if (plant.getSunlight() != null) {
            existingPlant.setSunlight(plant.getSunlight());
        }
        if (plant.getWaterSchedule() != null) {
            existingPlant.setWaterSchedule(plant.getWaterSchedule());
        }

        return plantRepo.save(existingPlant);
    }

    public Plant deletePlantById(Long plantId) {
        Plant plant = plantRepo.findById(plantId).orElseThrow(() -> new PlantNotFoundException(plantId));

        plantRepo.deleteById(plantId);

        return plant;
    }
}
