package fr.iamdamba.javabookshelfapi.models.dtos.book;

import java.util.List;
import java.util.UUID;

public record UpdateBookDto(String title, String isbn, boolean available, String description,
                            int publicationYear,
                            int format, int pageNumber, List<UUID> authors, List<UUID> genres) {

}
