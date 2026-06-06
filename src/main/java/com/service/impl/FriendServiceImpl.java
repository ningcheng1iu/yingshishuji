package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.dao.FriendDao;
import com.entity.FriendEntity;
import com.service.FriendService;

@Service("friendService")
public class FriendServiceImpl extends ServiceImpl<FriendDao, FriendEntity> implements FriendService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FriendEntity> page = this.selectPage(
                new Query<FriendEntity>(params).getPage(),
                new EntityWrapper<FriendEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public List<Map<String, Object>> getFriendList(Long userid) {
        return baseMapper.selectFriendList(userid);
    }

    @Override
    public List<Map<String, Object>> getFriendRequests(Long userid) {
        return baseMapper.selectFriendRequests(userid);
    }

    @Override
    public boolean addFriend(Long userid, Long friendid) {
        if (userid.equals(friendid)) {
            return false;
        }

        if (isFriend(userid, friendid)) {
            return false;
        }

        FriendEntity friend = new FriendEntity();
        friend.setUserid(userid);
        friend.setFriendid(friendid);
        friend.setStatus(0);
        friend.setAddtime(new java.util.Date());

        return this.insert(friend);
    }

    @Override
    public boolean handleFriendRequest(Long id, Integer status) {
        FriendEntity friend = this.selectById(id);
        if (friend != null) {
            friend.setStatus(status);
            if (status == 1) {
                friend.setPasstime(new java.util.Date());
                // 创建反向好友关系，让双方都成为好友
                FriendEntity reverseFriend = new FriendEntity();
                reverseFriend.setUserid(friend.getFriendid());
                reverseFriend.setFriendid(friend.getUserid());
                reverseFriend.setStatus(1);
                reverseFriend.setAddtime(new java.util.Date());
                reverseFriend.setPasstime(new java.util.Date());
                this.insert(reverseFriend);
            }
            return this.updateById(friend);
        }
        return false;
    }

    @Override
    public boolean deleteFriend(Long userid, Long friendid) {
        // 删除正向关系
        EntityWrapper<FriendEntity> wrapper1 = new EntityWrapper<>();
        wrapper1.eq("userid", userid).eq("friendid", friendid);
        this.delete(wrapper1);
        // 删除反向关系
        EntityWrapper<FriendEntity> wrapper2 = new EntityWrapper<>();
        wrapper2.eq("userid", friendid).eq("friendid", userid);
        return this.delete(wrapper2);
    }

    @Override
    public boolean isFriend(Long userid, Long friendid) {
        EntityWrapper<FriendEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("userid", userid).eq("friendid", friendid).eq("status", 1);
        return this.selectCount(wrapper) > 0;
    }

}