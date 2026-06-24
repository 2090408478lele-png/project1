package com.example.shortvideo.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InteractionMapper {
    Integer existLike(@Param("videoId") Long videoId, @Param("userId") Long userId);
    int insertLike(@Param("videoId") Long videoId, @Param("userId") Long userId);
    int deleteLike(@Param("videoId") Long videoId, @Param("userId") Long userId);
    Integer existFavorite(@Param("videoId") Long videoId, @Param("userId") Long userId);
    int insertFavorite(@Param("videoId") Long videoId, @Param("userId") Long userId);
    int deleteFavorite(@Param("videoId") Long videoId, @Param("userId") Long userId);
    Integer existFollow(@Param("userId") Long userId, @Param("followUserId") Long followUserId);
    int insertFollow(@Param("userId") Long userId, @Param("followUserId") Long followUserId);
    int deleteFollow(@Param("userId") Long userId, @Param("followUserId") Long followUserId);
    List<Long> selectFollowUserIds(Long userId);
    Long countFollow(Long userId);
    Long countFans(Long userId);
}
