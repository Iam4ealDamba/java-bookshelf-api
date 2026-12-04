package fr.iamdamba.javabookshelfapi.models.dtos.author;

import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;

import java.util.List;
import java.util.UUID;

public record CreateAuthorDto(String firstName, String lastName, List<UUID> bookList) {
}
