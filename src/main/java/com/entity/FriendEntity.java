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
 * 好友关系
 * 数据库通用操作实体类（普通增删改查）
 * @author
 * @email
 * @date 2026-05-19 09:26:50
 */
@TableName("friend")
@Data
public class FriendEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    public FriendEntity() {

    }

    public FriendEntity(T t) {
        try {
            BeanUtils.copyProperties(t, this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户id
     */
    private Long userid;

    /**
     * 好友id
     */
    private Long friendid;

    /**
     * 好友状态(0:待验证,1:已通过,2:已拒绝)
     */
    private Integer status;

    /**
     * 添加时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    /**
     * 通过时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date passtime;

}

