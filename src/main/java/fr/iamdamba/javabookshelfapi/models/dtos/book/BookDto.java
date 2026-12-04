package fr.iamdamba.javabookshelfapi.models.dtos.book;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;

import java.util.List;
import java.util.UUID;

public record BookDto(UUID id, String title, String isbn, boolean available, String description, int publicationYear,
                      int format, int pageNumber, List<AuthorEntity> authors, List<GenreEntity> genres) {
    public static BookDto fromEntity(BookEntity entity) {
        return new BookDto(entity.getId(),
                entity.getTitle(),
                entity.getIsbn(),
                entity.isAvailable(),
                entity.getDescription(),
                entity.getPublicationYear(),
                entity.getFormat(),
                entity.getPageNumber(),
                entity.getAuthors(),
                entity.getRelatedGenres());
    }
}
