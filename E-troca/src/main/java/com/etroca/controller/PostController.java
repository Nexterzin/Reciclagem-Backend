package com.etroca.controller;

import com.etroca.dto.PostDTO;
import com.etroca.dto.UserDTO;
import com.etroca.entity.Post;
import com.etroca.entity.User;
import com.etroca.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    private User getAuthenticatedUser(User user) {
        if (user == null) throw new RuntimeException("Usuário não autenticado");
        return user;
    }

    @GetMapping("/feed")
    public ResponseEntity<List<PostDTO>> getFeed(@AuthenticationPrincipal User user) {
        List<Post> posts = postService.getAllPosts();
        List<PostDTO> dtos = posts.stream().map(PostDTO::new).toList();
        return ResponseEntity.ok(dtos);
    }


    @GetMapping("/my-posts")
    public ResponseEntity<List<PostDTO>> getMyPosts(@AuthenticationPrincipal User user) {
        List<Post> posts = postService.getMyPosts(user);
        List<PostDTO> dtos = posts.stream().map(PostDTO::new).toList();
        return ResponseEntity.ok(dtos);
    }

    @PostMapping(value = "/create", consumes = {"multipart/form-data"})
    public ResponseEntity<PostDTO> createPost(
        @RequestPart("title") String title,
        @RequestPart("description") String description,
        @RequestPart("location") String location,
        @RequestPart(value = "image", required = false) MultipartFile image,
        @AuthenticationPrincipal User user
    ) {
        User authenticatedUser = getAuthenticatedUser(user);

        String imageUrl = null;
        if (image != null && !image.isEmpty()) {
            imageUrl = postService.saveImage(image);
        }

        Post post = new Post();
        post.setTitle(title);
        post.setDescription(description);
        post.setLocation(location);
        post.setImageUrl(imageUrl);
        post.setCreator(authenticatedUser);

        Post savedPost = postService.createPost(post, authenticatedUser);

        PostDTO dto = new PostDTO();
        dto.setId(savedPost.getId());
        dto.setTitle(savedPost.getTitle());
        dto.setDescription(savedPost.getDescription());
        dto.setLocation(savedPost.getLocation());
        dto.setImageUrl(savedPost.getImageUrl());

        return ResponseEntity.ok(dto);
    }


    @DeleteMapping("/{postId}")
    public ResponseEntity<String> deletePost(@PathVariable Long postId, @AuthenticationPrincipal User user) {
        postService.deletePost(postId, getAuthenticatedUser(user));
        return ResponseEntity.ok("Post deletado com sucesso.");
    }

    @PostMapping("/{postId}/interest")
    public ResponseEntity<PostDTO> toggleInterest(@PathVariable Long postId, @AuthenticationPrincipal User user) {
        Post updatedPost = postService.markInterest(postId, user);
        return ResponseEntity.ok(new PostDTO(updatedPost));
    }

}
