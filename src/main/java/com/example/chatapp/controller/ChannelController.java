package com.example.chatapp.controller;

import com.example.chatapp.entity.Channel;
import com.example.chatapp.entity.ChannelMember;
import com.example.chatapp.entity.User;
import com.example.chatapp.enums.Role;
import com.example.chatapp.repository.ChannelMemberRepository;
import com.example.chatapp.repository.ChannelRepository;
import com.example.chatapp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/channels")
public class ChannelController {

    private final ChannelRepository channelRepository;
    private final ChannelMemberRepository channelMemberRepository;
    private final UserRepository userRepository;

    public ChannelController(
            ChannelRepository channelRepository,
            ChannelMemberRepository channelMemberRepository,
            UserRepository userRepository) {

        this.channelRepository = channelRepository;
        this.channelMemberRepository = channelMemberRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public Channel create(@RequestBody Channel channel) {
        return channelRepository.save(channel);
    }

    @GetMapping
    public List<Channel> getAll() {
        return channelRepository.findAll();
    }

    @PutMapping("/{id}")
    public Channel rename(
            @PathVariable Long id,
            @RequestBody Channel request) {

        Channel channel = channelRepository.findById(id)
                .orElseThrow();

        channel.setName(request.getName());

        return channelRepository.save(channel);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        channelRepository.deleteById(id);

        return "DELETED";
    }

    @PostMapping("/{id}/members/{userId}")
    public String addMember(
            @PathVariable Long id,
            @PathVariable Long userId) {

        Channel channel = channelRepository.findById(id)
                .orElseThrow();

        User user = userRepository.findById(userId)
                .orElseThrow();

        ChannelMember member = new ChannelMember();

        member.setChannel(channel);
        member.setUser(user);
        member.setRole(Role.MEMBER);

        channelMemberRepository.save(member);

        return "USER_ADDED";
    }
    @PostMapping("/{id}/admins/{userId}")
    public String grantAdmin(
            @PathVariable Long id,
            @PathVariable Long userId) {

        ChannelMember member =
                channelMemberRepository
                        .findByChannelIdAndUserId(id, userId)
                        .orElseThrow();

        member.setRole(Role.ADMIN);

        channelMemberRepository.save(member);

        return "ROLE_GRANTED";
    }
    @GetMapping("/{id}/members")
    public List<ChannelMember> getMembers(
            @PathVariable Long id) {

        return channelMemberRepository.findByChannelId(id);
    }
}