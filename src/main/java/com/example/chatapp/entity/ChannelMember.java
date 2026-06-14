package com.example.chatapp.entity;

import com.example.chatapp.enums.Role;
import jakarta.persistence.*;

@Entity
public class ChannelMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Channel channel;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private Role role;

    public ChannelMember() {
    }

    public Long getId() {
        return id;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}