package com.fdm.plantShelf.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Shelf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "plant_id")
    private Plant plant;

    private LocalDate lastWateredDate;
    private LocalDate addedDate;

    public Shelf() {
        super();
    }

    public Shelf(Plant plant, LocalDate lastWateredDate, LocalDate addedDate) {
        super();
        this.plant = plant;
        this.lastWateredDate = lastWateredDate;
        this.addedDate = addedDate;
    }

    public long getId() {
        return id;
    }

    public Plant getPlant() {
        return plant;
    }

    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    public LocalDate getLastWateredDate() {
        return lastWateredDate;
    }

    public void setLastWateredDate(LocalDate lastWateredDate) {
        this.lastWateredDate = lastWateredDate;
    }

    public LocalDate getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(LocalDate addedDate) {
        this.addedDate = addedDate;
    }
}
