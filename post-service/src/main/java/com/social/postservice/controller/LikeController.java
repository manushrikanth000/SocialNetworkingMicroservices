package com.social.postservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.social.postservice.entity.Like;
import com.social.postservice.service.PostService;


@RestController
@RequestMapping("/likes")
public class LikeController {
	
	@Autowired
	private PostService postService;
	
	public ResponseEntity<Like> like(@RequestBody Like like){
		return ResponseEntity.ok(postService.likePost(like));
	}
}
