package org.example.taskbackend.repositories;

import org.example.taskbackend.entity.Measure;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeasureRepository extends JpaRepository<Measure, Long>{
}
