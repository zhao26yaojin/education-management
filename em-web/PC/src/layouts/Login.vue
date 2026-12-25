<template>
	<div class="form">
		<el-form :model="userAuth" label-width="80px" class="form-inline">
			<el-form-item label="用户名">
				<el-input v-model="userAuth.name" placeholder="name" clearable>
				</el-input>
			</el-form-item>
			<el-form-item label="密码">
				<el-input v-model="userAuth.password" placeholder="password" clearable type="password">
				</el-input>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" @click="onLogin">Login</el-button>
				<router-link to="/register" style="margin-left: 12px">没有账号？去注册</router-link>
			</el-form-item>
		</el-form>
	</div>
</template>
<script setup>
import useUserStore from "@/store/modules/user"
import { login } from "@/api/sys/user"
import { reactive } from "vue"
import { useRouter } from "vue-router"

const router = useRouter()
const userAuth = reactive({
	id: null,
	name: '',
	password: '',
	gender: '',
	email: '',
	phone: '',
	status: null,
	deleted: null,
	roleIdList: '',
	userKey: '',
	token: '',
	loginTime: null
})
const userStore = useUserStore()
const onLogin = async () => {
	const { result } = await login(userAuth)
	const success = result != null

	if (success) {
		userStore.setUserInfo(result)

		router.push("/")
	}


	ElMessage({
		message: success ? "登录成功": result,
		type: success ? "success": "error"
	})
}

</script>
<style scoped>
.form {
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100%;
}

.form-inline {
	padding: 50px;
}


</style>
