package com.social.postservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.social.postservice.entity.Comment;
import com.social.postservice.service.PostService;

@RestController
@RequestMapping("/comments")
public class CommentController {
	
	@Autowired
	private PostService postService;
	
	public ResponseEntity<Comment> add(@RequestBody Comment comment){
	return ResponseEntity.ok(postService.addComment(comment));
	}
}
