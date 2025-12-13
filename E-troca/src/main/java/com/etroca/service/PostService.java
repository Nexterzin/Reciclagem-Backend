package com.etroca.service;

import com.etroca.entity.Post;
import com.etroca.entity.User;
import com.etroca.repository.PostRepository;
import com.etroca.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository; 
    
    public List<Post> getFeed(User user) {
        return postRepository.findByCreatorIdNot(user.getId());
    }

    public List<Post> getMyPosts(User user) {
        return postRepository.findByCreatorId(user.getId());
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post não encontrado"));
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post createPost(Post postData, User creator) {
        User existingUser = userRepository.findById(creator.getId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        postData.setCreator(existingUser);
        postData.setCreatedAt(LocalDateTime.now());
        postData.setUpdatedAt(LocalDateTime.now());

        return postRepository.save(postData);
    }

    public void deletePost(Long postId, User user) {
        Post post = getPostById(postId);

        if (!Objects.equals(post.getCreator().getId(), user.getId())) {
            throw new RuntimeException("Acesso negado: Você não é o dono deste post.");
        }

        postRepository.delete(post);
    }

    public Post markInterest(Long postId, User user) {
        Post post = getPostById(postId);

        if (Objects.equals(post.getCreator().getId(), user.getId())) {
            throw new RuntimeException("Você não pode marcar interesse no seu próprio post.");
        }

        List<Long> interestedIds = post.getInterestedUserIds();

        if (interestedIds.contains(user.getId())) {
            interestedIds.remove(user.getId());
        } else {
            interestedIds.add(user.getId());
        }

        post.setInterestedUserIds(interestedIds);
        return postRepository.save(post);
    }

    public String saveImage(MultipartFile file) {
        try {
            String folder = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(folder);
            if (!dir.exists()) dir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get(folder + fileName);

            Files.write(path, file.getBytes());   

            return "http://localhost:8080/uploads/" + fileName;
        } catch (IOException e) {
            throw new RuntimeException("Falha ao salvar a imagem", e);
        }
    }
}
