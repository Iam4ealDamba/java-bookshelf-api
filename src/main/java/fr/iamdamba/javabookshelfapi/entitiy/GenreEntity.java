package fr.iamdamba.javabookshelfapi.entitiy;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "genre")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenreEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column
    private String description;

    // ============================
    // Relationship
    // ============================
    @ManyToMany(mappedBy = "relatedGenres")
    @Builder.Default
    private List<BookEntity> books = new ArrayList<>();
}
