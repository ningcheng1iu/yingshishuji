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
import com.utils.UserBasedCollaborativeFiltering;
import com.algorithm.recommend.RecommendAlgorithmFactory;

import com.entity.ShujixinxiEntity;
import com.entity.view.ShujixinxiView;

import com.service.ShujixinxiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 书籍信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-04 09:26:51
 */
@RestController
@RequestMapping("/shujixinxi")
public class ShujixinxiController {
    @Autowired
    private ShujixinxiService shujixinxiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShujixinxiEntity shujixinxi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			shujixinxi.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();


        //查询结果
		PageUtils page = shujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujixinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShujixinxiEntity shujixinxi,
                @RequestParam(required = false) Double yeshustart,
                @RequestParam(required = false) Double yeshuend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimeend,
                @RequestParam(required = false) Double clicknumstart,
                @RequestParam(required = false) Double clicknumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double totalscorestart,
                @RequestParam(required = false) Double totalscoreend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        if(yeshustart!=null) ew.ge("yeshu", yeshustart);
        if(yeshuend!=null) ew.le("yeshu", yeshuend);
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(clicktimestart!=null) ew.ge("clicktime", clicktimestart);
        if(clicktimeend!=null) ew.le("clicktime", clicktimeend);
        if(clicknumstart!=null) ew.ge("clicknum", clicknumstart);
        if(clicknumend!=null) ew.le("clicknum", clicknumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(totalscorestart!=null) ew.ge("totalscore", totalscorestart);
        if(totalscoreend!=null) ew.le("totalscore", totalscoreend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
		if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

			if(params.get("orShujimingcheng") != null && !params.get("orShujimingcheng").toString().isEmpty()) {
				ew.andNew().like("shujimingcheng", params.get("orShujimingcheng").toString().replace("%", "")).or().like("zuozhe", params.get("orZuozhe").toString().replace("%", ""));
			} else if(params.get("shujimingcheng") != null && !params.get("shujimingcheng").toString().isEmpty()) {
				ew.like("shujimingcheng", params.get("shujimingcheng").toString().replace("%", ""));
			} else if(params.get("zuozhe") != null && !params.get("zuozhe").toString().isEmpty()) {
				ew.like("zuozhe", params.get("zuozhe").toString().replace("%", ""));
			} else if(params.get("guojia") != null && !params.get("guojia").toString().isEmpty()) {
				ew.like("guojia", params.get("guojia").toString().replace("%", ""));
			}

			// 处理 ids 参数（用于查询指定ID的书籍）
		if(params.get("ids") != null && !params.get("ids").toString().isEmpty()) {
			String[] ids = params.get("ids").toString().split(",");
			List<Long> idList = new ArrayList<>();
			for(String id : ids) {
				if(StringUtils.isNotBlank(id)) {
					idList.add(Long.parseLong(id.trim()));
				}
			}
			if(!idList.isEmpty()) {
				ew.in("id", idList);
			}
		}

        //查询结果
		PageUtils page = shujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShujixinxiEntity shujixinxi){
       	EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shujixinxi, "shujixinxi"));
        return R.ok().put("data", shujixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShujixinxiEntity shujixinxi){
        EntityWrapper< ShujixinxiEntity> ew = new EntityWrapper< ShujixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shujixinxi, "shujixinxi"));
		ShujixinxiView shujixinxiView =  shujixinxiService.selectView(ew);
		return R.ok("查询书籍信息成功").put("data", shujixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShujixinxiEntity shujixinxi = shujixinxiService.selectById(id);
        if(null==shujixinxi.getClicknum()){
            shujixinxi.setClicknum(0);
        }
		shujixinxi.setClicknum(shujixinxi.getClicknum()+1);
		shujixinxiService.updateById(shujixinxi);
        shujixinxi = shujixinxiService.selectView(new EntityWrapper<ShujixinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shujixinxi,deSens);
        return R.ok().put("data", shujixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShujixinxiEntity shujixinxi = shujixinxiService.selectById(id);
        if(null==shujixinxi.getClicknum()){
            shujixinxi.setClicknum(0);
        }
		shujixinxi.setClicknum(shujixinxi.getClicknum()+1);
		shujixinxiService.updateById(shujixinxi);
        shujixinxi = shujixinxiService.selectView(new EntityWrapper<ShujixinxiEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shujixinxi,deSens);
        return R.ok().put("data", shujixinxi);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    @Transactional
    public R vote(@PathVariable("id") String id, String type, HttpServletRequest request){
        ShujixinxiEntity shujixinxi = shujixinxiService.selectById(id);
        
        // 获取用户ID
        Long userId = null;
        if(request.getSession().getAttribute("userId") != null) {
            userId = (Long)request.getSession().getAttribute("userId");
        }
        if(userId == null && request.getHeader("userId") != null) {
            try {
                userId = Long.parseLong(request.getHeader("userId"));
            } catch (NumberFormatException e) {
                // ignore
            }
        }
        
        // 判断是赞还是踩
        String storeupType = "21"; // 默认赞
        if(!type.equals("1")) {
            storeupType = "22"; // 踩
        }
        
        // 检查是否已存在该用户的点赞/踩记录
        StoreupEntity existingStoreup = storeupService.selectOne(new EntityWrapper<StoreupEntity>()
            .eq("userid", userId)
            .eq("refid", id)
            .eq("tablename", "shujixinxi")
            .eq("type", storeupType));
        
        if(existingStoreup != null) {
            // 如果已存在，则取消点赞/踩
            if(type.equals("1")) {
                shujixinxi.setThumbsupnum(shujixinxi.getThumbsupnum() - 1);
            } else {
                shujixinxi.setCrazilynum(shujixinxi.getCrazilynum() - 1);
            }
            storeupService.deleteById(existingStoreup.getId());
        } else {
            // 如果不存在，则添加点赞/踩
            if(type.equals("1")) {
                shujixinxi.setThumbsupnum(shujixinxi.getThumbsupnum() + 1);
            } else {
                shujixinxi.setCrazilynum(shujixinxi.getCrazilynum() + 1);
            }
            
            // 记录到收藏表
            StoreupEntity storeup = new StoreupEntity();
            storeup.setUserid(userId);
            storeup.setRefid(Long.parseLong(id));
            storeup.setTablename("shujixinxi");
            storeup.setType(storeupType);
            storeup.setName(shujixinxi.getShujimingcheng());
            storeup.setPicture(shujixinxi.getTushutupian());
            storeupService.insert(storeup);
        }
        
        shujixinxiService.updateById(shujixinxi);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShujixinxiEntity shujixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shujixinxi);
        shujixinxiService.insert(shujixinxi);
        return R.ok().put("data",shujixinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShujixinxiEntity shujixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shujixinxi);
        shujixinxiService.insert(shujixinxi);
        return R.ok().put("data",shujixinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShujixinxiEntity shujixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shujixinxi);
        //全部更新
        shujixinxiService.updateById(shujixinxi);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ShujixinxiEntity> list = new ArrayList<ShujixinxiEntity>();
        for(Long id : ids) {
            ShujixinxiEntity shujixinxi = shujixinxiService.selectById(id);
            shujixinxi.setSfsh(sfsh);
            shujixinxi.setShhf(shhf);
            list.add(shujixinxi);
        }
        shujixinxiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shujixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,ShujixinxiEntity shujixinxi, HttpServletRequest request,String pre){
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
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
		params.put("sort", "clicknum");
        params.put("order", "desc");

		PageUtils page = shujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujixinxi), params), params));
        return R.ok().put("data", page);
    }



    /**
     * 协同算法（基于用户的协同算法：购买、收藏、关注）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,ShujixinxiEntity shujixinxi, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        Integer limit = params.get("limit") == null ? 10 : Integer.parseInt(params.get("limit").toString());
        //用户行为数据
        List<RecommendAlgorithmFactory.UserBehavior> userBehaviors = new ArrayList<>();
        // 查询收藏/关注数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 1 ).eq("tablename", "shujixinxi")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));
        // 查询点赞数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 21).eq("tablename", "shujixinxi")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));
        // 根据物品推荐用户
        List<Long> recommendations = new ArrayList<>();
        // 用协 算法推荐物品id
        RecommendAlgorithmFactory.UserItemMatrixRecommender recommender = RecommendAlgorithmFactory.buildUserItemMatrix(userBehaviors);
        // 输出矩阵
        recommender.printCollectionMatrix();
        // 输出相似度矩阵
        recommender.printSimilarityMatrix();
        // 输出指定用户的余弦相似度详情
        recommender.printDetailedCosineSimilarity(Long.parseLong(userId));
        // 获取推荐结果（带得分）
        List<Map<String, Object>> itemIds = recommender.recommendItemsWithDetails(Long.parseLong(userId), limit);
        recommendations = recommender.recommendItems(Long.parseLong(userId), limit);
        // 输出推荐结果
        System.out.println("Recommendations for " + userId + ":");
        recommendations.forEach(recommendation -> System.out.println(recommendation));
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();

        if(recommendations!=null && recommendations.size()>0) {
            ew.in("id", recommendations);
            ew.last("order by FIELD(id, "+String.join(",", recommendations.stream().map(String::valueOf).collect(Collectors.toList()))+")");
        }
        // 根据协同结果查询结果并返回
        PageUtils page = shujixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujixinxi), params), params));
        List<ShujixinxiEntity> pageList = (List<ShujixinxiEntity>)page.getList();
        if(recommendations!=null && recommendations.size()>0 && pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new EntityWrapper<ShujixinxiEntity>();
            ew.notIn("id", recommendations);
            ew.orderBy("id", false);
            ew.last("limit "+toAddNum);
            pageList.addAll(shujixinxiService.selectList(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);
        return R.ok().put("data", page);
    }



    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @RequestParam(required = false) String conditionColumn, @RequestParam(required = false) String conditionValue, @RequestParam(required = false, defaultValue = "总和") String func, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_shujixinxi_" + xColumnName + "_" + yColumnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        //构建查询统计条件
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("method", func);
        params.put("order", request.getParameter("order"));
        params.put("orderType", request.getParameter("orderType"));
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        if(StringUtils.isNotBlank(conditionColumn)&&StringUtils.isNotBlank(conditionValue))
        {
            String[] conditionColumns = conditionColumn.split(";");
            String[] conditionValues = conditionValue.split(";");

            for (int i = 0; i < conditionColumns.length; i++) {
                String column = conditionColumns[i];
                String value = conditionValues[i];

                // 处理范围查询：如果列名包含逗号，表示是范围查询
                if (column.contains(",")) {
                    String[] rangeColumns = column.split(",");
                    String[] rangeValues = value.split(",");

                    if (rangeColumns.length == 2 && rangeValues.length == 2) {
                        // 第一个列名使用 >= 条件
                        ew.ge(rangeColumns[0], rangeValues[0]);
                        // 第二个列名使用 <= 条件
                        ew.le(rangeColumns[1], rangeValues[1]);
                    }
                } else {
                    // 普通等值查询
                    ew.eq(column, value);
                }
            }
        }
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        //获取结果
        List<Map<String, Object>> result = shujixinxiService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, @RequestParam(required = false) String conditionColumn, @RequestParam(required = false) String conditionValue, HttpServletRequest request)  throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_shujixinxi_" + xColumnName + "_" + String.join("_", yColumnNameMul.split(",")) + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("order", request.getParameter("order"));
        params.put("orderType", request.getParameter("orderType"));
        //构建查询统计条件
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        if(StringUtils.isNotBlank(conditionColumn)&&StringUtils.isNotBlank(conditionValue))
        {
            String[] conditionColumns = conditionColumn.split(";");
            String[] conditionValues = conditionValue.split(";");

            for (int i = 0; i < conditionColumns.length; i++) {
                String column = conditionColumns[i];
                String value = conditionValues[i];

                // 处理范围查询：如果列名包含逗号，表示是范围查询
                if (column.contains(",")) {
                    String[] rangeColumns = column.split(",");
                    String[] rangeValues = value.split(",");

                    if (rangeColumns.length == 2 && rangeValues.length == 2) {
                        // 第一个列名使用 >= 条件
                        ew.ge(rangeColumns[0], rangeValues[0]);
                        // 第二个列名使用 <= 条件
                        ew.le(rangeColumns[1], rangeValues[1]);
                    }
                } else {
                    // 普通等值查询
                    ew.eq(column, value);
                }
            }
        }
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = shujixinxiService.selectValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public R valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType, @RequestParam(required = false) String conditionColumn, @RequestParam(required = false) String conditionValue, @RequestParam(required = false, defaultValue = "总和") String func, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_shujixinxi_" + xColumnName + "_" + yColumnName + "_"+timeStatType+".json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        params.put("method", func);
        //构建查询统计条件
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        String order = request.getParameter("order");
        if (StringUtils.isNotBlank(order)) {
            String orderType = request.getParameter("orderType");
            if (null != orderType) {
                ew.orderBy(true, orderType.equals("x") ? xColumnName : yColumnName, order.equals("desc"));
            }
        }
        if(StringUtils.isNotBlank(conditionColumn)&&StringUtils.isNotBlank(conditionValue))
        {
            String[] conditionColumns = conditionColumn.split(";");
            String[] conditionValues = conditionValue.split(";");

            for (int i = 0; i < conditionColumns.length; i++) {
                String column = conditionColumns[i];
                String value = conditionValues[i];

                // 处理范围查询：如果列名包含逗号，表示是范围查询
                if (column.contains(",")) {
                    String[] rangeColumns = column.split(",");
                    String[] rangeValues = value.split(",");

                    if (rangeColumns.length == 2 && rangeValues.length == 2) {
                        // 第一个列名使用 >= 条件
                        ew.ge(rangeColumns[0], rangeValues[0]);
                        // 第二个列名使用 <= 条件
                        ew.le(rangeColumns[1], rangeValues[1]);
                    }
                } else {
                    // 普通等值查询
                    ew.eq(column, value);
                }
            }
        }
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = shujixinxiService.selectTimeStatValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public R valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType, @RequestParam String yColumnNameMul, @RequestParam(required = false) String conditionColumn, @RequestParam(required = false) String conditionValue, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_shujixinxi_" + xColumnName + "_" + String.join("_", yColumnNameMul.split(",")) + ".json");
        if (java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        //构建查询统计条件
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        String order = request.getParameter("order");
        if (StringUtils.isNotBlank(order)) {
            String orderType = request.getParameter("orderType");
            if (null != orderType) {
                ew.orderBy(true, orderType.equals("x") ? Arrays.asList(xColumnName) : Arrays.asList(yColumnNames), order.equals("desc"));
            }
        }
        if(StringUtils.isNotBlank(conditionColumn)&&StringUtils.isNotBlank(conditionValue))
        {
            String[] conditionColumns = conditionColumn.split(";");
            String[] conditionValues = conditionValue.split(";");

            for (int i = 0; i < conditionColumns.length; i++) {
                String column = conditionColumns[i];
                String value = conditionValues[i];

                // 处理范围查询：如果列名包含逗号，表示是范围查询
                if (column.contains(",")) {
                    String[] rangeColumns = column.split(",");
                    String[] rangeValues = value.split(",");

                    if (rangeColumns.length == 2 && rangeValues.length == 2) {
                        // 第一个列名使用 >= 条件
                        ew.ge(rangeColumns[0], rangeValues[0]);
                        // 第二个列名使用 <= 条件
                        ew.le(rangeColumns[1], rangeValues[1]);
                    }
                } else {
                    // 普通等值查询
                    ew.eq(column, value);
                }
            }
        }
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = shujixinxiService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    public R group(@PathVariable("columnName") String columnName, @RequestParam(required = false) String conditionColumn, @RequestParam(required = false) String conditionValue, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("group_shujixinxi_" + columnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)){
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        //构建查询统计条件
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        if(StringUtils.isNotBlank(conditionColumn)&&StringUtils.isNotBlank(conditionValue))
        {
            String[] conditionColumns = conditionColumn.split(";");
            String[] conditionValues = conditionValue.split(";");

            for (int i = 0; i < conditionColumns.length; i++) {
                String column = conditionColumns[i];
                String value = conditionValues[i];

                // 处理范围查询：如果列名包含逗号，表示是范围查询
                if (column.contains(",")) {
                    String[] rangeColumns = column.split(",");
                    String[] rangeValues = value.split(",");

                    if (rangeColumns.length == 2 && rangeValues.length == 2) {
                        // 第一个列名使用 >= 条件
                        ew.ge(rangeColumns[0], rangeValues[0]);
                        // 第二个列名使用 <= 条件
                        ew.le(rangeColumns[1], rangeValues[1]);
                    }
                } else {
                    // 普通等值查询
                    ew.eq(column, value);
                }
            }
        }
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghuzhanghao", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = shujixinxiService.selectGroup(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }




    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,ShujixinxiEntity shujixinxi, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("yonghu")) {
            shujixinxi.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
        int count = shujixinxiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shujixinxi), params), params));
        return R.ok().put("data", count);
    }

    /**
     * 基于物品协同过滤推荐相似书籍（猜你喜欢）
     */
    @IgnoreAuth
    @RequestMapping("/recommendSimilar")
    public R recommendSimilar(@RequestParam Long bookId, @RequestParam(defaultValue = "4") Integer limit) {
        // 用户行为数据
        List<RecommendAlgorithmFactory.UserBehavior> userBehaviors = new ArrayList<>();
        
        // 查询收藏数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 1).eq("tablename", "shujixinxi")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));
        
        // 查询点赞数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 21).eq("tablename", "shujixinxi")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));

        // 构建物品-用户矩阵
        Map<Long, Map<Long, Double>> itemUserMatrix = new HashMap<>();
        for (RecommendAlgorithmFactory.UserBehavior behavior : userBehaviors) {
            itemUserMatrix
                .computeIfAbsent(behavior.getItemId(), k -> new HashMap<>())
                .put(behavior.getUserId(), behavior.getScore() != null ? behavior.getScore() : 1.0);
        }
        
        // 计算物品相似度并推荐相似书籍
        List<Long> recommendations = recommendSimilarItems(itemUserMatrix, bookId, limit);
        
        // 查询推荐书籍详情
        List<ShujixinxiView> resultList = new ArrayList<>();
        if(recommendations != null && recommendations.size() > 0) {
            EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
            ew.in("id", recommendations);
            ew.eq("sfsh", "是");
            ew.last("order by FIELD(id, " + String.join(",", recommendations.stream().map(String::valueOf).collect(Collectors.toList())) + ")");
            resultList = shujixinxiService.selectListView(ew);
        }
        
        // 如果没有推荐结果，返回热门书籍作为备选
        if(resultList == null || resultList.isEmpty()) {
            EntityWrapper<ShujixinxiEntity> ew = new EntityWrapper<ShujixinxiEntity>();
            ew.ne("id", bookId);
            ew.eq("sfsh", "是");
            ew.orderBy("clicknum", false);
            ew.last("limit " + limit);
            resultList = shujixinxiService.selectListView(ew);
        }
        
        return R.ok().put("data", resultList);
    }
    
    /**
     * 根据物品相似度推荐相似书籍
     */
    private List<Long> recommendSimilarItems(Map<Long, Map<Long, Double>> itemUserMatrix, Long targetItemId, int limit) {
        if (!itemUserMatrix.containsKey(targetItemId)) {
            return new ArrayList<>();
        }
        
        Map<Long, Double> targetItemUsers = itemUserMatrix.get(targetItemId);
        Map<Long, Double> itemSimilarities = new HashMap<>();
        
        // 计算目标物品与其他物品的余弦相似度
        for (Map.Entry<Long, Map<Long, Double>> entry : itemUserMatrix.entrySet()) {
            Long otherItemId = entry.getKey();
            if (otherItemId.equals(targetItemId)) {
                continue;
            }
            
            Map<Long, Double> otherItemUsers = entry.getValue();
            double similarity = calculateCosineSimilarity(targetItemUsers, otherItemUsers);
            
            if (similarity > 0) {
                itemSimilarities.put(otherItemId, similarity);
            }
        }
        
        // 按相似度排序并取前N个
        return itemSimilarities.entrySet().stream()
            .sorted((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()))
            .limit(limit)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
    
    /**
     * 计算两个物品向量的余弦相似度
     */
    private double calculateCosineSimilarity(Map<Long, Double> vec1, Map<Long, Double> vec2) {
        double dotProduct = 0.0;
        double norm1 = 0.0;
        double norm2 = 0.0;
        
        Set<Long> commonKeys = new HashSet<>(vec1.keySet());
        commonKeys.retainAll(vec2.keySet());
        
        for (Long key : commonKeys) {
            double v1 = vec1.get(key);
            double v2 = vec2.get(key);
            dotProduct += v1 * v2;
        }
        
        for (double v : vec1.values()) {
            norm1 += v * v;
        }
        
        for (double v : vec2.values()) {
            norm2 += v * v;
        }
        
        if (norm1 == 0 || norm2 == 0) {
            return 0.0;
        }
        
        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }
}