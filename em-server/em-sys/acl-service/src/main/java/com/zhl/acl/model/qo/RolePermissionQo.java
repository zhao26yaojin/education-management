package com.zhl.acl.model.qo;

import lombok.Data;
import java.util.List;
import java.lang.Long;

@Data
public class RolePermissionQo {

	private Long roleId;

	private List<Long> permissionIdList;

}