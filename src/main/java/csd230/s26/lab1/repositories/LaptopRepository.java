package csd230.s26.lab1.repositories;

import csd230.s26.lab1.entities.BookEntity;
import csd230.s26.lab1.entities.LaptopEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaptopRepository extends JpaRepository<LaptopEntity, Long> {
}
