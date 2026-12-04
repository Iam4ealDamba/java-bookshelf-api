package fr.iamdamba.javabookshelfapi.service;

import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.CreateGenreDto;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.GenreDto;
import fr.iamdamba.javabookshelfapi.models.exception.NotFoundRessourceException;
import fr.iamdamba.javabookshelfapi.models.exception.ResourceAlreadyExistsException;
import fr.iamdamba.javabookshelfapi.repository.BookRepository;
import fr.iamdamba.javabookshelfapi.repository.GenreRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class GenreServiceTest {
    @Mock
    private GenreRepository repository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private GenreService service;

    @BeforeEach
    public void setup() {

    }

    // One
    @Test
    @DisplayName("Should return Dto Genre from id")
    public void shouldReturnDtoFromId() throws NotFoundRessourceException {
        // Arrange
        UUID id = UUID.randomUUID();
        GenreEntity entity = new GenreEntity();
        entity.setId(id);
        entity.setTitle("Fantasy");

        // Apply when repository use findById
        when(repository.findById(id)).thenReturn(Optional.of(entity));

        // Act
        ResponseEntity<GenreDto> response = service.one(id);

        // Assert
        assertNotNull(response.getBody()); // Assert that response body is not null
        assertEquals("Fantasy", response.getBody().title()); // Expect object's title to be "Fantasy"

        // Verify
        verify(repository).findById(id); // Verify if repo.findById() was executed with id variable.
    }

    @Test
    @DisplayName("should throw NotFoundRessourceException When Id Not Found")
    public void shouldThrowNotFoundRessourceExceptionWhenIdNotFound() {
        // Arrange
        UUID incorrectId = UUID.randomUUID();

        when(repository.findById(incorrectId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NotFoundRessourceException.class, () -> service.one(incorrectId));

        // Verify
        verify(repository).findById(incorrectId);
    }

    // Add
    @Test
    @DisplayName("Should Add Genre If Not Already Present")
    public void shouldAddGenreIfNotAlreadyPresent() throws ResourceAlreadyExistsException {
        // Arrange
        CreateGenreDto createDto = new CreateGenreDto("Aventure", "Le genre aventure est super");
        GenreEntity entity = new GenreEntity();
        entity.setId(UUID.randomUUID());
        entity.setTitle("Aventure");
        entity.setDescription("Le genre aventure est super");

        when(repository.existsByTitle(createDto.title())).thenReturn(false);
        when(repository.save(any(GenreEntity.class))).thenReturn(entity);

        // Act
        ResponseEntity<GenreDto> response = service.add(createDto);
        ArgumentCaptor<GenreEntity> captor =
                ArgumentCaptor.forClass(GenreEntity.class);

        // Verify
        verify(repository).existsByTitle(createDto.title());
        verify(repository).save(captor.capture());

        // Only capture after the save verification is done above
        GenreEntity capturedEntity = captor.getValue();

        // Asserts
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Aventure", capturedEntity.getTitle());
        assertEquals("Le genre aventure est super", capturedEntity.getDescription());
    }

    @Test
    @DisplayName("should throw ResourceAlreadyExistsException When already exists")
    public void shouldThrowResourceAlreadyExistsExceptionWhenAlreadyExists() {
        // Arrange
        CreateGenreDto createDto = new CreateGenreDto("Aventure", "Le genre aventure est super");
        GenreEntity entity = new GenreEntity();
        entity.setId(UUID.randomUUID());
        entity.setTitle("Aventure");
        entity.setDescription("Le genre aventure est super");

        when(repository.existsByTitle(entity.getTitle())).thenReturn(true);

        // Act & Assert
        assertThrows(ResourceAlreadyExistsException.class, () -> service.add(createDto));

        // Verify
        verify(repository).findById(incorrectId);
    }
}
