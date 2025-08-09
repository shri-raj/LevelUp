package com.example.LevelUp.activity;

import com.example.LevelUp.user.User;
import com.example.LevelUp.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserService userService;

    public void createActivity(User user, ActivityType type, Long subjectId, String description) {
        Activity activity = Activity.builder()
                .user(user)
                .type(type)
                .subjectId(subjectId)
                .subjectDescription(description)
                .createdAt(LocalDateTime.now())
                .build();
        activityRepository.save(activity);
    }

    public List<ActivityDto> getActivityForUserFeed(Long userId) {
        User user = userService.findUserById(userId);
        Set<Long> followingIds = user.getFollowing().stream().map(User::getId).collect(Collectors.toSet());
        followingIds.add(userId); // Include own activities

        return activityRepository.findActivitiesByFollowingUsers(followingIds)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private ActivityDto toDto(Activity activity) {
        return ActivityDto.builder()
                .id(activity.getId())
                .userId(activity.getUser().getId())
                .username(activity.getUser().getUsername())
                .type(activity.getType())
                .subjectId(activity.getSubjectId())
                .subjectDescription(activity.getSubjectDescription())
                .createdAt(activity.getCreatedAt())
                .build();
    }
}
