package fr.iamdamba.javabookshelfapi.controller;

import fr.iamdamba.javabookshelfapi.controller.generic.GenericBaseController;
import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.book.BookDto;
import fr.iamdamba.javabookshelfapi.models.dtos.book.CreateBookDto;
import fr.iamdamba.javabookshelfapi.models.dtos.book.UpdateBookDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController()
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController implements GenericBaseController<BookDto, BookEntity, CreateBookDto, UpdateBookDto> {
    private final BookService service;

    @GetMapping
    @Override
    public ResponseEntity<Page<BookDto>> all(@PageableDefault Pageable pageable) {
        return service.all(pageable);
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<BookDto> one(@PathVariable UUID id) throws NotFoundRessourceException {
        return service.one(id);
    }

    @PostMapping
    @Override
    public ResponseEntity<BookDto> add(@RequestBody CreateBookDto entity) throws ResourceAlreadyExistsException {
        return service.add(entity);
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<BookDto> update(@PathVariable UUID id, @RequestBody UpdateBookDto entity) throws NotFoundRessourceException, ResourceAlreadyExistsException {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<BookDto> delete(@PathVariable UUID id) throws NotFoundRessourceException {
        return service.delete(id);
    }
}
