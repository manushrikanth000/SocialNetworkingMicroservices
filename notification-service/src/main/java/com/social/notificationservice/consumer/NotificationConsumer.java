package com.social.notificationservice.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {
	
	private static final Logger logger = LoggerFactory.getLogger(NotificationConsumer.class);
	
	@KafkaListener(topics = "post-created", groupId = "notification-group")
	public void listenPostCreated(ConsumerRecord<?,?> record) {
		logger.info("New post notification: "+ record.value());
		System.out.println("Pushing notification: New post created!");
	}
	
	@KafkaListener(topics = "comment-added", groupId = "notification-group")
	public void listenCommentAdded(ConsumerRecord<?,?> record) {
		logger.info("New comment notification: "+ record.value());
		System.out.println("Pushing notification: New comment added!");
	}
	

}
