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
import com.zhl.services.security.util.SecurityUtil;
import java.lang.String;
import com.zhl.services.security.service.TokenService;
import com.zhl.acl.model.qo.UserAuthQo;
import com.zhl.acl.model.vo.UserAuthVo;
import com.zhl.acl.model.qo.UserQo;
import com.zhl.acl.service.UserService;
import com.zhl.acl.model.vo.UserVo;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private TokenService tokenService;

	@PostMapping("/auth/login")
	public RestResponse<UserAuthVo> login(@RequestBody UserAuthQo userAuthQo){
		UserAuthVo userAuthVo = userService.login(userAuthQo);

		if (userAuthVo != null) {
			return RestResponse.ok(userAuthVo);
		}

		else {
			return RestResponse.error(ExceptionConstants.NAME_PASSWORD_FAIL);
		}
	}

	@GetMapping("/auth/loginInfo")
	public RestResponse<UserAuthVo> loginInfo(){
		UserAuthQo userAuthQo = new UserAuthQo();
		userAuthQo.setId(SecurityUtil.getUserId());
		UserAuthVo userAuthVo = userService.selectAuthVo(userAuthQo);
		return RestResponse.ok(userAuthVo);
	}

	@PostMapping("/auth/logout")
	public RestResponse<String> logout(){
		tokenService.delLoginUser(SecurityUtil.getToken());

		return RestResponse.ok();
	}

	@PostMapping("/auth/register")
	public RestResponse<String> register(@RequestBody UserAuthVo userAuthVo){
		if (userAuthVo == null) {
			return null;
		}
		String message = userService.register(userAuthVo);

		if (message == null) {
			return RestResponse.ok();
		}

		else {
			return RestResponse.error(message);
		}
	}

	@GetMapping("/list")
	public RestResponse<List<UserVo>> list(UserQo userQo){
		List<UserVo> userVoList = userService.selectVoList(userQo);
		return RestResponse.ok(userVoList);
	}

	@PostMapping("/delete")
	public RestResponse<String> delete(@RequestBody List<Long> ids){
		boolean result = userService.deleteByIds(ids);

		if (result) {
			return RestResponse.ok();
		}

		else {
			return RestResponse.error(ExceptionConstants.DELETE_FAIL);
		}
	}

	@GetMapping("/detail")
	public RestResponse<UserVo> selectVo(UserQo userQo){
		UserVo userVo = userService.selectVo(userQo);
		return RestResponse.ok(userVo);
	}

	@PostMapping("/save")
	public RestResponse<String> saveVo(@RequestBody UserVo userVo){
		if (userVo == null) {
			return null;
		}
		boolean result = userService.saveVo(userVo);

		if (result) {
			return RestResponse.ok();
		}

		else {
			return RestResponse.error(String.valueOf(result));
		}
	}

}