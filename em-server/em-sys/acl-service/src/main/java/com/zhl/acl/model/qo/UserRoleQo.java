package com.zhl.acl.model.qo;

import lombok.Data;
import java.util.List;
import java.lang.Long;

@Data
public class UserRoleQo {

	private Long userId;

	private List<Long> roleIdList;

}