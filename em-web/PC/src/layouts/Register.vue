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
			<el-form-item label="确认密码">
				<el-input v-model="confirmPassword" placeholder="confirmPassword" clearable type="password">
				</el-input>
			</el-form-item>
			<el-form-item label="性别">
				<el-input v-model="userAuth.gender" placeholder="gender" clearable>
				</el-input>
			</el-form-item>
			<el-form-item label="邮箱">
				<el-input v-model="userAuth.email" placeholder="email" clearable>
				</el-input>
			</el-form-item>
			<el-form-item label="手机">
				<el-input v-model="userAuth.phone" placeholder="phone" clearable>
				</el-input>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" @click="onRegister">Register</el-button>
				<router-link to="/login" style="margin-left: 12px">已有账号？去登录</router-link>
			</el-form-item>
		</el-form>
	</div>
</template>
<script setup>
import { register } from "@/api/sys/user"
import { reactive, ref } from "vue"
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
	deleted: null
})
const confirmPassword = ref("")
const onRegister = async () => {
	if (userAuth.name == "") {
		ElMessage.warning("请输入用户名")

		return 
	}


	if (userAuth.password == "") {
		ElMessage.warning("请输入密码")

		return 
	}


	if (userAuth.password != confirmPassword.value) {
		ElMessage.warning("两次输入的密码不一致")

		return 
	}


	await register(userAuth)

	ElMessage.success("注册成功，请登录")

	router.push("/login")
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
