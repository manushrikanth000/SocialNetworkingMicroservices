package com.social.chatservice.handler;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler{
	
	private final Map<String,WebSocketSession> sessions = new ConcurrentHashMap<>();
	
	@Override
	public void afterConnectionEstablished(WebSocketSession session) throws Exception{
		sessions.put(session.getId(), session);
	}
	
	@Override
	protected void handleTextMessage(WebSocketSession session,TextMessage message) throws Exception{
		for(WebSocketSession s: sessions.values()) {
			if(s.isOpen()) {
				s.sendMessage(new TextMessage("User "+session.getId() + ": "+ message.getPayload()));
			}
		}
	}
	
	@Override
	public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
		sessions.remove(session.getId());
	}

}
