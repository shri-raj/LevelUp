package com.example.LevelUp.user;

import com.example.LevelUp.activity.ActivityService;
import com.example.LevelUp.activity.ActivityType;
import com.example.LevelUp.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ActivityService activityService; // Injected ActivityService

    public User createUser(RegisterRequest registerRequest) {
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new IllegalArgumentException("Error: Username is already taken!");
        }
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new IllegalArgumentException("Error: Email is already in use!");
        }

        User user = User.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .build();
        return userRepository.save(user);
    }

    public UserDto getUserProfile(Long userId) {
        User user = findUserById(userId);
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .followerCount(user.getFollowers().size())
                .followingCount(user.getFollowing().size())
                .build();
    }

    @Transactional
    public void followUser(Long currentUserId, Long userIdToFollow) {
        User currentUser = findUserById(currentUserId);
        User userToFollow = findUserById(userIdToFollow);

        // Prevent self-follow
        if(currentUserId.equals(userIdToFollow)) {
            throw new IllegalArgumentException("You cannot follow yourself.");
        }

        currentUser.getFollowing().add(userToFollow);

        // ** Create an activity for this event **
        activityService.createActivity(
                currentUser,
                ActivityType.STARTED_FOLLOWING,
                userToFollow.getId(),
                "started following " + userToFollow.getUsername()
        );
    }

    public User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
    }
}