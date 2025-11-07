package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import entity.Post;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    
    // Encontra todos os posts criados por um usuário específico
    List<Post> findByCreatorId(Long creatorId);
    
    // Encontra todos os posts ONDE o ID do criador NÃO SEJA o ID do usuário logado
    List<Post> findByCreatorIdNot(Long userId);
}