package com.example.shortvideo.service.impl;

import com.example.shortvideo.common.PageResult;
import com.example.shortvideo.context.UserContext;
import com.example.shortvideo.dto.ProfileUpdateRequest;
import com.example.shortvideo.entity.User;
import com.example.shortvideo.exception.BusinessException;
import com.example.shortvideo.mapper.UserMapper;
import com.example.shortvideo.service.UserService;
import com.example.shortvideo.vo.UserProfileVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public void updateProfile(ProfileUpdateRequest request) {
        User user = new User();
        user.setId(UserContext.getUserId());
        user.setNickname(request.getNickname());
        user.setSignature(request.getSignature());
        user.setAvatar(request.getAvatar());
        user.setUpdatedAt(LocalDateTime.now());
        if (userMapper.updateProfile(user) <= 0) {
            throw new BusinessException("更新失败");
        }
    }

    @Override
    public UserProfileVO profile(Long userId) {
        return userMapper.selectProfile(userId, UserContext.getUserId());
    }

    @Override
    public List<UserProfileVO> followList(Long userId) {
        return userMapper.selectFollowedUsers(userId);
    }

    @Override
    public PageResult<User> adminPage(String keyword, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<User> list = userMapper.adminPage(keyword, offset, pageSize);
        return new PageResult<>(userMapper.adminCount(keyword), list);
    }

    @Override
    public void updateStatus(Long userId, Integer status) {
        if (userMapper.updateStatus(userId, status) <= 0) {
            throw new BusinessException("状态更新失败");
        }
    }
}
