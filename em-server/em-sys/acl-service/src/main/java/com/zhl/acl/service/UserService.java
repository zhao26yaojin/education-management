package com.zhl.acl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.apache.commons.collections4.CollectionUtils;
import com.zhl.utils.constant.ExceptionConstants;
import java.lang.Integer;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import java.util.List;
import java.lang.Long;
import com.zhl.acl.model.qo.RoleQo;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.lang.String;
import org.apache.commons.lang3.StringUtils;
import com.zhl.acl.model.entity.SysRole;
import com.zhl.acl.model.entity.SysUser;
import com.zhl.acl.model.entity.SysUserRole;
import com.zhl.services.security.service.TokenService;
import org.springframework.transaction.annotation.Transactional;
import com.zhl.acl.model.qo.UserAuthQo;
import com.zhl.acl.model.vo.UserAuthVo;
import com.zhl.acl.model.convert.UserConverter;
import com.zhl.acl.mapper.UserMapper;
import com.zhl.acl.model.qo.UserQo;
import com.zhl.acl.model.qo.UserRoleQo;
import com.zhl.acl.model.vo.UserVo;

@Service
public class UserService extends ServiceImpl<UserMapper, SysUser> {

	@Autowired
	private UserRoleService userRoleService;

	@Autowired
	private TokenService tokenService;

	@Autowired
	private RoleService roleService;

	public UserAuthVo login(UserAuthQo userAuthQo){
		if (StringUtils.isEmpty(userAuthQo.getName())) {
			return null;
		}

		if (StringUtils.isEmpty(userAuthQo.getPassword())) {
			return null;
		}

		SysUser entity = selectEntity(userAuthQo);
		UserAuthVo userAuthVo = UserConverter.entityToAuthVo(entity);

		if (userAuthVo == null) {
			return null;
		}

		UserRoleQo userRoleQo = new UserRoleQo();
		userRoleQo.setUserId(userAuthVo.getId());
		List<SysUserRole> userRoleList = userRoleService.selectList(userRoleQo);
		List<Long> roleIdList = userRoleList.stream().map(SysUserRole::getRoleId).toList();
		userAuthVo.setRoleIdList(roleIdList);

		userAuthVo.setToken(tokenService.createToken(userAuthVo.getId(), userAuthVo.getName()));

		return userAuthVo;
	}

	public SysUser selectEntity(UserAuthQo userAuthQo){
		LambdaQueryWrapper<SysUser> lambdaQueryWrapper = baseMapper.getQueryWrapper(userAuthQo);
		return this.getOne(lambdaQueryWrapper, false);
	}

	public UserAuthVo selectAuthVo(UserAuthQo userAuthQo){
		SysUser entity = selectEntity(userAuthQo);
		UserAuthVo userAuthVo = UserConverter.entityToAuthVo(entity);

		if (userAuthVo == null) {
			return null;
		}

		UserRoleQo userRoleQo = new UserRoleQo();
		userRoleQo.setUserId(userAuthVo.getId());
		List<SysUserRole> userRoleList = userRoleService.selectList(userRoleQo);
		List<Long> roleIdList = userRoleList.stream().map(SysUserRole::getRoleId).toList();
		userAuthVo.setRoleIdList(roleIdList);

		return userAuthVo;
	}

	@Transactional
	public String register(UserAuthVo userAuthVo){
		if (userAuthVo == null) {
			return ExceptionConstants.NAME_PASSWORD_EMPTY;
		}

		if (StringUtils.isEmpty(userAuthVo.getName())) {
			return ExceptionConstants.NAME_PASSWORD_EMPTY;
		}

		if (StringUtils.isEmpty(userAuthVo.getPassword())) {
			return ExceptionConstants.NAME_PASSWORD_EMPTY;
		}

		UserAuthQo userAuthQo = new UserAuthQo();
		userAuthQo.setName(userAuthVo.getName());
		SysUser existUser = selectEntity(userAuthQo);

		if (existUser != null) {
			return ExceptionConstants.NAME_EXIST;
		}

		RoleQo roleQo = new RoleQo();
		roleQo.setName("user");
		SysRole sysRole = roleService.selectEntity(roleQo);

		if (sysRole == null) {
			return ExceptionConstants.DEFAULT_ROLE_MISSING;
		}

		SysUser entity = UserConverter.authVoToEntity(userAuthVo);
		entity.setId(null);
		entity.setStatus(0);
		entity.setDeleted(null);
		this.save(entity);

		SysUserRole sysUserRole = new SysUserRole();
		sysUserRole.setUserId(entity.getId());
		sysUserRole.setRoleId(sysRole.getId());
		userRoleService.save(sysUserRole);

		String message = null;
		return message;
	}

	public List<UserVo> selectVoList(UserQo userQo){
		List<SysUser> sysUserList = selectList(userQo);
		return UserConverter.entityListToVoList(sysUserList);
	}

	public List<SysUser> selectList(UserQo userQo){
		LambdaQueryWrapper<SysUser> lambdaQueryWrapper = baseMapper.getQueryWrapper(userQo);
		return this.list(lambdaQueryWrapper);
	}

	public boolean deleteByIds(List<Long> ids){
		if (CollectionUtils.isEmpty(ids)) {
			return false;
		}

		return this.removeByIds(ids);
	}

	public UserVo selectVo(UserQo userQo){
		SysUser entity = selectEntity(userQo);
		return UserConverter.entityToVo(entity);
	}

	public SysUser selectEntity(UserQo userQo){
		LambdaQueryWrapper<SysUser> lambdaQueryWrapper = baseMapper.getQueryWrapper(userQo);
		return this.getOne(lambdaQueryWrapper, false);
	}

	public boolean saveVo(UserVo userVo){
		if (userVo == null) {
			return false;
		}
		SysUser entity = UserConverter.voToEntity(userVo);
		boolean result = this.saveOrUpdate(entity);

		if (result) {
			userVo.setId(entity.getId());
		}
		return result;
	}

}