package fr.iamdamba.javabookshelfapi.entitiy;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "author")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    // ============================
    // Relationship
    // ============================
    @ManyToMany(mappedBy = "authors")
    @Builder.Default
    List<BookEntity> relatedBooks = new ArrayList<>();
}
