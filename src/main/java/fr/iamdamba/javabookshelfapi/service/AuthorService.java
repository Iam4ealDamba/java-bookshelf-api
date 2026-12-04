package fr.iamdamba.javabookshelfapi.service;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.author.AuthorDto;
import fr.iamdamba.javabookshelfapi.models.dtos.author.CreateAuthorDto;
import fr.iamdamba.javabookshelfapi.models.dtos.author.UpdateAuthorDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.repository.AuthorRepository;
import fr.iamdamba.javabookshelfapi.repository.BookRepository;
import fr.iamdamba.javabookshelfapi.service.generic.GenericBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthorService implements GenericBaseService<AuthorDto, AuthorEntity, CreateAuthorDto, UpdateAuthorDto> {
    private final AuthorRepository repository;
    private final BookRepository bookRepository;

    @Override
    public ResponseEntity<Page<AuthorDto>> all(Pageable pageable) {
        Page<AuthorEntity> page = repository.search(pageable);
        return ResponseEntity.ok(page.map(AuthorDto::fromEntity));
    }

    @Override
    public ResponseEntity<AuthorDto> one(UUID id) {
        AuthorEntity occ = repository.findById(id).orElse(null);
        if (occ == null)
            throw new UsernameNotFoundException("Une erreur est survenu");
        AuthorDto dto = AuthorDto.fromEntity(occ);
        return ResponseEntity.ok(dto);
    }

    @Override
    public ResponseEntity<AuthorDto> add(CreateAuthorDto entity) throws ResourceAlreadyExistsException {
        boolean exist = repository.existsByFirstnameAndLastname(entity.firstName(), entity.lastName());
        if (exist)
            throw new ResourceAlreadyExistsException("Une erreur est survenu");

        AuthorEntity newAuthor = AuthorEntity.builder()
                .firstname(entity.firstName())
                .lastname(entity.lastName())
                .build();

        AuthorEntity saved = repository.save(newAuthor);
        return ResponseEntity.ok(AuthorDto.fromEntity(saved));
    }


    @Override
    public ResponseEntity<AuthorDto> update(UUID id, UpdateAuthorDto entity) throws NotFoundRessourceException {
        boolean existsById = repository.existsById(id);
        if (existsById)
            throw new NotFoundRessourceException("Une erreur est survenu");

        boolean existsByFirstnameAndLastname = repository.existsByFirstnameAndLastname(entity.firstName(), entity.lastName());
        if (existsByFirstnameAndLastname)
            throw new NotFoundRessourceException("Une erreur est survenu");

        AuthorEntity newAuthor = repository.findById(id).get();
        newAuthor.setFirstname(entity.firstName());
        newAuthor.setLastname(entity.lastName());

        AuthorEntity saved = repository.save(newAuthor);
        return ResponseEntity.ok(AuthorDto.fromEntity(saved));
    }

    @Override
    public ResponseEntity<AuthorDto> delete(UUID id) throws NotFoundRessourceException {
        boolean exist = repository.existsById(id);
        if (!exist)
            throw new NotFoundRessourceException("Une erreur est survenu");
        repository.deleteById(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
}
