package com.dao;

import com.entity.FriendEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;

public interface FriendDao extends BaseMapper<FriendEntity> {

    List<Map<String, Object>> selectFriendList(@Param("userid") Long userid);

    List<Map<String, Object>> selectFriendRequests(@Param("userid") Long userid);

    int updateFriendStatus(@Param("id") Long id, @Param("status") Integer status);

}
