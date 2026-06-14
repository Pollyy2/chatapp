package com.example.chatapp.controller;

import com.example.chatapp.entity.Channel;
import com.example.chatapp.entity.Message;
import com.example.chatapp.entity.User;
import com.example.chatapp.repository.ChannelRepository;
import com.example.chatapp.repository.MessageRepository;
import com.example.chatapp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ChannelRepository channelRepository;

    public MessageController(
            MessageRepository messageRepository,
            UserRepository userRepository,
            ChannelRepository channelRepository) {

        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.channelRepository = channelRepository;
    }

    @PostMapping("/private")
    public Message sendPrivateMessage(
            @RequestBody Map<String, Object> request) {

        Long from = Long.valueOf(request.get("from").toString());
        Long to = Long.valueOf(request.get("to").toString());

        User sender = userRepository.findById(from)
                .orElseThrow();

        User receiver = userRepository.findById(to)
                .orElseThrow();

        Message message = new Message();

        message.setSender(sender);
        message.setReceiver(receiver);
        message.setContent(request.get("content").toString());
        message.setPrivateMessage(true);

        return messageRepository.save(message);
    }

    @GetMapping("/private/{userId}")
    public List<Message> getPrivateMessages(
            @PathVariable Long userId) {

        return messageRepository.findByReceiverId(userId);
    }

    @PostMapping("/channel/{channelId}")
    public Message sendChannelMessage(
            @PathVariable Long channelId,
            @RequestBody Map<String, Object> request) {

        Long senderId =
                Long.valueOf(request.get("senderId").toString());

        User sender = userRepository.findById(senderId)
                .orElseThrow();

        Channel channel = channelRepository.findById(channelId)
                .orElseThrow();

        Message message = new Message();

        message.setSender(sender);
        message.setChannel(channel);
        message.setContent(request.get("content").toString());
        message.setPrivateMessage(false);

        return messageRepository.save(message);
    }

    @GetMapping("/channel/{channelId}")
    public List<Message> getChannelMessages(
            @PathVariable Long channelId) {

        return messageRepository.findByChannelId(channelId);
    }
}