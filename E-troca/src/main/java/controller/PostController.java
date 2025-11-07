package controller;

import entity.Post;
import entity.User;
import service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts") // Rotas protegidas (precisa de token)
public class PostController {

    @Autowired
    private PostService postService;

    // Pega o usuário logado (autenticado) através do token JWT
    private User getAuthenticatedUser(User user) {
        if (user == null) {
            throw new RuntimeException("Usuário não autenticado");
        }
        return user;
    }

    // Endpoint para o Feed (posts dos outros)
    @GetMapping("/feed")
    public ResponseEntity<List<Post>> getFeed(@AuthenticationPrincipal User user) {
        List<Post> feed = postService.getFeed(getAuthenticatedUser(user));
        return ResponseEntity.ok(feed);
    }
    
    // Endpoint para Meus Posts
    @GetMapping("/my-posts")
    public ResponseEntity<List<Post>> getMyPosts(@AuthenticationPrincipal User user) {
        List<Post> posts = postService.getMyPosts(getAuthenticatedUser(user));
        return ResponseEntity.ok(posts);
    }

    // Criar novo Post
    @PostMapping("/create")
    public ResponseEntity<Post> createPost(@RequestBody Post postData, @AuthenticationPrincipal User user) {
        Post newPost = postService.createPost(postData, getAuthenticatedUser(user));
        return ResponseEntity.ok(newPost);
    }

    // Deletar um Post (só o dono)
    @DeleteMapping("/{postId}")
    public ResponseEntity<String> deletePost(@PathVariable Long postId, @AuthenticationPrincipal User user) {
        try {
            postService.deletePost(postId, getAuthenticatedUser(user));
            return ResponseEntity.ok("Post deletado com sucesso.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage()); // 403 Forbidden
        }
    }

    // Marcar/Desmarcar Interesse
    @PostMapping("/{postId}/interest")
    public ResponseEntity<?> toggleInterest(@PathVariable Long postId, @AuthenticationPrincipal User user) {
         try {
            Post updatedPost = postService.markInterest(postId, getAuthenticatedUser(user));
            return ResponseEntity.ok(updatedPost);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}