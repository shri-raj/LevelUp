package com.example.LevelUp.activity;

import com.example.LevelUp.user.User;
import com.example.LevelUp.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;
    private final UserRepository userRepository;

    @GetMapping("/feed")
    public ResponseEntity<List<ActivityDto>> getUserActivityFeed(@AuthenticationPrincipal UserDetails currentUserDetails) {
        User currentUser = userRepository.findByUsername(currentUserDetails.getUsername()).get();
        return ResponseEntity.ok(activityService.getActivityForUserFeed(currentUser.getId()));
    }
}