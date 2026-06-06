<template>
	<div>
		<div class="login-container" @mousemove="onMouseMove">
			<el-form ref="loginForm" :model="loginForm" :rules="rules" class="login_form animate__animated animate__fadeIn">
				<!-- 左侧：眼睛跟随鼠标创意区域 -->
				<div class="login-left">
					<div class="welcome-text">欢迎回来</div>
					<div class="welcome-sub">影视书籍分享平台</div>
					<!-- 眼睛跟随鼠标 -->
					<div class="eyes-container">
						<div class="face">
							<div class="eye left-eye" ref="leftEye">
								<div class="pupil" :style="leftPupilStyle"></div>
							</div>
							<div class="eye right-eye" ref="rightEye">
								<div class="pupil" :style="rightPupilStyle"></div>
							</div>
							<div class="mouth"></div>
						</div>
					</div>
					<div class="welcome-tip">我在看着你哦 ~</div>
				</div>
				<!-- 右侧：表单区域 -->
				<div class="login_form2">
					<div class="login-title">用户登录</div>
					<div v-if="loginType==1" class="list-item" prop="username">
						<div class="lable">
							账号：
						</div>
						<input v-model="loginForm.username" placeholder="请输入账号">
					</div>
					<div v-if="loginType==1" class="list-item" prop="password">
						<div class="lable">
							密码：
						</div>
						<div class="password-box">
							<input v-model="loginForm.password" placeholder="请输入密码" :type="showPassword?'text':'password'">
							<span class="icon iconfont" :class="showPassword?'icon-liulan13':'icon-liulan17'" @click="showPassword=!showPassword"></span>
						</div>
					</div>

					<div class="list-item" v-if="roles.length>1&&loginType<=2">
						<div class="lable">
							角色：
						</div>
						<div class="list-type" prop="role">
							<el-radio v-model="loginForm.tableName" :label="item.tableName" v-for="(item, index) in roles" :key="index" @change.native="getCurrentRow(item)">{{item.roleName}}</el-radio>
						</div>
					</div>


					<div class="list-btn">
						<el-button class="login_btn" v-if="loginType==1||loginType==3||loginType==4" @click="submitForm('loginForm')">登 录</el-button>

						<div class="list-btn2">
							<router-link class="register_btn" :to="{path: '/register', query: {role: item.tableName,pageFlag:'register'}}" v-if="item.hasFrontRegister=='是'" v-for="(item, index) in roles2" :key="index">注册{{item.roleName.replace('注册','')}}</router-link>
						</div>
					</div>
				</div>
			</el-form>
			<!-- 浮动装饰圆 -->
			<div class="deco-circle deco-circle1"></div>
			<div class="deco-circle deco-circle2"></div>
			<div class="deco-circle deco-circle3"></div>
		</div>
	</div>
</template>

<script>
	import 'animate.css';
