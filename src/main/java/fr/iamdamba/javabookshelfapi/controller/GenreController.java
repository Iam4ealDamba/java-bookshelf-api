package fr.iamdamba.javabookshelfapi.controller;

import fr.iamdamba.javabookshelfapi.controller.generic.GenericBaseController;
import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.CreateGenreDto;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.GenreDto;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.UpdateGenreDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController()
@RequestMapping("/api/v1/genres")
@RequiredArgsConstructor
public class GenreController implements GenericBaseController<GenreDto, GenreEntity, CreateGenreDto, UpdateGenreDto> {
    private final GenreService service;

    @GetMapping
    @Override
    public ResponseEntity<Page<GenreDto>> all(@PageableDefault Pageable pageable) {
        return service.all(pageable);
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<GenreDto> one(@PathVariable UUID id) throws NotFoundRessourceException {
        return service.one(id);
    }

    @PostMapping
    @Override
    public ResponseEntity<GenreDto> add(@RequestBody CreateGenreDto entity) throws ResourceAlreadyExistsException {
        return service.add(entity);
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<GenreDto> update(@PathVariable UUID id, @RequestBody UpdateGenreDto entity) throws NotFoundRessourceException, ResourceAlreadyExistsException {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<GenreDto> delete(@PathVariable UUID id) throws NotFoundRessourceException {
        return service.delete(id);
    }
}
