package com.controller;

import java.util.Arrays;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

import com.entity.FriendChatEntity;
import com.service.FriendChatService;
import com.utils.R;

/**
 * 好友聊天
 * 后端接口
 */
@RestController
@RequestMapping("friend/chat")
public class FriendChatController {
    @Autowired
    private FriendChatService friendChatService;

    /**
     * 获取聊天记录
     */
    @RequestMapping("/history")
    public R history(@RequestParam("friendid") Long friendid, HttpServletRequest request) {
        Long userid = (Long) request.getSession().getAttribute("userId");
        friendChatService.markAsRead(friendid, userid);
        return R.ok().put("data", friendChatService.getChatHistory(userid, friendid, 100));
    }

    /**
     * 发送消息
     */
    @RequestMapping("/send")
    public R send(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long friendid = Long.parseLong(params.get("friendid").toString());
        String content = params.get("content").toString();
        Integer type = params.containsKey("type") ? Integer.parseInt(params.get("type").toString()) : 1;
        Long userid = (Long) request.getSession().getAttribute("userId");
        boolean result = friendChatService.sendMessage(userid, friendid, content, type);
        if (result) {
            return R.ok("发送成功");
        } else {
            return R.error("发送失败");
        }
    }

    /**
     * 获取未读消息数量
     */
    @RequestMapping("/unread")
    public R unread(HttpServletRequest request) {
        Long userid = (Long) request.getSession().getAttribute("userId");
        return R.ok().put("data", friendChatService.getUnreadCount(userid));
    }

}