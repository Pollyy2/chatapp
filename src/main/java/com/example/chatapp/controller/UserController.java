package com.example.chatapp.controller;

import com.example.chatapp.entity.Friendship;
import com.example.chatapp.entity.User;
import com.example.chatapp.repository.FriendshipRepository;
import com.example.chatapp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final FriendshipRepository friendshipRepository;

    public UserController(
            UserRepository userRepository,
            FriendshipRepository friendshipRepository) {

        this.userRepository = userRepository;
        this.friendshipRepository = friendshipRepository;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> searchUsers(
            @RequestParam(required = false) String query) {

        if (query == null || query.isBlank()) {
            return userRepository.findAll();
        }

        return userRepository.findByUsernameContainingIgnoreCase(query);
    }

    @PostMapping("/{id}/friends/{friendId}")
    public String addFriend(
            @PathVariable Long id,
            @PathVariable Long friendId) {

        User user = userRepository.findById(id)
                .orElseThrow();

        User friend = userRepository.findById(friendId)
                .orElseThrow();

        Friendship friendship = new Friendship();

        friendship.setUser(user);
        friendship.setFriend(friend);

        friendshipRepository.save(friendship);

        return "FRIEND_ADDED";
    }

    @GetMapping("/{id}/friends")
    public List<Friendship> getFriends(
            @PathVariable Long id) {

        return friendshipRepository.findByUserId(id);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        userRepository.deleteById(id);

        return "USER_DELETED";
    }
}