import menu from '@/config/menu'
export default {
	//数据集合
	data() {
		return {
            baseUrl: this.$config.baseUrl,
            loginType: 1,
			roleMenus: [],
			loginForm: {
				username: '',
				password: '',
				tableName: '',
			},
			role: '',
			roles: [],
			roles2: [],
			rules: {
				username: [
					{ required: true, message: '请输入账号', trigger: 'blur' }
				],
				password: [
					{ required: true, message: '请输入密码', trigger: 'blur' }
				]
			},
			codes: [{
				num: 1,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}, {
				num: 2,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}, {
				num: 3,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}, {
				num: 4,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}],
			flag: false,
			verifyCheck2: false,
			showPassword: false,
			indexBgUrl: '',
			// 眼睛跟随鼠标相关数据
			leftPupilStyle: { transform: 'translate(0px, 0px)' },
			rightPupilStyle: { transform: 'translate(0px, 0px)' },
		}
	},
	components: {
	},
	created() {
		this.$http.get('config/info?name=fLoginBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.roleMenus = menu.list()
		for(let item in this.roleMenus) {
			if(this.roleMenus[item].hasFrontLogin=='是') {
				this.roles.push(this.roleMenus[item]);
			}
			if(this.roleMenus[item].hasFrontRegister=='是') {
				this.roles2.push(this.roleMenus[item]);
			}
		}

	},
	mounted() {
	},
	//方法集合
	methods: {
		// 眼睛跟随鼠标
		onMouseMove(e) {
			this.movePupil(e, this.$refs.leftEye, 'leftPupilStyle')
			this.movePupil(e, this.$refs.rightEye, 'rightPupilStyle')
		},
		movePupil(e, eyeEl, styleProp) {
			if (!eyeEl) return
			const rect = eyeEl.getBoundingClientRect()
			const eyeCenterX = rect.left + rect.width / 2
			const eyeCenterY = rect.top + rect.height / 2
			const dx = e.clientX - eyeCenterX
			const dy = e.clientY - eyeCenterY
			const angle = Math.atan2(dy, dx)
			const dist = Math.min(Math.sqrt(dx * dx + dy * dy), 12)
			const x = Math.cos(angle) * dist
			const y = Math.sin(angle) * dist
			this[styleProp] = { transform: `translate(${x}px, ${y}px)` }
		},
		randomString() {
			var len = 4;
			var chars = [
				'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k',
				'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v',
				'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G',
				'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
				'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '0', '1', '2',
				'3', '4', '5', '6', '7', '8', '9'
			]
			var colors = ['0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f']
			var sizes = ['14', '15', '16', '17', '18']

			var output = []
			for (var i = 0; i < len; i++) {
				// 随机验证码
				var key = Math.floor(Math.random() * chars.length)
				this.codes[i].num = chars[key]
				// 随机验证码颜色
				var code = '#'
				for (var j = 0; j < 6; j++) {
					var key = Math.floor(Math.random() * colors.length)
					code += colors[key]
				}
				this.codes[i].color = code
				// 随机验证码方向
				var rotate = Math.floor(Math.random() * 45)
				var plus = Math.floor(Math.random() * 2)
				if (plus == 1) rotate = '-' + rotate
				this.codes[i].rotate = 'rotate(' + rotate + 'deg)'
				// 随机验证码字体大小
				var size = Math.floor(Math.random() * sizes.length)
				this.codes[i].size = sizes[size] + 'px'
			}
		},
		getCurrentRow(row) {
			this.role = row.roleName;
		},
		submitForm(formName) {
			if(this.loginType==1) {
				if (this.roles.length!=1) {
					if (!this.role) {
						this.$message.error("请选择登录用户类型");
						return false;
					}
				} else {
					this.role = this.roles[0].roleName;
					this.loginForm.tableName = this.roles[0].tableName;
				}
				if (!this.loginForm.username) {
					this.$message.error("请输入用户名");
					return;
				}
				if (!this.loginForm.password) {
					this.$message.error("请输入密码");
					return;
				}
			}

			this.loginPost(formName)
		},
		loginPost(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					this.$http.get(`${this.loginForm.tableName}/login`, {params: this.loginForm}).then(res => {
						if (res.data.code === 0) {
							localStorage.setItem('frontToken', res.data.token);
							localStorage.setItem('UserTableName', this.loginForm.tableName);
							localStorage.setItem('username', this.loginForm.username);
							localStorage.setItem('frontSessionTable', this.loginForm.tableName);
							localStorage.setItem('frontRole', this.role);
							localStorage.setItem('keyPath', 0);
							this.$router.push('/');
							this.$message({
								message: '登录成功',
								type: 'success',
								duration: 1500,
							});
						}
						else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	/* 浮动装饰圆动画 */
	@keyframes floatUp {
		0% { transform: translateY(0) scale(1); opacity: 0.18; }
		50% { transform: translateY(-30px) scale(1.08); opacity: 0.28; }
		100% { transform: translateY(0) scale(1); opacity: 0.18; }
	}
	.login-container {
		background: linear-gradient(135deg, #e8f4fd 0%, #f0f4ff 50%, #fdf2f8 100%);
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		position: relative;
		overflow: hidden;
		/* 浮动装饰圆 */
		.deco-circle {
			position: absolute;
			border-radius: 50%;
			opacity: 0.18;
			animation: floatUp 6s ease-in-out infinite;
			pointer-events: none;
		}
		.deco-circle1 {
			width: 260px; height: 260px;
			background: #a8d8ea;
			top: -60px; left: -80px;
			animation-delay: 0s;
		}
		.deco-circle2 {
			width: 180px; height: 180px;
			background: #c3bef7;
			bottom: 60px; right: -40px;
			animation-delay: 2s;
		}
		.deco-circle3 {
			width: 120px; height: 120px;
			background: #fbc2eb;
			top: 50%; left: 60%;
			animation-delay: 4s;
		}
		.login_form {
			border: none;
			border-radius: 24px;
			padding: 0;
			margin: 0 auto;
			z-index: 10;
			background: rgba(255,255,255,0.85);
			backdrop-filter: blur(12px);
			box-shadow: 0 8px 32px rgba(100,130,180,0.13);
			display: flex;
			width: 900px;
			min-height: 460px;
			overflow: hidden;
			/* 左侧创意区 */
			.login-left {
				width: 40%;
				background: linear-gradient(160deg, #6a9bd8 0%, #8bb5e0 100%);
				display: flex;
				flex-direction: column;
				align-items: center;
				justify-content: center;
				padding: 40px 30px;
				.welcome-text {
					color: #fff;
					font-size: 32px;
					font-weight: 700;
					letter-spacing: 2px;
					margin-bottom: 6px;
				}
				.welcome-sub {
					color: rgba(255,255,255,0.85);
					font-size: 15px;
					letter-spacing: 4px;
					margin-bottom: 30px;
				}
				.welcome-tip {
					color: rgba(255,255,255,0.7);
					font-size: 13px;
					margin-top: 18px;
					letter-spacing: 1px;
				}
				/* 眼睛容器 */
				.eyes-container {
					.face {
						width: 140px;
						height: 140px;
						background: #fff;
						border-radius: 50%;
						display: flex;
						flex-wrap: wrap;
						align-items: center;
						justify-content: center;
						position: relative;
						box-shadow: 0 4px 20px rgba(0,0,0,0.08);
						.eye {
							width: 38px;
							height: 38px;
							background: #eef3f9;
							border-radius: 50%;
							display: flex;
							align-items: center;
							justify-content: center;
							margin: 0 10px;
							position: relative;
							.pupil {
								width: 16px;
								height: 16px;
								background: #3a3a5c;
								border-radius: 50%;
								transition: transform 0.08s ease-out;
								position: relative;
								&::after {
									content: '';
									position: absolute;
									width: 5px;
									height: 5px;
									background: #fff;
									border-radius: 50%;
									top: 2px;
									right: 2px;
								}
							}
						}
						.mouth {
							width: 20px;
							height: 10px;
							border-bottom: 3px solid #c0c8d4;
							border-radius: 0 0 50% 50%;
							position: absolute;
							bottom: 35px;
							left: 50%;
							transform: translateX(-50%);
						}
					}
				}
			}
			/* 右侧表单区 */
			.login_form2 {
				width: 60%;
				padding: 50px 44px 40px;
				display: flex;
				flex-direction: column;
				justify-content: center;
				.login-title {
					padding: 0;
					margin: 0 0 30px 0;
					color: #2c3e6b;
					font-weight: 700;
					font-size: 24px;
					line-height: 1.5;
					text-align: left;
				}
				.list-item {
					margin: 0 0 20px;
					display: flex;
					width: 100%;
					align-items: center;
					.lable {
						color: #5a6a8a;
						width: 70px;
						font-size: 15px;
						line-height: 44px;
						text-align: right;
					}
					input {
						border: 1px solid #dce3ed;
						border-radius: 10px;
						padding: 0 16px;
						box-shadow: none;
						color: #333;
						flex: 1;
						background: #f5f8fc;
						font-size: 15px;
						height: 46px;
						outline: none;
						transition: border-color 0.25s;
					}
					input:focus {
						border-color: #6a9bd8;
						background: #fff;
					}
					.password-box {
						flex: 1;
						display: flex;
						position: relative;
						align-items: center;
						input {
							border: 1px solid #dce3ed;
							border-radius: 10px;
							padding: 0 40px 0 16px;
							box-shadow: none;
							color: #333;
							flex: 1;
							background: #f5f8fc;
							font-size: 15px;
							height: 46px;
							outline: none;
							transition: border-color 0.25s;
						}
						input:focus {
							border-color: #6a9bd8;
							background: #fff;
						}
						.iconfont {
							cursor: pointer;
							z-index: 1;
							color: #8899b0;
							top: 0;
							font-size: 16px;
							line-height: 46px;
							position: absolute;
							right: 14px;
						}
					}
					input::placeholder {
						color: #b0bac8;
						font-size: 14px;
					}
				}
				.list-type {
					flex: 1;
					width: 100%;
					line-height: 46px;
					height: 46px;
					::v-deep .el-radio__input .el-radio__inner {
						background: #fff;
						border-color: #b0bac8;
					}
					::v-deep .el-radio__input.is-checked .el-radio__inner {
						background: #6a9bd8;
						border-color: #6a9bd8;
					}
					::v-deep .el-radio__label {
						color: #444;
						font-size: 15px;
					}
					::v-deep .el-radio__input.is-checked+.el-radio__label {
						color: #6a9bd8;
						font-size: 15px;
					}
				}
				.list-btn {
					padding: 0;
					margin: 18px auto 0;
					align-content: center;
					display: flex;
					width: 100%;
					justify-content: center;
					align-items: center;
					flex-wrap: wrap;
					text-align: center;
					.login_btn {
						border: 0;
						cursor: pointer;
						padding: 0 20px;
						margin: 0 auto 18px auto;
						color: #fff;
						display: inline-block;
						font-size: 18px;
						line-height: 48px;
						transition: all 0.3s;
						border-radius: 10px;
						outline: none;
						background: linear-gradient(135deg, #6a9bd8 0%, #8bb5e0 100%);
						width: 100%;
						min-width: 120px;
						height: 48px;
						letter-spacing: 6px;
						box-shadow: 0 4px 14px rgba(106,155,216,0.3);
					}
					.login_btn:hover {
						transform: translateY(-2px);
						box-shadow: 0 6px 20px rgba(106,155,216,0.4);
					}
					.list-btn2 {
						padding: 0;
						margin: 0;
						display: flex;
						width: 100%;
						justify-content: center;
						align-items: center;
						flex-wrap: wrap;
						text-align: center;
						.register_btn {
							cursor: pointer;
							padding: 0;
							margin: 0 10px 10px 0;
							color: #6a9bd8;
							display: inline-block;
							text-decoration: none;
							font-size: 15px;
							line-height: 36px;
							border-radius: 2px;
							background: none;
							transition: color 0.3s;
						}
						.register_btn:hover {
							color: #4a7fba;
						}
						.resetpwd_btn {
							cursor: pointer;
							margin: 0 0 10px 0;
							color: #6a9bd8;
							display: inline-block;
							font-size: 15px;
							text-align: center;
						}
						.resetpwd_btn:hover {
							color: #4a7fba;
						}
					}
				}
			}
		}
	}
</style>
