package com.springboot.twitter.controller;

import com.springboot.twitter.repository.Post;
import com.springboot.twitter.service.PostService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/posts")
public class PostController {

     private final PostService postService;

     public PostController(PostService postService) {
         this.postService = postService;
     }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('user')")
     public List<Post> getPosts() {
        return postService.getPosts();
    }

    @GetMapping(path="{id}")
    public Post getPost(@PathVariable Long id) {
         return postService.getPost(id);
    }

    @DeleteMapping(path="{id}")
    public void deletePost(@PathVariable Long id) {
         postService.deletePost(id);
    }

    @PostMapping
    public Post createPost(@RequestBody Post post) {
         return postService.createPost(post);
    }
}
