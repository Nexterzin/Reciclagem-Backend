package service;

import entity.Post;
import entity.User;
import repository.PostRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    // Retorna todos os posts MENOS os do usuário logado (para o Feed)
    public List<Post> getFeed(User user) {
        return postRepository.findByCreatorIdNot(user.getId());
    }

    // Retorna apenas os posts do usuário logado
    public List<Post> getMyPosts(User user) {
        return postRepository.findByCreatorId(user.getId());
    }
    
    public Post getPostById(Long id) {
        return postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post não encontrado"));
    }

    // Cria um novo Post
    public Post createPost(Post postData, User creator) {
        postData.setCreator(creator);
        postData.setCreatedAt(LocalDateTime.now());
        postData.setUpdatedAt(LocalDateTime.now());
        return postRepository.save(postData);
    }

    // Deleta um Post (com checagem de dono)
    public void deletePost(Long postId, User user) {
        Post post = getPostById(postId);

        // Checagem de segurança (só o dono pode deletar)
        if (!Objects.equals(post.getCreator().getId(), user.getId())) {
            throw new RuntimeException("Acesso negado: Você não é o dono deste post.");
        }
        
        postRepository.delete(post);
    }

    // Marca interesse em um Post
    public Post markInterest(Long postId, User user) {
        Post post = getPostById(postId);
        
        // Não pode marcar interesse no próprio post
        if (Objects.equals(post.getCreator().getId(), user.getId())) {
             throw new RuntimeException("Você não pode marcar interesse no seu próprio post.");
        }

        List<Long> interestedIds = post.getInterestedUserIds();

        // Se já tem interesse, remove. Se não tem, adiciona. (Toggle)
        if (interestedIds.contains(user.getId())) {
            interestedIds.remove(user.getId());
        } else {
            interestedIds.add(user.getId());
        }
        
        post.setInterestedUserIds(interestedIds);
        return postRepository.save(post);
    }
}