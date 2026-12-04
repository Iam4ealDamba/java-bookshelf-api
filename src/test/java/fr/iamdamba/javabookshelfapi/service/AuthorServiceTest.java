package fr.iamdamba.javabookshelfapi.service;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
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

import java.util.UUID;


public class AuthorServiceTest {

}
