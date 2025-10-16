package com.social.postservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.social.postservice.entity.Post;
import com.social.postservice.service.PostService;

@RestController
@RequestMapping("/posts")
public class PostController {
	@Autowired
	private PostService postService;
	
	@PostMapping
	public ResponseEntity<Post> create(@RequestBody Post post){
		return ResponseEntity.ok(postService.createPost(post));
	}
	
	@GetMapping
	public ResponseEntity<Page<Post>> getFeed(Pageable pageable){
		return ResponseEntity.ok(postService.getFeed(pageable));
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<Page<Post>> getUserPosts(@PathVariable Long userId, Pageable pageable){
		return ResponseEntity.ok(postService.getUserPosts(userId, pageable));
	}
	
	public ResponseEntity<String> getSentiment(@PathVariable Long id, @RequestParam String content){
		return ResponseEntity.ok(postService.analyzeSentiment(content));
	}
}
