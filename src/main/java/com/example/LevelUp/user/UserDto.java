package com.example.LevelUp.user;

import lombok.Builder;
import lombok.Data;
import java.util.Set;

@Data
@Builder
public class UserDto {
    private Long id;
    private String username;
    private String email;
    private int followerCount;
    private int followingCount;
}