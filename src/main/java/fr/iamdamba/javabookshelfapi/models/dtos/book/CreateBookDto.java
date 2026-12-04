package fr.iamdamba.javabookshelfapi.models.dtos.book;

import fr.iamdamba.javabookshelfapi.entitiy.AuthorEntity;
import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;
import fr.iamdamba.javabookshelfapi.models.dtos.author.AuthorDto;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public record CreateBookDto(String title, String isbn, boolean available, String description,
                            int publicationYear,
                            int format, int pageNumber, List<UUID> authors, List<UUID> genres) {

}
