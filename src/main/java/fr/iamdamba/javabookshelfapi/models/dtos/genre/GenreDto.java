package fr.iamdamba.javabookshelfapi.models.dtos.genre;

import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;

import java.util.List;
import java.util.UUID;

public record GenreDto(UUID id, String title, String description, List<BookEntity> relatedBooks) {
    public static GenreDto fromEntity(GenreEntity entity) {
        return new GenreDto(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getBooks());
    }
}
