package fr.iamdamba.javabookshelfapi.service.generic;

import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import jakarta.persistence.MappedSuperclass;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

public interface GenericBaseService<T, O, A, U> {
    ResponseEntity<Page<T>> all(@PageableDefault Pageable pageable);

    ResponseEntity<T> one(UUID id) throws NotFoundRessourceException;

    ResponseEntity<T> add(A entity) throws ResourceAlreadyExistsException;

    ResponseEntity<T> update(UUID id, U entity) throws NotFoundRessourceException, ResourceAlreadyExistsException;

    ResponseEntity<T> delete(UUID id) throws NotFoundRessourceException;
}
