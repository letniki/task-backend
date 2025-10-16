package org.example.taskbackend.repositories;

import org.example.taskbackend.entity.TypeObj;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypeObjRepository extends JpaRepository<TypeObj, Long> {
}
