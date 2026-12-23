import service from "@/utils/request"

export function findRoleIdList(params){
	return service({
		url: `/acl/userRole/roleId/list`,
		method: "get",
		params: params
	})
}
export function refreshRoleIdList(data, params){
	return service({
		url: `/acl/userRole/roleId/refresh`,
		method: "post",
		data: data,
		params: params
	})
}
