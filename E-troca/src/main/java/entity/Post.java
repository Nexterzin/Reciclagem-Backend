package entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String location;

    @Column(name = "image_url")
    private String imageUrl;

    // Relação N:1 com User (Muitos posts pertencem a UM criador)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    // Mapeamento do Array de IDs do PostgreSQL
    // Usamos @ElementCollection para mapear coleções de tipos básicos
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "posts", joinColumns = @JoinColumn(name = "id")) // Junta na própria tabela
    @Column(name = "interested_user_ids")
    private List<Long> interestedUserIds;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}