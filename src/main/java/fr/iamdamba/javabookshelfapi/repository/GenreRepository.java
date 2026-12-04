package fr.iamdamba.javabookshelfapi.repository;

import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GenreRepository extends JpaRepository<GenreEntity, UUID> {
    Page<GenreEntity> search(Pageable pageable);

    Boolean existsByTitle(String title);
}
