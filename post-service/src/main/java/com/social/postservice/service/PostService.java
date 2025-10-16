package com.social.postservice.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.social.postservice.client.UserClient;
import com.social.postservice.entity.Comment;
import com.social.postservice.entity.Like;
import com.social.postservice.entity.Post;
import com.social.postservice.repository.CommentRepository;
import com.social.postservice.repository.LikeRepository;
import com.social.postservice.repository.PostRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class PostService {
	@Autowired
	private PostRepository postRepository;
	@Autowired
	private LikeRepository likeRepository;
	@Autowired
	private CommentRepository commentRepository;
	@Autowired
	private UserClient userClient;
	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;
	
	@CircuitBreaker(name = "userClient", fallbackMethod = "fallbackGetUser")
	public Object getUser(Long id) {
		return userClient.getUserById(id);
	}
	
	public Object fallbackGetUser(Long id, Throwable t) {
		return "User unavailable";
	}
	
	public Post createPost(Post post) {
		Post saved = postRepository.save(post);
		kafkaTemplate.send("post-created",saved);
		return saved;
	}
	
	public Page<Post> getFeed(Pageable pageable){
		return postRepository.findAll(pageable);
	}

	public Page<Post> getUserPosts(Long userId, Pageable pageable){
		return postRepository.findByUserId(userId, pageable);
	}
	
	public Like likePost(Like like) {
		return likeRepository.save(like);
	}
	
	public Comment addComment(Comment comment) {
		Comment saved = commentRepository.save(comment);
		kafkaTemplate.send("comment-added",saved);
		return saved;
	}
	
	
	public String analyzeSentiment(String content) {
		if(content.toLowerCase().contains("good") || content.toLowerCase().contains("happy")) {
			return "positive";
		}
		return "neutral";
	}
	

}
