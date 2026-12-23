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
import java.lang.String;
import com.zhl.acl.model.qo.UserRoleQo;
import com.zhl.acl.service.UserRoleService;

@RestController
@RequestMapping("/userRole")
public class UserRoleController {

	@Autowired
	private UserRoleService userRoleService;

	@GetMapping("/roleId/list")
	public RestResponse<List<Long>> findRoleIdList(UserRoleQo userRoleQo){
		List<Long> roleIdList = userRoleService.findRoleIdList(userRoleQo);
		return RestResponse.ok(roleIdList);
	}

	@PostMapping("/roleId/refresh")
	public RestResponse<String> refreshRoleIdList(@RequestBody List<Long> roleIdList, UserRoleQo userRoleQo){
		boolean result = userRoleService.refreshRoleIdList(roleIdList, userRoleQo);

		if (result) {
			return RestResponse.ok();
		}

		else {
			return RestResponse.error(ExceptionConstants.SAVE_FAIL);
		}
	}

}