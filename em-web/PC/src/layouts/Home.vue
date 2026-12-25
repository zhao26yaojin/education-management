<template>
	<div class="container">
		<div class="sidebar">
			<h5 class="title">education management</h5>
			<el-menu height="100%" background-color="#ffb8e7" active-text-color="#04718" text-color="#fff" router>
				<el-sub-menu index="/teacher">
					<template #title>
						<span>teacher</span>
					</template>
					<el-menu-item index="/teacher/list">list</el-menu-item>
					<el-menu-item index="/teacher/form">form</el-menu-item>
				</el-sub-menu>
				<el-sub-menu index="/course">
					<template #title>
						<span>course</span>
					</template>
					<el-menu-item index="/course/list">list</el-menu-item>
					<el-sub-menu index="/course/info">
						<template #title>
							<span>info</span>
						</template>
						<el-menu-item index="/course/info/detail">detail</el-menu-item>
					</el-sub-menu>
				</el-sub-menu>
				<el-sub-menu index="/sys">
					<template #title>
						<span>sys</span>
					</template>
					<el-menu-item index="/sys/userList">userList</el-menu-item>
					<el-menu-item index="/sys/userForm">userForm</el-menu-item>
					<el-menu-item index="/sys/roleList">roleList</el-menu-item>
					<el-menu-item index="/sys/roleForm">roleForm</el-menu-item>
					<el-menu-item index="/sys/permissionList">permissionList</el-menu-item>
					<el-menu-item index="/sys/permissionForm">permissionForm</el-menu-item>
				</el-sub-menu>
			</el-menu>
		</div>
		<div class="main">
			<div class="navbar">
				<el-dropdown>
					<span>{{ userStore.userInfo?.name }}</span>
					<template #dropdown>
						<el-dropdown-menu>
							<el-dropdown-item @click="onLogout">退出登录</el-dropdown-item>
						</el-dropdown-menu>
					</template>
				</el-dropdown>
			</div>
			<router-view>
			</router-view>
		</div>
	</div>
</template>
<script setup>
import useUserStore from "@/store/modules/user"
import { logout } from "@/api/sys/user"

const userStore = useUserStore()
const onLogout = async () => {
	try {
		await ElMessageBox.confirm("确定退出登录吗？", "提示", {
			confirmButtonText: "是",
			cancelButtonText: "否",
			type: "warning"
		})
	}


	catch {
		return 
	}


	try {
		await logout()
	}


	finally {
		userStore.clearUserInfo()

		location.reload()
	}

}

</script>
<style scoped>
.container {
	min-height: 100vh;
	display: flex;
}

.sidebar {
	width: 200px;
	flex-shrink: 0;
	background-color: #ffb8e7;
}

.title {
	height: 50px;
	color: white;
	font-size: 20px;
	text-align: center;
	line-height: 50px;
}

.main {
	flex: 1;
}

.navbar {
	height: 50px;
	padding: 0 20px;
	display: flex;
	justify-content: flex-end;
	align-items: center;
	border-bottom: 1px solid #e6e6e6;
}


</style>
