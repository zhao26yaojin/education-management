<template>
	<div>
		<el-dialog v-model="permissionTreeDialog.visible" title="Assign" width="600px" @opened="onFindRolePermissionPermissionIdList(); onGetPermissionTree()">
			<el-tree :data="permissionTree" node-key="id" :props="{ label: 'name' }" default-expand-all ref="permissionTreeRef" show-checkbox check-strictly>
			</el-tree>
			<template #footer>
				<el-button @click="permissionTreeDialog.visible = false">Cancel</el-button>
				<el-button type="primary" @click="onRefreshRolePermissionPermissionIdList">Save</el-button>
			</template>
		</el-dialog>
	</div>
	<div class="frame">
		<el-form :inline="true" :model="roleQuery" class="form-inline">
			<el-form-item label="角色名">
				<el-input v-model="roleQuery.name" placeholder="name" clearable>
				</el-input>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" @click="onGetRoleList">Query</el-button>
			</el-form-item>
		</el-form>
		<el-button type="primary" @click="onAddRole">Add</el-button>
		<el-table :data="roleList" border>
			<el-table-column prop="name" label="角色名">
			</el-table-column>
			<el-table-column prop="status" label="状态" min-width="60px">
			</el-table-column>
			<el-table-column label="Operation" fixed="right">
				<template #default="{ row }">
					<el-button link type="primary" size="small" @click="onEditRole(row)">Edit</el-button>
					<el-button link type="danger" size="small" @click="onDeleteRoleByIds(row)">Delete</el-button>
					<el-button link type="primary" size="small" @click="onAssignRole(row)">Assign</el-button>
				</template>
			</el-table-column>
		</el-table>
	</div>
</template>
<script setup>
import { getTree as getPermissionTree } from "@/api/sys/permission"
import { deleteByIds as deleteRoleByIds, getList as getRoleList } from "@/api/sys/role"
import { findPermissionIdList as findRolePermissionPermissionIdList, refreshPermissionIdList as refreshRolePermissionPermissionIdList } from "@/api/sys/rolePermission"
import { onMounted, reactive, ref } from "vue"
import { useRouter } from "vue-router"

const router = useRouter()
const permissionTreeDialog = reactive({
	visible: false,
	roleId: null
})
const permissionTreeRef = ref()
const permissionTree = reactive([])
const onGetPermissionTree = async () => {
	const { result } = await getPermissionTree()

	permissionTree.splice(0, permissionTree.length)

	if (result && result.length > 0) {
		permissionTree.push(...result)
	}

}
const onFindRolePermissionPermissionIdList = async () => {
	const query = {
		roleId: permissionTreeDialog.id
	}
	const { result } = await findRolePermissionPermissionIdList(query)
	const permissionIdList = result || []

	permissionTreeRef.value.setCheckedKeys(permissionIdList)
}
const onRefreshRolePermissionPermissionIdList = async () => {
	const permissionIdList = permissionTreeRef.value.getCheckedKeys()

	const query = {
		roleId: permissionTreeDialog.id
	}
	await refreshRolePermissionPermissionIdList(permissionIdList, query)

	ElMessage.success("保存成功")

	permissionTreeDialog.visible = false
}
const roleQuery = reactive({name: ''})
const roleList = reactive([])
const onGetRoleList = async () => {
	const { result } = await getRoleList(roleQuery)

	roleList.splice(0, roleList.length)

	if (result && result.length > 0) {
		roleList.push(...result)
	}

}
const onAddRole = () => {
	router.push({path: "/sys/roleForm"})
}
const onEditRole = row => {
	router.push({
		path: "/sys/roleForm",
		query: {
			id: row.id
		}
	})
}
const onDeleteRoleByIds = async row => {
	try {
		await ElMessageBox.confirm("确定删除吗？", "提示", {
			confirmButtonText: "是",
			cancelButtonText: "否",
			type: "warning"
		})
	}


	catch {
		return 
	}


	await deleteRoleByIds(row.id)

	ElMessage.success("删除成功")

	onGetRoleList()
}
const onAssignRole = row => {
	permissionTreeDialog.id = row.id

	permissionTreeDialog.visible = true
}
onMounted(() => onGetRoleList())

</script>
<style scoped>
.frame {
	width: 800px;
	margin: auto;
	padding-top: 30px;
	padding-bottom: 30px;
}

.form-inline {
}


</style>
