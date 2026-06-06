package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.FriendEntity;
import java.util.List;
import java.util.Map;

public interface FriendService extends IService<FriendEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<Map<String, Object>> getFriendList(Long userid);

    List<Map<String, Object>> getFriendRequests(Long userid);

    boolean addFriend(Long userid, Long friendid);

    boolean handleFriendRequest(Long id, Integer status);

    boolean deleteFriend(Long userid, Long friendid);

    boolean isFriend(Long userid, Long friendid);

}