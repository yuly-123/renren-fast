package io.renren.modules.api.controller;

import com.alibaba.fastjson.JSONObject;
import io.renren.common.utils.Constant;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.R;
import io.renren.common.validator.Assert;
import io.renren.modules.api.entity.EmployeeEntity;
import io.renren.modules.api.service.EmployeeService;
import io.renren.modules.sys.controller.AbstractController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 雇员
 */
@RestController
@RequestMapping("/api/employee")
public class EmployeeController extends AbstractController
{
	@Autowired
	private EmployeeService employeeService;

	public static void main(String[] args)
	{
		String s = new Sha256Hash("a123456").toHex();
		System.out.println(s);
	}

	@GetMapping("/show")
	public R show()
	{
		return R.ok().error(-1, "成功");
	}

	/**
	 * 所有用户列表
	 */
	@GetMapping("/list")
//	@RequiresPermissions("api:employee:list")
	public R list(@RequestParam Map<String, Object> params)
	{
		PageUtils page = this.employeeService.queryPage(params);

		return R.ok().put("page", page);
	}

	/**
	 * 修改登录用户密码
	 */
	@PostMapping("/password")
	public R password(@RequestBody JSONObject param)
	{
		String employeeId = param.getString("employeeId");
		String password = param.getString("password");
		String newPassword = param.getString("newPassword");

		Assert.isBlank(newPassword, "新密码不为能空");

		//sha256加密
//		password = new Sha256Hash(password).toHex();
		//sha256加密
//		newPassword = new Sha256Hash(newPassword).toHex();

		//更新密码
		boolean flag = this.employeeService.updatePassword(employeeId, password, newPassword);
		if(!flag){
			return R.error("原密码不正确!!!!!!!!!!!!!!!!!!!");
		}

		return R.ok();
	}

	/**
	 * 保存用户
	 */
	@PostMapping("/save")
	@RequiresPermissions("api:employee:save")
	public R save(@RequestBody EmployeeEntity employee)
	{
		this.employeeService.saveEmployee(employee);
		return R.ok();
	}

	/**
	 * 修改用户
	 */
	@PostMapping("/update")
	@RequiresPermissions("api:employee:update")
	public R update(@RequestBody EmployeeEntity employee)
	{
		this.employeeService.update(employee);
		return R.ok();
	}

	/**
	 * 删除用户
	 */
	@PostMapping("/delete")
	@RequiresPermissions("api:employee:delete")
	public R delete(@RequestBody String[] employeeIds)
	{
		this.employeeService.deleteBatch(employeeIds);
		return R.ok();
	}
}
