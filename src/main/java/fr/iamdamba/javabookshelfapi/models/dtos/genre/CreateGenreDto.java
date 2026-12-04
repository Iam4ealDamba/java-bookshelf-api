package fr.iamdamba.javabookshelfapi.models.dtos.genre;

import fr.iamdamba.javabookshelfapi.entitiy.GenreEntity;

import java.util.List;
import java.util.UUID;

public record CreateGenreDto(String title, String description) {
}
