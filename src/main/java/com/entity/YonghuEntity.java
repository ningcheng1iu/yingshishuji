package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 用户
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-05-04 09:26:50
 */
@TableName("yonghu")
@Data
public class YonghuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YonghuEntity() {
		
	}
	
	public YonghuEntity(T t) {
		try {
			BeanUtils.copyProperties(t, this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId
	private Long id;
	/**
	 * 用户账号
	 */
	private String yonghuzhanghao;
	
	/**
	 * 密码
	 */
	private String mima;
	
	/**
	 * 用户姓名
	 */
	private String yonghuxingming;
	
	/**
	 * 头像
	 */
	private String touxiang;
	
	/**
	 * 性别
	 */
	private String xingbie;
	
	/**
	 * 联系方式
	 */
	private String lianxifangshi;
	
	/**
	 * 书籍分类
	 */
	private String shujifenlei;

	/**
	 * 状态
	 */
	private Integer status;

	/**
	 * 用户等级
	 */
	private Integer dengji;

	/**
	 * 用户经验
	 */
	private Integer jingyan;

	/**
	 * 最后签到日期
	 */
	private String qiandaoriqi;
	
	/**
	 * 个人签名
	 */
	private String gerenqianming;
	
	/**
	 * 最后论坛评论日期
	 */
	private String luntanpinglunriqi;
	
	/**
	 * 最后书籍评论日期
	 */
	private String shujupinglunriqi;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}