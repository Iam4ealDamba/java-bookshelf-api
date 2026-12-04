package fr.iamdamba.javabookshelfapi.models.dtos.genre;

import fr.iamdamba.javabookshelfapi.entitiy.BookEntity;

import java.util.List;
import java.util.UUID;

public record UpdateGenreDto(String title, String description, List<UUID> relatedBooks) {
}
