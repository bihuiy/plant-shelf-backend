package com.fdm.plantShelf.repo;

import com.fdm.plantShelf.model.Shelf;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShelfRepo extends JpaRepository<Shelf, Long> {
}
