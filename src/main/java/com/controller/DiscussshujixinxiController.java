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

import com.entity.DiscussshujixinxiEntity;
import com.entity.view.DiscussshujixinxiView;
import com.entity.YonghuEntity;

import com.service.DiscussshujixinxiService;
import com.service.YonghuService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

import com.service.SensitivewordsService;
import com.entity.SensitivewordsEntity;


/**
 * 书籍信息评论
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-04 09:26:52
 */
@RestController
@RequestMapping("/discussshujixinxi")
public class DiscussshujixinxiController {
    @Autowired
    private DiscussshujixinxiService discussshujixinxiService;
    @Autowired
    private YonghuService yonghuService;



    @Autowired
    private SensitivewordsService sensitivewordsService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussshujixinxiEntity discussshujixinxi,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussshujixinxiEntity> ew = new EntityWrapper<DiscussshujixinxiEntity>();


        //查询结果
		PageUtils page = discussshujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussshujixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussshujixinxiEntity discussshujixinxi,
                @RequestParam(required = false) Double scorestart,
                @RequestParam(required = false) Double scoreend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussshujixinxiEntity> ew = new EntityWrapper<DiscussshujixinxiEntity>();
        if(scorestart!=null) ew.ge("score", scorestart);
        if(scoreend!=null) ew.le("score", scoreend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discussshujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussshujixinxi), params), params));
        
        // 动态更新用户头像和姓名
        List<?> list = page.getList();
        for(Object obj : list) {
            if(obj instanceof DiscussshujixinxiEntity) {
                DiscussshujixinxiEntity comment = (DiscussshujixinxiEntity) obj;
                if(comment.getUserid() != null) {
                    YonghuEntity yonghu = yonghuService.selectById(comment.getUserid());
                    if(yonghu != null) {
                        // 更新头像
                        if(yonghu.getTouxiang() != null && !yonghu.getTouxiang().isEmpty()) {
                            comment.setAvatarurl(yonghu.getTouxiang());
                        }
                        // 更新用户名为用户姓名
                        if(yonghu.getYonghuxingming() != null && !yonghu.getYonghuxingming().isEmpty()) {
                            comment.setNickname(yonghu.getYonghuxingming());
                        }
                        // 设置用户等级
                        comment.setDengji(yonghu.getDengji() != null ? yonghu.getDengji() : 1);
                    }
                }
            }
        }
        
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussshujixinxiEntity discussshujixinxi){
       	EntityWrapper<DiscussshujixinxiEntity> ew = new EntityWrapper<DiscussshujixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussshujixinxi, "discussshujixinxi"));
        return R.ok().put("data", discussshujixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussshujixinxiEntity discussshujixinxi){
        EntityWrapper< DiscussshujixinxiEntity> ew = new EntityWrapper< DiscussshujixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussshujixinxi, "discussshujixinxi"));
		DiscussshujixinxiView discussshujixinxiView =  discussshujixinxiService.selectView(ew);
		return R.ok("查询书籍信息评论成功").put("data", discussshujixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussshujixinxiEntity discussshujixinxi = discussshujixinxiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussshujixinxi,deSens);
        return R.ok().put("data", discussshujixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussshujixinxiEntity discussshujixinxi = discussshujixinxiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussshujixinxi,deSens);
        return R.ok().put("data", discussshujixinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussshujixinxiEntity discussshujixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussshujixinxi);
        discussshujixinxiService.insert(discussshujixinxi);
        return R.ok().put("data",discussshujixinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussshujixinxiEntity discussshujixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussshujixinxi);





        // 检查评论内容是否包含敏感词
        String content = discussshujixinxi.getContent();
        if (content != null && !content.isEmpty()) {
            // 检查是否包含 **（敏感词替换标记）
            if (content.contains("**")) {
                return R.error("评论内容包含敏感词，无法提交");
            }

            // 获取所有敏感词
            List<SensitivewordsEntity> sensitiveWordsList = sensitivewordsService.selectList(null);
            for (SensitivewordsEntity sensitiveword : sensitiveWordsList) {
                String word = sensitiveword.getContent();
                if (word != null && !word.isEmpty() && content.contains(word)) {
                    // 包含敏感词，拒绝保存
                    return R.error("评论内容包含敏感词，无法提交");
                }
            }
        }

        // 不包含敏感词，自动审核通过
        discussshujixinxi.setSfsh("是");

        // 获取用户ID
        Long userId = (Long) request.getSession().getAttribute("userId");
        discussshujixinxi.setUserid(userId);

        discussshujixinxiService.insert(discussshujixinxi);
        
        // 检查是否是今日首次书籍评论
        YonghuEntity user = yonghuService.selectById(userId);
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        boolean isFirstComment = !today.equals(user.getShujupinglunriqi());
        
        if (isFirstComment) {
            // 添加3点经验
            user.setShujupinglunriqi(today);
            int currentExp = user.getJingyan() + 3;
            user.setJingyan(currentExp);
            
            // 检查是否升级（等级数 * 10）
            int level = user.getDengji();
            int expNeeded = level * 10;
            if (currentExp >= expNeeded) {
                user.setDengji(level + 1);
            }
            
            yonghuService.updateById(user);
            return R.ok("评论成功！获得3点经验").put("data", discussshujixinxi.getId()).put("expReward", 3);
        }
        
        return R.ok().put("data", discussshujixinxi.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussshujixinxiEntity discussshujixinxi = discussshujixinxiService.selectOne(new EntityWrapper<DiscussshujixinxiEntity>().eq("", username));
        return R.ok().put("data", discussshujixinxi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussshujixinxiEntity discussshujixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussshujixinxi);
        //全部更新
        discussshujixinxiService.updateById(discussshujixinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussshujixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussshujixinxiEntity discussshujixinxi, HttpServletRequest request,String pre){
        EntityWrapper<DiscussshujixinxiEntity> ew = new EntityWrapper<DiscussshujixinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discussshujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussshujixinxi), params), params));
        return R.ok().put("data", page);
    }









}