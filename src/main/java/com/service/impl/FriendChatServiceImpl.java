package com.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.dao.FriendChatDao;
import com.dao.FriendDao;
import com.entity.FriendChatEntity;
import com.entity.FriendEntity;
import com.service.FriendChatService;
import com.ws.WebSocketManager;

@Service("friendChatService")
public class FriendChatServiceImpl extends ServiceImpl<FriendChatDao, FriendChatEntity> implements FriendChatService {
    
    @Autowired
    private FriendDao friendDao;

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FriendChatEntity> page = this.selectPage(
                new Query<FriendChatEntity>(params).getPage(),
                new EntityWrapper<FriendChatEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public List<Map<String, Object>> getChatHistory(Long userid1, Long userid2, Integer limit) {
        return baseMapper.selectChatHistory(userid1, userid2, limit);
    }

    @Override
    public boolean sendMessage(Long senduserid, Long receiveuserid, String content, Integer type) {
        // 尝试从好友关系表中查找正确的接收者ID
        // 先假设 receiveuserid 是好友关系表的主键ID，尝试获取真实的好友用户ID
        Long actualReceiveUserId = findActualFriendUserId(senduserid, receiveuserid);
        
        // 如果找到正确的好友用户ID，则使用它；否则使用原始传入的ID
        if (actualReceiveUserId != null) {
            receiveuserid = actualReceiveUserId;
        }
        
        FriendChatEntity chat = new FriendChatEntity();
        chat.setSenduserid(senduserid);
        chat.setReceiveuserid(receiveuserid);
        chat.setContent(content);
        chat.setType(type != null ? type : 1);
        chat.setIsread(0);
        chat.setAddtime(new java.util.Date());

        boolean result = this.insert(chat);
        
        // 消息插入成功后，通过 WebSocket 推送给接收方
        if (result) {
            JSONObject message = new JSONObject();
            message.put("type", "friend_message");
            message.put("senduserid", senduserid);
            message.put("receiveuserid", receiveuserid);
            message.put("content", content);
            message.put("msgType", type != null ? type : 1);
            message.put("addtime", chat.getAddtime());
            
            WebSocketManager.GeneralWebSocket.sendMessage(
                message.toJSONString(), 
                senduserid.toString(), 
                receiveuserid.toString()
            );
        }
        
        return result;
    }
    
    /**
     * 根据好友关系表的主键ID或用户ID查找真实的好友用户ID
     * @param senduserid 发送者用户ID
     * @param friendRelationId 可能是好友关系表主键ID或好友用户ID
     * @return 真实的好友用户ID，如果未找到则返回null
     */
    private Long findActualFriendUserId(Long senduserid, Long friendRelationId) {
        // 先尝试根据用户ID查找（检查是否是双向好友关系）
        // 这是前端传入的主要场景：传入的是真实好友用户ID
        EntityWrapper<FriendEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("userid", senduserid).eq("friendid", friendRelationId).eq("status", 1);
        List<FriendEntity> list = friendDao.selectList(wrapper);
        if (!list.isEmpty()) {
            return list.get(0).getFriendid();
        }
        
        // 如果上面没找到，再尝试根据好友关系表主键ID查找
        FriendEntity friend = friendDao.selectById(friendRelationId);
        if (friend != null && senduserid.equals(friend.getUserid())) {
            // 找到了对应的好友关系，返回真实的好友用户ID
            return friend.getFriendid();
        }
        
        return null;
    }

    @Override
    public void markAsRead(Long senduserid, Long receiveuserid) {
        baseMapper.updateReadStatus(senduserid, receiveuserid);
    }

    @Override
    public List<Map<String, Object>> getUnreadCount(Long userid) {
        return baseMapper.selectUnreadCount(userid);
    }

}