import service from "@/utils/request"

export function findPermissionIdList(params){
	return service({
		url: `/acl/rolePermission/permissionId/list`,
		method: "get",
		params: params
	})
}
export function refreshPermissionIdList(data, params){
	return service({
		url: `/acl/rolePermission/permissionId/refresh`,
		method: "post",
		data: data,
		params: params
	})
}
