package fr.iamdamba.javabookshelfapi.service;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.book.BookDto;
import fr.iamdamba.javabookshelfapi.models.dtos.book.CreateBookDto;
import fr.iamdamba.javabookshelfapi.models.dtos.book.UpdateBookDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.repository.AuthorRepository;
import fr.iamdamba.javabookshelfapi.repository.BookRepository;
import fr.iamdamba.javabookshelfapi.repository.GenreRepository;
import fr.iamdamba.javabookshelfapi.service.generic.GenericBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService implements GenericBaseService<BookDto, BookEntity, CreateBookDto, UpdateBookDto> {
    private final BookRepository repository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;

    @Override
    public ResponseEntity<Page<BookDto>> all(Pageable pageable) {
        Page<BookEntity> page = repository.search(pageable);
        return ResponseEntity.ok(page.map(BookDto::fromEntity));
    }

    @Override
    public ResponseEntity<BookDto> one(UUID id) throws NotFoundRessourceException {
        BookEntity occ = repository.findById(id).orElse(null);
        if (occ == null)
            throw new NotFoundRessourceException("Une erreur est survenu");
        BookDto dto = BookDto.fromEntity(occ);
        return ResponseEntity.ok(dto);
    }

    @Override
    public ResponseEntity<BookDto> add(CreateBookDto entity) throws ResourceAlreadyExistsException {
        boolean exist = repository.existsByIsbn(entity.isbn());
        if (exist)
            throw new ResourceAlreadyExistsException("A book already exists with ISBN: " + entity.isbn());

        List<AuthorEntity> authors = authorRepository.findAllById(entity.authors());
        List<GenreEntity> genres = genreRepository.findAllById(entity.genres());

        BookEntity newBook = BookEntity.builder()
                .title(entity.title())
                .isbn(entity.isbn())
                .available(entity.available())
                .description(entity.description())
                .publicationYear(entity.publicationYear())
                .format(entity.format())
                .pageNumber(entity.pageNumber())
                .authors(authors)
                .relatedGenres(genres)
                .build();

        BookEntity saved = repository.save(newBook);
        return ResponseEntity.ok(BookDto.fromEntity(saved));
    }

    @Override
    public ResponseEntity<BookDto> update(UUID id, UpdateBookDto entity) throws NotFoundRessourceException, ResourceAlreadyExistsException {
        boolean occBook = repository.existsById(id);
        if (occBook)
            throw new NotFoundRessourceException("Une erreur est survenu");

        boolean exist = repository.existsByIsbnAndIdNot(entity.isbn(), id);
        if (exist)
            throw new ResourceAlreadyExistsException("A book already exists with ISBN: " + entity.isbn());

        List<AuthorEntity> authors = new ArrayList<>();
        for (UUID authorId : entity.authors()) {
            AuthorEntity author = authorRepository.findById(authorId).orElseThrow(() -> new NotFoundRessourceException("Une erreur est survenu"));
            authors.add(author);
        }

        List<GenreEntity> genres = new ArrayList<>();
        for (UUID genreId : entity.genres()) {
            GenreEntity genre = genreRepository.findById(genreId).orElseThrow(() -> new NotFoundRessourceException("Une erreur est survenu"));
            genres.add(genre);
        }

        BookEntity updatedBook = repository.findById(id).get();
        updatedBook.setTitle(entity.title());
        updatedBook.setIsbn(entity.isbn());
        updatedBook.setAvailable(entity.available());
        updatedBook.setDescription(entity.description());
        updatedBook.setPublicationYear(entity.publicationYear());
        updatedBook.setFormat(entity.format());
        updatedBook.setPageNumber(entity.pageNumber());
        updatedBook.setAuthors(authors);
        updatedBook.setRelatedGenres(genres);

        BookEntity saved = repository.save(updatedBook);
        return ResponseEntity.ok(BookDto.fromEntity(saved));
    }

    @Override
    public ResponseEntity<BookDto> delete(UUID id) throws NotFoundRessourceException {
        boolean exist = repository.existsById(id);
        if (!exist)
            throw new NotFoundRessourceException("Une erreur est survenu");
        repository.deleteById(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
}
