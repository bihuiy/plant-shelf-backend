package com.fdm.plantShelf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Plant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long plantId;
    private String name;
    private String sunlight;
    private Integer waterSchedule;

    public Plant() {
        super();
    }

    public Plant(String name, String sunlight, Integer waterSchedule) {
        super();
        this.name = name;
        this.sunlight = sunlight;
        this.waterSchedule = waterSchedule;
    }

    public long getPlantId() {
        return plantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSunlight() {
        return sunlight;
    }

    public void setSunlight(String sunlight) {
        this.sunlight = sunlight;
    }

    public Integer getWaterSchedule() {
        return waterSchedule;
    }

    public void setWaterSchedule(Integer waterSchedule) {
        this.waterSchedule = waterSchedule;
    }
}
