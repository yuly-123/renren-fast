package io.renren.modules.api.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 雇员
 */
@Data
@TableName("employee")
public class EmployeeEntity implements Serializable
{
	private static final long serialVersionUID = 1L;

	@TableId
	private String id;
	private String account;
	private String password;
	private String name;
	private int age;
	private Date createTime;
	private Date updateTime;
	private int delFlag;
}
