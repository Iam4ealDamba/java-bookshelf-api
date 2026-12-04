package fr.iamdamba.javabookshelfapi.service;

import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.CreateGenreDto;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.GenreDto;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.UpdateGenreDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.repository.BookRepository;
import fr.iamdamba.javabookshelfapi.repository.GenreRepository;
import fr.iamdamba.javabookshelfapi.service.generic.GenericBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GenreService implements GenericBaseService<GenreDto, GenreEntity, CreateGenreDto, UpdateGenreDto> {
    private final GenreRepository genreRepository;
    private final BookRepository bookRepository;

    @Override
    public ResponseEntity<Page<GenreDto>> all(Pageable pageable) {
        Page<GenreEntity> page = genreRepository.search(pageable);
        return ResponseEntity.ok(page.map(GenreDto::fromEntity));
    }

    @Override
    public ResponseEntity<GenreDto> one(UUID id) throws NotFoundRessourceException {
        GenreEntity occ = genreRepository.findById(id).orElse(null);
        if (occ == null)
            throw new NotFoundRessourceException("Une erreur est survenu");

        return ResponseEntity.ok(GenreDto.fromEntity(occ));
    }

    @Override
    public ResponseEntity<GenreDto> add(CreateGenreDto entity) throws ResourceAlreadyExistsException {
        boolean exist = genreRepository.existsByTitle(entity.title());
        if (exist)
            throw new ResourceAlreadyExistsException("Ce genre existe déjà.");

        GenreEntity newGenre = GenreEntity.builder()
                .title(entity.title())
                .description(entity.description())
                .build();

        GenreEntity saved = genreRepository.save(newGenre);
        return ResponseEntity.ok(GenreDto.fromEntity(saved));
    }

    @Override
    public ResponseEntity<GenreDto> update(UUID id, UpdateGenreDto entity) throws NotFoundRessourceException, ResourceAlreadyExistsException {
        boolean exists = genreRepository.existsById(id);
        if (exists)
            throw new NotFoundRessourceException("Une erreur est survenu");

        boolean existsByTitle = genreRepository.existsByTitle(entity.title());
        if (existsByTitle)
            throw new ResourceAlreadyExistsException("Une erreur est survenu");

        List<BookEntity> books = new ArrayList<>();
        for (UUID bookId : entity.relatedBooks()) {
            BookEntity book = bookRepository.findById(bookId).orElseThrow(() ->
                    new NotFoundRessourceException("Livre non trouvé: " + bookId));
            if (book != null) {
                books.add(book);
            }
        }

        GenreEntity updatedBook = genreRepository.findById(id).get();
        updatedBook.setTitle(entity.title());
        updatedBook.setDescription(entity.description());
        updatedBook.setBooks(books);

        GenreEntity saved = genreRepository.save(updatedBook);
        return ResponseEntity.ok(GenreDto.fromEntity(saved));
    }

    @Override
    public ResponseEntity<GenreDto> delete(UUID id) throws NotFoundRessourceException {
        boolean exist = genreRepository.existsById(id);
        if (!exist)
            throw new NotFoundRessourceException("Une erreur est survenu");
        genreRepository.deleteById(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
}
