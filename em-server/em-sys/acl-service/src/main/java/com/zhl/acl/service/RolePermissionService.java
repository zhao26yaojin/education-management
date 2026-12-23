package com.zhl.acl.service;

import org.apache.commons.collections4.CollectionUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import java.util.List;
import com.google.common.collect.Lists;
import java.lang.Long;
import com.zhl.acl.mapper.RolePermissionMapper;
import com.zhl.acl.model.qo.RolePermissionQo;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhl.acl.model.entity.SysRolePermission;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RolePermissionService extends ServiceImpl<RolePermissionMapper, SysRolePermission> {

	public List<SysRolePermission> selectList(RolePermissionQo rolePermissionQo){
		LambdaQueryWrapper<SysRolePermission> lambdaQueryWrapper = baseMapper.getQueryWrapper(rolePermissionQo);
		return this.list(lambdaQueryWrapper);
	}

	public List<Long> findPermissionIdList(RolePermissionQo rolePermissionQo){
		LambdaQueryWrapper<SysRolePermission> lambdaQueryWrapper = baseMapper.getQueryWrapper(rolePermissionQo);
		lambdaQueryWrapper.select(SysRolePermission::getPermissionId);
		return this.listObjs(lambdaQueryWrapper, Long.class::cast);
	}

	@Transactional
	public boolean refreshPermissionIdList(List<Long> permissionIdList, RolePermissionQo rolePermissionQo){
		if (rolePermissionQo.getRoleId() == null) {
			return false;
		}
		LambdaQueryWrapper<SysRolePermission> lambdaQueryWrapper = baseMapper.getQueryWrapper(rolePermissionQo);
		this.remove(lambdaQueryWrapper);

		if (CollectionUtils.isEmpty(permissionIdList)) {
			return true;
		}

		List<SysRolePermission> rolePermissionList = Lists.newArrayList();

		for (Long permissionId : permissionIdList) {
			SysRolePermission sysRolePermission = new SysRolePermission();
			sysRolePermission.setRoleId(rolePermissionQo.getRoleId());
			sysRolePermission.setPermissionId(permissionId);
			rolePermissionList.add(sysRolePermission);
		}

		return this.saveBatch(rolePermissionList);
	}

}