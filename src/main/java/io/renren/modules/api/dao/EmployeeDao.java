package io.renren.modules.api.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.renren.modules.api.entity.EmployeeEntity;
import io.renren.modules.sys.entity.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 雇员
 */
@Mapper
public interface EmployeeDao extends BaseMapper<EmployeeEntity>
{
    /**
     * 根据用户名，查询系统用户
     */
    EmployeeEntity selectByName(String name);
}
