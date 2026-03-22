package org.example.repository;

import org.example.entity.ContentCreator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentCreatorRepository extends JpaRepository<ContentCreator, Long> {
}