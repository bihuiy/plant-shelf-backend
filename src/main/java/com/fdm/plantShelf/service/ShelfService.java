package com.fdm.plantShelf.service;

import com.fdm.plantShelf.exceptions.ShelfNotFoundException;
import com.fdm.plantShelf.model.Shelf;
import com.fdm.plantShelf.repo.PlantRepo;
import com.fdm.plantShelf.repo.ShelfRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShelfService {

    @Autowired
    private ShelfRepo shelfRepo;

    @Autowired
    private PlantRepo plantRepo;

    public List<Shelf> findAllShelves() {
        return shelfRepo.findAll();
    }

    public Shelf findShelfById(long shelfId) {
        return shelfRepo.findById(shelfId).orElseThrow(() -> new ShelfNotFoundException(shelfId));
    }

    public Shelf saveShelf(Shelf shelf) {
        return shelfRepo.save(shelf);
    }

    public Shelf updateFavoritePlant(long shelfId, Shelf shelf) {
        Shelf exsitingShelf = shelfRepo.findById(shelfId).orElseThrow(() -> new ShelfNotFoundException(shelfId));
        if (shelf.getLastWateredDate() != null) {
            exsitingShelf.setLastWateredDate(shelf.getLastWateredDate());
        }

        return shelfRepo.save(exsitingShelf);
    }

    public Shelf deletePlantFromShelf(long shelfId) {
        Shelf shelf = shelfRepo.findById(shelfId).orElseThrow(() -> new ShelfNotFoundException(shelfId));
        shelfRepo.deleteById(shelfId);

        return shelf;
    }
}
