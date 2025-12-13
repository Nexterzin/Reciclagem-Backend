package com.etroca.dto;

import lombok.Data;
import java.util.List;
import java.util.stream.Collectors;
import com.etroca.entity.Post;

@Data
public class PostDTO {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String imageUrl;
    private UserDTO creator;
    private List<UserDTO> interestedUsers; 

    public PostDTO(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.description = post.getDescription();
        this.location = post.getLocation();
        this.imageUrl = post.getImageUrl();
        this.creator = new UserDTO(post.getCreator());

        this.interestedUsers = post.getInterestedUsers() != null
            ? post.getInterestedUsers().stream().map(UserDTO::new).collect(Collectors.toList())
            : List.of();
    }

    public PostDTO() {}
}
