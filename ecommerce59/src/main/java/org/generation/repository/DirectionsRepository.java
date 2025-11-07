package org.generation.repository;


import org.generation.model.Directions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DirectionsRepository extends JpaRepository<Directions,Long> {
}
