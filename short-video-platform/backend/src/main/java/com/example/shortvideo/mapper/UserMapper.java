package com.example.shortvideo.mapper;

import com.example.shortvideo.entity.User;
import com.example.shortvideo.vo.UserProfileVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    User selectById(Long id);
    User selectByUsername(String username);
    List<String> selectRoleCodesByUserId(Long userId);
    int insert(User user);
    int insertUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);
    int updateProfile(User user);
    List<User> adminPage(@Param("keyword") String keyword, @Param("offset") Integer offset, @Param("size") Integer size);
    Long adminCount(@Param("keyword") String keyword);
    int updateStatus(@Param("userId") Long userId, @Param("status") Integer status);
    UserProfileVO selectProfile(@Param("userId") Long userId, @Param("viewerId") Long viewerId);
    List<UserProfileVO> selectFollowedUsers(Long userId);
}
