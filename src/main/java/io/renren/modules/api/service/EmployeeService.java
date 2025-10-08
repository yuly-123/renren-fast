package io.renren.modules.api.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.renren.common.utils.PageUtils;
import io.renren.modules.api.entity.EmployeeEntity;

import java.util.List;
import java.util.Map;

/**
 * 雇员
 */
public interface EmployeeService extends IService<EmployeeEntity>
{
	/**
	 * 分页查询
	 */
	PageUtils queryPage(Map<String, Object> params);

	/**
	 * 查询用户的所有权限
	 */
	List<String> queryAllPerms(String employeeId);
	
	/**
	 * 根据用户名，查询系统用户
	 */
	EmployeeEntity queryByName(String name);

	/**
	 * 保存用户
	 */
	void saveEmployee(EmployeeEntity employee);
	
	/**
	 * 修改用户
	 */
	void update(EmployeeEntity employee);
	
	/**
	 * 删除用户
	 */
	void deleteBatch(String[] employeeIds);

	/**
	 * 修改密码
	 */
	boolean updatePassword(String employeeId, String password, String newPassword);
}
