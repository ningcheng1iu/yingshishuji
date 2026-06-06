<template>
	<div>

		<div class="container" :style="{'backgroundImage': indexBgUrl?`url(${$config.baseUrl + indexBgUrl})`:''}">
			<el-form class='rgs-form animate__animated animate__' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">用户注册</div>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="yonghuzhanghao">
						<div class="label" :class="changeRules('yonghuzhanghao')?'required':''">用户账号：</div>
						<el-input v-model="registerForm.yonghuzhanghao" :readonly="ro.yonghuzhanghao" placeholder="请输入用户账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="yonghuxingming">
						<div class="label" :class="changeRules('yonghuxingming')?'required':''">用户姓名：</div>
						<el-input v-model="registerForm.yonghuxingming" :readonly="ro.yonghuxingming" placeholder="请输入用户姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="yonghutouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in yonghuxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="lianxifangshi">
						<div class="label" :class="changeRules('lianxifangshi')?'required':''">联系方式：</div>
						<el-input v-model="registerForm.lianxifangshi" :readonly="ro.lianxifangshi" placeholder="请输入联系方式" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="shujifenlei">
						<div class="label" :class="changeRules('shujifenlei')?'required':''">书籍分类：</div>
						<el-select filterable v-model="registerForm.shujifenlei" placeholder="请选择书籍分类" :disabled="ro.shujifenlei">
							<el-option
								v-for="(item,index) in yonghushujifenleiOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1">欢迎注册</div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			ro: {},
			requiredRules: {},
            yonghuxingbieOptions: [],
            yonghushujifenleiOptions: [],
			indexBgUrl: '',
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='yonghu'){
				this.registerForm = {
					yonghuzhanghao: '',
					mima: '',
					mima2: '',
					yonghuxingming: '',
					touxiang: '',
					xingbie: '',
					lianxifangshi: '',
					shujifenlei: '',
					status: '',
				}
				this.ro = {
					yonghuzhanghao: false,
					mima: false,
					yonghuxingming: false,
					touxiang: false,
					xingbie: false,
					lianxifangshi: false,
					shujifenlei: false,
					status: false,
				}
			}
			if ('yonghu' == this.tableName) {
				this.rules.yonghuzhanghao = [{ required: true, message: '请输入用户账号', trigger: 'blur' }];
				this.requiredRules.yonghuzhanghao = [{ required: true, message: '请输入用户账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.yonghuxingming = [{ required: true, message: '请输入用户姓名', trigger: 'blur' }];
				this.requiredRules.yonghuxingming = [{ required: true, message: '请输入用户姓名', trigger: 'blur' }]
				this.yonghuxingbieOptions = "男,女".split(',');
				this.rules.lianxifangshi = [{ required: true, validator: this.$validate.isMobile, trigger: 'blur' }];
				this.$http({
					url: `option/shujifenlei/shujifenlei`,
					method: "get",
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.yonghushujifenleiOptions = data.data;
					}
				});
				this.rules.status = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
		}
	},
    created() {
		this.$http.get('config/info?name=fRegisterBackgroudImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		yonghutouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(`yonghu` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		},
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background: linear-gradient(135deg, #e8f4fd 0%, #f0f4ff 50%, #fdf2f8 100%);
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		position: relative;
		overflow: hidden;
		.rgs-form {
			border: none;
			border-radius: 24px;
			padding: 40px 44px;
			margin: 30px auto;
			z-index: 10;
			background: rgba(255,255,255,0.88);
			backdrop-filter: blur(12px);
			box-shadow: 0 8px 32px rgba(100,130,180,0.13);
			display: flex;
			width: 900px;
			height: auto;
			.rgs-form2 {
				width: 100%;
				.title {
					padding: 0;
					margin: 0 0 20px 0;
					color: #2c3e6b;
					white-space: nowrap;
					font-weight: 700;
					font-size: 22px;
					line-height: 1.6;
					background: none;
					width: 100%;
					text-align: center;
					height: auto;
				}
				.subtitle {
					margin: 0 0 16px 0;
					color: #6a9bd8;
					width: 100%;
					font-size: 16px;
					line-height: 30px;
					text-align: center;
				}
				.list-item {
					padding: 0;
					margin: 12px auto 0;
					width: 100%;
					position: relative;
					height: auto;
					::v-deep .el-form-item__content {
						padding: 0 0 0 110px;
						display: block;
						width: 100%;
						.label {
							padding: 0 8px 0 0;
							z-index: 9;
							color: #5a6a8a;
							left: 0;
							width: 110px;
							font-size: 14px;
							line-height: 44px;
							position: absolute !important;
							text-align: right;
						}
						.required {
							position: relative;
						}
						.required::after{
							color: #e05050;
							left: 100px;
							position: absolute;
							content: "*";
						}
						.el-input {
							border-radius: 10px;
							flex: 1;
							background: #f5f8fc;
							width: 100%;
						}
						.el-input .el-input__inner {
							border: 1px solid #dce3ed;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #f5f8fc;
							width: 100%;
							font-size: 14px;
							height: 44px;
							transition: border-color 0.25s;
						}
						.el-input .el-input__inner:focus {
							border: 1px solid #6a9bd8;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #fff;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-input-number {
							border-radius: 10px;
							flex: 1;
							background: #f5f8fc;
							width: 100%;
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 1px solid #dce3ed;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #f5f8fc;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							border-radius: 10px;
							flex: 1;
							background: #f5f8fc;
							width: 100%;
						}
						.el-select .el-input__inner {
							border: 1px solid #dce3ed;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #f5f8fc;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-select .el-input__inner:focus {
							border: 1px solid #6a9bd8;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #fff;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-date-editor {
							border-radius: 10px;
							flex: 1;
							background: #f5f8fc;
							width: 100%;
						}
						.el-date-editor .el-input__inner {
							border: 1px solid #dce3ed;
							border-radius: 10px;
							padding: 0 14px 0 30px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #f5f8fc;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 1px solid #6a9bd8;
							border-radius: 10px;
							padding: 0 14px 0 30px;
							box-shadow: none;
							outline: none;
							color: #333;
							background: #fff;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							border: 1px solid #dce3ed;
							cursor: pointer;
							border-radius: 10px;
							color: #8899b0;
							background: #f5f8fc;
							object-fit: cover;
							width: 64px;
							font-size: 22px;
							line-height: 64px;
							text-align: center;
							height: 64px;
						}
						.el-upload-list .el-upload-list__item {
							border: 1px solid #dce3ed;
							cursor: pointer;
							border-radius: 10px;
							color: #8899b0;
							background: #f5f8fc;
							object-fit: cover;
							width: 64px;
							font-size: 14px;
							line-height: 1.8;
							text-align: center;
							height: 64px;
						}
						.el-upload .el-icon-plus {
							border: 1px solid #dce3ed;
							cursor: pointer;
							border-radius: 10px;
							color: #8899b0;
							background: #f5f8fc;
							object-fit: cover;
							width: 64px;
							font-size: 22px;
							line-height: 64px;
							text-align: center;
							height: 64px;
						}
						.el-upload__tip {
							color: #8899b0;
							font-size: 13px;
						}
						.emailInput {
							border: 1px solid #dce3ed;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							margin: 0;
							outline: none;
							color: #333;
							background: #f5f8fc;
							flex: 1;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.emailInput:focus {
							border: 1px solid #6a9bd8;
							border-radius: 10px;
							padding: 0 14px;
							box-shadow: none;
							outline: none;
							color: #333;
							flex: 1;
							background: #fff;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-btn {
							border: 0;
							cursor: pointer;
							padding: 0 16px;
							margin: 0 0 5px;
							color: #fff;
							font-size: 14px;
							float: right;
							border-radius: 8px;
							box-shadow: 0 2px 8px rgba(106,155,216,0.2);
							outline: none;
							background: #6a9bd8;
							width: auto;
							height: 44px;
							transition: all 0.3s;
						}
						.el-btn:hover {
							background: #5a8ec4;
						}
						
						.el-input__inner::placeholder {
							color: #b0bac8;
							font-size: 14px;
						}
						input::placeholder {
							color: #b0bac8;
							font-size: 14px;
						}
						.editor {
							border-radius: 10px;
							padding: 10px;
							margin: 10px 0;
							background: #f5f8fc;
							border: 1px solid #dce3ed;
							width: 100%;
							height: auto;
						}
						.editor .ql-toolbar {
							border: none;
							box-shadow: none;
							background: none;
						}
						.editor .ql-container {
							border: none;
							background: none;
						}
						.editor .ql-container .ql-blank::before {
							color: #b0bac8;
						}
					}
				}
			}
			.register-btn {
				padding: 0;
				margin: 24px 0 0;
				width: 100%;
				text-align: center;
			}
			.register-btn1 {
				display: inline-block;
				width: 50%;
				text-align: center;
			}
			.register-btn2 {
				display: inline-block;
				width: 100%;
				text-align: center;
			}
			.register_btn {
				cursor: pointer;
				border: 0;
				padding: 0 20px;
				margin: 0 auto 16px;
				color: #fff;
				display: inline-block;
				text-decoration: none;
				font-size: 17px;
				line-height: 48px;
				border-radius: 10px;
				background: linear-gradient(135deg, #6a9bd8 0%, #8bb5e0 100%);
				width: 100%;
				min-width: 120px;
				height: 48px;
				letter-spacing: 4px;
				box-shadow: 0 4px 14px rgba(106,155,216,0.3);
				transition: all 0.3s;
			}
			.register_btn:hover {
				transform: translateY(-2px);
				box-shadow: 0 6px 20px rgba(106,155,216,0.4);
			}
			.has_btn {
				cursor: pointer;
				padding: 0;
				color: #6a9bd8;
				text-decoration: none;
				display: inline-block;
				font-size: 14px;
				transition: color 0.3s;
			}
			.has_btn:hover {
				color: #4a7fba;
			}
		}
		.idea1 {
			display: none;
		}
		.idea2 {
			display: none;
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
