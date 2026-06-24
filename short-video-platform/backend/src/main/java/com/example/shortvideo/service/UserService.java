package com.example.shortvideo.service;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.dto.ProfileUpdateRequest;
import com.example.shortvideo.vo.UserProfileVO;
import com.example.shortvideo.entity.User;

import java.util.List;

public interface UserService {
    void updateProfile(ProfileUpdateRequest request);
    UserProfileVO profile(Long userId);
    List<UserProfileVO> followList(Long userId);
    PageResult<User> adminPage(String keyword, Integer pageNum, Integer pageSize);
    void updateStatus(Long userId, Integer status);
}
