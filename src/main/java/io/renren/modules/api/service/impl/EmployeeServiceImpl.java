package io.renren.modules.api.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.api.dao.EmployeeDao;
import io.renren.modules.api.entity.EmployeeEntity;
import io.renren.modules.api.service.EmployeeService;
import org.apache.commons.lang.StringUtils;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 雇员
 */
@Service("employeeService")
public class EmployeeServiceImpl extends ServiceImpl<EmployeeDao, EmployeeEntity> implements EmployeeService
{
	@Autowired
	private EmployeeDao employeeDao;

	/**
	 * 分页查询
	 */
	@Override
	public PageUtils queryPage(Map<String, Object> params)
	{
		String name = (String) params.get("name");
		Integer age = (Integer) params.get("age");

		IPage<EmployeeEntity> page = this.page(
			new Query<EmployeeEntity>().getPage(params),
			new QueryWrapper<EmployeeEntity>()
				.like(StringUtils.isNotBlank(name),"name", name)
				.eq(age != null,"id", age)
		);

		return new PageUtils(page);
	}

	/**
	 * 查询用户的所有权限
	 */
	@Override
	public List<String> queryAllPerms(String employeeId)
	{
		return null;
	}

	/**
	 * 根据用户名，查询系统用户
	 */
	@Override
	public EmployeeEntity queryByName(String name)
	{
		return this.employeeDao.selectByName(name);
	}

	/**
	 * 保存用户
	 */
	@Override
	@Transactional
	public void saveEmployee(EmployeeEntity employee)
	{
		employee.setCreateTime(new Date());
		//sha256加密

		String id = UUID.randomUUID().toString();
		employee.setPassword(new Sha256Hash(employee.getPassword()).toHex());
		employee.setId(id);
		this.save(employee);
	}

	/**
	 * 修改用户
	 */
	@Override
	@Transactional
	public void update(EmployeeEntity employee)
	{
		if(StringUtils.isBlank(employee.getPassword())){
			employee.setPassword(null);
		}else{
			employee.setPassword(new Sha256Hash(employee.getPassword()).toHex());
		}
		this.updateById(employee);
	}

	/**
	 * 删除用户
	 */
	@Override
	public void deleteBatch(String[] employeeIds)
	{
		this.removeByIds(Arrays.asList(employeeIds));
	}

	/**
	 * 修改密码
	 */
	@Override
	public boolean updatePassword(String employeeId, String password, String newPassword)
	{
		EmployeeEntity employeeEntity = new EmployeeEntity();
		employeeEntity.setPassword(newPassword);
		return this.update(employeeEntity,
				new QueryWrapper<EmployeeEntity>().eq("id", employeeId).eq("password", password));
	}
}
