package fr.iamdamba.javabookshelfapi.controller;

import fr.iamdamba.javabookshelfapi.controller.generic.GenericBaseController;
import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.author.CreateAuthorDto;
import fr.iamdamba.javabookshelfapi.models.dtos.author.AuthorDto;
import fr.iamdamba.javabookshelfapi.models.dtos.author.UpdateAuthorDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController()
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController implements GenericBaseController<AuthorDto, AuthorEntity, CreateAuthorDto, UpdateAuthorDto> {
    private final AuthorService service;

    @GetMapping
    @Override
    public ResponseEntity<Page<AuthorDto>> all(@PageableDefault Pageable pageable) {
        return service.all(pageable);
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<AuthorDto> one(@PathVariable UUID id) throws UsernameNotFoundException {
        return service.one(id);
    }

    @PostMapping
    @Override
    public ResponseEntity<AuthorDto> add(@RequestBody CreateAuthorDto entity) throws ResourceAlreadyExistsException {
        return service.add(entity);
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<AuthorDto> update(@PathVariable UUID id, @RequestBody UpdateAuthorDto entity) throws NotFoundRessourceException {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<AuthorDto> delete(@PathVariable UUID id) throws NotFoundRessourceException {
        return service.delete(id);
    }
}
