package fr.iamdamba.javabookshelfapi.repository;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorEntity, UUID> {
    Page<AuthorEntity> search(Pageable pageable);

    Boolean existsByFirstnameAndLastname(String firstname, String lastname);
}
