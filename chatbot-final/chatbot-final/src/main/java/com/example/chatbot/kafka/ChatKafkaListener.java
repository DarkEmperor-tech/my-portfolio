package com.example.chatbot.kafka;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ChatKafkaListener {

    private static final Log log = LogFactory.getLog(ChatKafkaListener.class);

    @KafkaListener(topics = "chat-messages", groupId = "chat-group")
    public void onMessage(String message) {
        log.info("Received from Kafka: " + message);
    }
}
