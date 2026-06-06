package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import com.service.*;
import com.entity.*;
import com.entity.view.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ForumEntity;
import com.entity.view.ForumView;
import com.entity.YonghuEntity;

import com.service.ForumService;
import com.service.YonghuService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 论坛
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-04 09:26:51
 */
@RestController
@RequestMapping("/forum")
public class ForumController {
    @Autowired
    private ForumService forumService;
    @Autowired
    private YonghuService yonghuService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ForumEntity forum,
		HttpServletRequest request){
        if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
            forum.setUserid((Long)request.getSession().getAttribute("userId"));
        }
        //设置查询条件
        EntityWrapper<ForumEntity> ew = new EntityWrapper<ForumEntity>();


        //查询结果
		PageUtils page = forumService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, forum), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ForumEntity forum,
                @RequestParam(required = false) Double delflagstart,
                @RequestParam(required = false) Double delflagend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date toptimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date toptimeend,
                @RequestParam(required = false) Double isanonstart,
                @RequestParam(required = false) Double isanonend,
		HttpServletRequest request){
    	if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    		forum.setUserid((Long)request.getSession().getAttribute("userId"));
    	}
        //设置查询条件
        EntityWrapper<ForumEntity> ew = new EntityWrapper<ForumEntity>();
        if(delflagstart!=null) ew.ge("delflag", delflagstart);
        if(delflagend!=null) ew.le("delflag", delflagend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);
        if(toptimestart!=null) ew.ge("toptime", toptimestart);
        if(toptimeend!=null) ew.le("toptime", toptimeend);
        if(isanonstart!=null) ew.ge("isanon", isanonstart);
        if(isanonend!=null) ew.le("isanon", isanonend);

        //查询结果
		PageUtils page = forumService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, forum), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @IgnoreAuth
    @RequestMapping("/flist")
    public R flist(@RequestParam Map<String, Object> params,ForumEntity forum, HttpServletRequest request){
        EntityWrapper<ForumEntity> ew = new EntityWrapper<ForumEntity>();
    	PageUtils page = forumService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, forum), params), params));
        return R.ok().put("data", page);
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ForumEntity forum){
        EntityWrapper< ForumEntity> ew = new EntityWrapper< ForumEntity>();
 		ew.allEq(MPUtil.allEQMapPre( forum, "forum"));
		ForumView forumView =  forumService.selectView(ew);
		return R.ok("查询论坛成功").put("data", forumView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ForumEntity forum = forumService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(forum,deSens);
        return R.ok().put("data", forum);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ForumEntity forum = forumService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(forum,deSens);
        return R.ok().put("data", forum);
    }

	/**
     * 论坛详情
     */
	@IgnoreAuth
    @RequestMapping("/list/{id}")
    public R list(@PathVariable("id") String id){
        ForumEntity forum = forumService.selectById(id);

        getChilds(forum);
        return R.ok().put("data", forum);
    }

    /**
	*  获取子节点并更新用户头像和姓名
	*/
	private ForumEntity getChilds(ForumEntity forum) {
		List<ForumEntity> childs = new ArrayList<ForumEntity>();
		childs = forumService.selectList(new EntityWrapper<ForumEntity>().eq("parentid", forum.getId()));
		if(childs == null || childs.size()==0) {
			return null;
		}
		forum.setChilds(childs);
		for(ForumEntity forumEntity : childs) {
			// 动态获取用户最新头像和姓名
			if(forumEntity.getUserid() != null) {
				YonghuEntity yonghu = yonghuService.selectById(forumEntity.getUserid());
				if(yonghu != null) {
					// 更新头像
					if(yonghu.getTouxiang() != null && !yonghu.getTouxiang().isEmpty()) {
						forumEntity.setAvatarurl(yonghu.getTouxiang());
					}
					// 更新用户名为用户姓名
					if(yonghu.getYonghuxingming() != null && !yonghu.getYonghuxingming().isEmpty()) {
						forumEntity.setUsername(yonghu.getYonghuxingming());
					}
					// 设置用户等级
					forumEntity.setDengji(yonghu.getDengji() != null ? yonghu.getDengji() : 1);
				}
			}
			getChilds(forumEntity);
		}
		return forum;
	}



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ForumEntity forum, HttpServletRequest request){
        //ValidatorUtils.validateEntity(forum);
        if(forum.getUserid()==null){
            forum.setUserid((Long) request.getSession().getAttribute("userId"));
        }
        forumService.insert(forum);
        return R.ok().put("data",forum.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ForumEntity forum, HttpServletRequest request){
        //ValidatorUtils.validateEntity(forum);
    	Long userId = (Long)request.getSession().getAttribute("userId");
        forum.setUserid(userId);
        forumService.insert(forum);
        
        // 检查是否是今日首次论坛评论
        YonghuEntity user = yonghuService.selectById(userId);
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        boolean isFirstComment = !today.equals(user.getLuntanpinglunriqi());
        
        if (isFirstComment) {
            // 添加3点经验
            user.setLuntanpinglunriqi(today);
            int currentExp = user.getJingyan() + 3;
            user.setJingyan(currentExp);
            
            // 检查是否升级（等级数 * 10）
            int level = user.getDengji();
            int expNeeded = level * 10;
            if (currentExp >= expNeeded) {
                user.setDengji(level + 1);
            }
            
            yonghuService.updateById(user);
            return R.ok("评论成功！获得3点经验").put("data", forum.getId()).put("expReward", 3);
        }
        
        return R.ok().put("data", forum.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ForumEntity forum, HttpServletRequest request){
        //ValidatorUtils.validateEntity(forum);
        //全部更新
        forumService.updateById(forum);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        forumService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}