package com.zhl.acl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.zhl.utils.constant.ExceptionConstants;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.lang.Long;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.zhl.utils.rest.RestResponse;
import com.zhl.acl.model.qo.RolePermissionQo;
import com.zhl.acl.service.RolePermissionService;
import java.lang.String;

@RestController
@RequestMapping("/rolePermission")
public class RolePermissionController {

	@Autowired
	private RolePermissionService rolePermissionService;

	@GetMapping("/permissionId/list")
	public RestResponse<List<Long>> findPermissionIdList(RolePermissionQo rolePermissionQo){
		List<Long> permissionIdList = rolePermissionService.findPermissionIdList(rolePermissionQo);
		return RestResponse.ok(permissionIdList);
	}

	@PostMapping("/permissionId/refresh")
	public RestResponse<String> refreshPermissionIdList(@RequestBody List<Long> permissionIdList, RolePermissionQo rolePermissionQo){
		boolean result = rolePermissionService.refreshPermissionIdList(permissionIdList, rolePermissionQo);

		if (result) {
			return RestResponse.ok();
		}

		else {
			return RestResponse.error(ExceptionConstants.SAVE_FAIL);
		}
	}

}