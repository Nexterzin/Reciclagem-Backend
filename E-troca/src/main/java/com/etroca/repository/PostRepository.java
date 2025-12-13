package com.etroca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etroca.entity.Post;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    
    List<Post> findByCreatorId(Long creatorId);
    
    List<Post> findByCreatorIdNot(Long userId);
}