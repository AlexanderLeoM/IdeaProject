package ru.developer.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.developer.spring.model.Innovation;

@Repository
public interface InnovationRepository extends JpaRepository<Innovation, Long> {
    java.util.List<Innovation> findByOwnerId(Long ownerId);
}
