package com.whatsapp.chatbot.controller;

import com.whatsapp.chatbot.model.MessageRequest;
import com.whatsapp.chatbot.model.MessageResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    @PostMapping("/webhook")
    public MessageResponse handleWebhook(@RequestBody MessageRequest request) {
        String incomingText = request.getText() != null ? request.getText().trim() : "";
        logger.info("Received message: {}", incomingText);

        String replyText;
        String lowerCaseText = incomingText.toLowerCase();

        if (lowerCaseText.equals("hi") || lowerCaseText.equals("hello") || lowerCaseText.equals("hey")) {
            replyText = "Hello! Welcome to our support simulation. How can I help you today?\n\nPlease choose an option:\n1. Services\n2. Pricing\n3. Talk to Agent";
        } else if (lowerCaseText.equals("bye") || lowerCaseText.equals("goodbye")) {
            replyText = "Goodbye! Have a great day!";
        } else if (lowerCaseText.contains("service") || lowerCaseText.equals("1")) {
            replyText = "We offer Web Development, Mobile Apps, and Chatbot Solutions! Please let us know if you need more details.";
        } else if (lowerCaseText.contains("price") || lowerCaseText.contains("cost") || lowerCaseText.contains("pricing") || lowerCaseText.equals("2")) {
            replyText = "Our pricing plans start at $9.99/month. Visit our website for more details!";
        } else if (lowerCaseText.contains("agent") || lowerCaseText.contains("talk") || lowerCaseText.equals("3")) {
            replyText = "I'm redirecting you to our human agent. Please hold on for a moment!";
        } else if (lowerCaseText.contains("help") || lowerCaseText.contains("support") || lowerCaseText.contains("issue")) {
            replyText = "I see you need some help. Could you please provide more details about the issue?";
        } else {
            replyText = "I'm sorry, I'm just a simple bot and I'm not sure about that. Please reply with 1, 2, or 3, or type 'help'.";
        }

        logger.info("Replying with: {}", replyText);
        return new MessageResponse(replyText);
    }

    @GetMapping("/")
    public String healthCheck() {
        return "WhatsApp Chatbot Backend is running!";
    }
}
