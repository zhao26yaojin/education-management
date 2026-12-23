package com.zhl.acl.service;

import org.apache.commons.collections4.CollectionUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import java.util.List;
import com.google.common.collect.Lists;
import java.lang.Long;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhl.acl.model.entity.SysUserRole;
import org.springframework.transaction.annotation.Transactional;
import com.zhl.acl.mapper.UserRoleMapper;
import com.zhl.acl.model.qo.UserRoleQo;

@Service
public class UserRoleService extends ServiceImpl<UserRoleMapper, SysUserRole> {

	public List<SysUserRole> selectList(UserRoleQo userRoleQo){
		LambdaQueryWrapper<SysUserRole> lambdaQueryWrapper = baseMapper.getQueryWrapper(userRoleQo);
		return this.list(lambdaQueryWrapper);
	}

	public List<Long> findRoleIdList(UserRoleQo userRoleQo){
		LambdaQueryWrapper<SysUserRole> lambdaQueryWrapper = baseMapper.getQueryWrapper(userRoleQo);
		lambdaQueryWrapper.select(SysUserRole::getRoleId);
		return this.listObjs(lambdaQueryWrapper, Long.class::cast);
	}

	@Transactional
	public boolean refreshRoleIdList(List<Long> roleIdList, UserRoleQo userRoleQo){
		if (userRoleQo.getUserId() == null) {
			return false;
		}
		LambdaQueryWrapper<SysUserRole> lambdaQueryWrapper = baseMapper.getQueryWrapper(userRoleQo);
		this.remove(lambdaQueryWrapper);

		if (CollectionUtils.isEmpty(roleIdList)) {
			return true;
		}

		List<SysUserRole> userRoleList = Lists.newArrayList();

		for (Long roleId : roleIdList) {
			SysUserRole sysUserRole = new SysUserRole();
			sysUserRole.setUserId(userRoleQo.getUserId());
			sysUserRole.setRoleId(roleId);
			userRoleList.add(sysUserRole);
		}

		return this.saveBatch(userRoleList);
	}

}