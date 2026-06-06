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

import com.entity.FriendEntity;
import com.service.FriendService;
import com.utils.R;
import com.ws.WebSocketManager;

/**
 * 好友关系
 * 后端接口
 */
@RestController
@RequestMapping("friend")
public class FriendController {
    @Autowired
    private FriendService friendService;

    /**
     * 获取好友列表
     */
    @RequestMapping("/list")
    public R list(HttpServletRequest request) {
        Long userid = (Long) request.getSession().getAttribute("userId");
        return R.ok().put("data", friendService.getFriendList(userid));
    }

    /**
     * 获取好友请求列表
     */
    @RequestMapping("/requests")
    public R requests(HttpServletRequest request) {
        Long userid = (Long) request.getSession().getAttribute("userId");
        return R.ok().put("data", friendService.getFriendRequests(userid));
    }

    /**
     * 添加好友
     */
    @RequestMapping("/add")
    public R add(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long friendid = Long.parseLong(params.get("friendid").toString());
        Long userid = (Long) request.getSession().getAttribute("userId");
        boolean result = friendService.addFriend(userid, friendid);
        if (result) {
            return R.ok("发送好友请求成功");
        } else {
            return R.error("添加好友失败");
        }
    }

    /**
     * 处理好友请求
     */
    @RequestMapping("/handle")
    public R handle(@RequestBody Map<String, Object> params) {
        Long id = Long.parseLong(params.get("id").toString());
        Integer status = Integer.parseInt(params.get("status").toString());
        boolean result = friendService.handleFriendRequest(id, status);
        if (result) {
            return R.ok(status == 1 ? "通过好友请求成功" : "拒绝好友请求成功");
        } else {
            return R.error("操作失败");
        }
    }

    /**
     * 删除好友
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long friendid = Long.parseLong(params.get("friendid").toString());
        Long userid = (Long) request.getSession().getAttribute("userId");
        boolean result = friendService.deleteFriend(userid, friendid);
        if (result) {
            return R.ok("删除好友成功");
        } else {
            return R.error("删除好友失败");
        }
    }

    /**
     * 获取在线用户列表
     */
    @RequestMapping("/online")
    public R getOnlineUsers() {
        return R.ok().put("data", WebSocketManager.GeneralWebSocket.getOnlineUserIds());
    }

    /**
     * 检查是否为好友关系
     */
    @RequestMapping("/checkFriend")
    public R checkFriend(@RequestParam Long friendUserId, HttpServletRequest request) {
        Long userid = (Long) request.getSession().getAttribute("userId");
        boolean isFriend = friendService.isFriend(userid, friendUserId);
        return R.ok().put("data", new java.util.HashMap<String, Object>() {{
            put("isFriend", isFriend);
        }});
    }

}