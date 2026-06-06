package com.dao;

import com.entity.FriendChatEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;

public interface FriendChatDao extends BaseMapper<FriendChatEntity> {

    List<Map<String, Object>> selectChatHistory(@Param("userid1") Long userid1, @Param("userid2") Long userid2, @Param("limit") Integer limit);

    int updateReadStatus(@Param("senduserid") Long senduserid, @Param("receiveuserid") Long receiveuserid);

    List<Map<String, Object>> selectUnreadCount(@Param("userid") Long userid);

}
