package fr.iamdamba.javabookshelfapi.models.dtos.author;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.genre.GenreDto;

import java.util.List;
import java.util.UUID;

public record AuthorDto(UUID id, String firstName, String lastName, List<BookEntity> bookList) {
    public static AuthorDto fromEntity(AuthorEntity entity) {
        return new AuthorDto(entity.getId(), entity.getFirstname(), entity.getLastname(), entity.getRelatedBooks());
    }
}
