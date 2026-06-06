package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.FriendChatEntity;
import java.util.List;
import java.util.Map;

public interface FriendChatService extends IService<FriendChatEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<Map<String, Object>> getChatHistory(Long userid1, Long userid2, Integer limit);

    boolean sendMessage(Long senduserid, Long receiveuserid, String content, Integer type);

    void markAsRead(Long senduserid, Long receiveuserid);

    List<Map<String, Object>> getUnreadCount(Long userid);

}