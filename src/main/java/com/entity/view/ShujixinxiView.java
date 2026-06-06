package com.entity.view;

import com.entity.ShujixinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 书籍信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-05-04 09:26:51
 */
@TableName("shujixinxi")
public class ShujixinxiView  extends ShujixinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShujixinxiView(){
	}
 
 	public ShujixinxiView(ShujixinxiEntity shujixinxiEntity){
 	try {
			BeanUtils.copyProperties(this, shujixinxiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
