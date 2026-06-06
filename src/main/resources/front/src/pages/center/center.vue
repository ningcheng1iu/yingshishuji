<template>
	<div class="center-preview">
		<!-- 顶部背景 -->
		<div class="center-header-bg"></div>

		<!-- 用户信息卡片 -->
		<div class="user-info-card">
			<div class="avatar-wrapper">
				<img :src="sessionForm.touxiang?baseUrl + sessionForm.touxiang:require('@/assets/avator.png')" class="avatar">
				<div class="status-indicator"></div>
			</div>
			<div class="user-details">
				<h2 class="user-name">{{ sessionForm.yonghuxingming || '用户' }}</h2>
				<p class="user-account">@{{ sessionForm.yonghuzhanghao }}</p>
				<p class="user-signature" v-if="sessionForm.gerenqianming">{{ sessionForm.gerenqianming }}</p>
				<div class="level-section">
					<div class="level-info">
						<span class="level-label" :class="levelColorClass">Lv.{{ userLevel }}</span>
						<span class="exp-progress">{{ userExp }}/{{ expForNextLevel }}</span>
					</div>
					<div class="exp-bar">
						<div class="exp-fill" :style="{width: expProgressPercent + '%'}"></div>
					</div>
				</div>
			</div>
			<div class="user-actions">
				<button class="action-btn sign-btn" :class="{signed: hasSignedToday}" @click="handleSignIn" :disabled="hasSignedToday">
					<span class="icon">🎯</span>
					<span>{{ hasSignedToday ? '已签到' : '签到' }}</span>
				</button>
				<button class="action-btn edit-btn" @click="showEditModal = true">
					<span class="icon iconfont icon-xiugai17"></span>
					<span>编辑资料</span>
				</button>
			</div>
		</div>

		<!-- 统计数据卡片 -->
		<div class="stats-section">
			<div class="stats-grid">
				<div class="stat-card" @click="goToMyBooks">
					<div class="stat-icon">📚</div>
					<div class="stat-value">{{ userStats.books }}</div>
					<div class="stat-label">发布书籍</div>
				</div>
				<div class="stat-card" @click="goToMyForum">
					<div class="stat-icon">💬</div>
					<div class="stat-value">{{ userStats.forums }}</div>
					<div class="stat-label">发布帖子</div>
				</div>
				<div class="stat-card" @click="goToThumbsup">
					<div class="stat-icon">👍</div>
					<div class="stat-value">{{ userStats.thumbsup }}</div>
					<div class="stat-label">我的点赞</div>
				</div>
				<div class="stat-card" @click="goToHistory">
					<div class="stat-icon">👀</div>
					<div class="stat-value">{{ userStats.history }}</div>
					<div class="stat-label">浏览历史</div>
				</div>
			</div>
		</div>

		<!-- 我的收藏 -->
		<div class="collection-section">
			<div class="section-header">
				<h3 class="section-title">
					<span class="icon">⭐</span>
					<span>我的收藏</span>
				</h3>
				<a href="javascript:void(0)" class="section-more" @click="goToCollection">查看全部</a>
			</div>
			<div class="collection-books" v-if="collectionBooks.length">
				<div v-for="book in collectionBooks" :key="book.id" class="collection-book-card" @click="goToBookDetail(book)">
					<div class="book-cover-wrapper">
						<img :src="baseUrl + (book.tushutupian?book.tushutupian.split(',')[0]:'')" alt="封面">
						<div class="score-badge" :class="getScoreClass(book.totalscore)">
							<span class="star">★</span>
							<span>{{ book.totalscore || '0' }}</span>
						</div>
					</div>
					<div class="book-content">
						<h4 class="book-title">{{ book.shujimingcheng }}</h4>
						<p class="book-author">{{ book.zuozhe || '未知作者' }}</p>
						<div class="book-stats">
							<span><i class="icon iconfont icon-chakan2"></i> {{ book.clicknum }}</span>
							<span><i class="icon iconfont icon-zan10"></i> {{ book.thumbsupnum }}</span>
						</div>
					</div>
				</div>
			</div>
			<div class="empty-state" v-else>
				<div class="empty-icon">❤️</div>
				<p>暂无收藏书籍</p>
				<button class="empty-btn" @click="goToBooks">去收藏</button>
			</div>
		</div>

		<!-- 最近浏览 -->
		<div class="recent-section">
			<div class="section-header">
				<h3 class="section-title">
					<span class="icon">📖</span>
					<span>最近浏览</span>
				</h3>
				<a href="javascript:void(0)" class="section-more" @click="goToHistory">查看全部</a>
			</div>
			<div class="recent-books" v-if="recentBooks.length">
				<div v-for="book in recentBooks" :key="book.id" class="recent-book-item" @click="goToBookDetail(book)">
					<div class="book-cover">
						<img :src="baseUrl + (book.tushutupian?book.tushutupian.split(',')[0]:'')" alt="封面">
					</div>
					<div class="book-info">
						<h4 class="book-title">{{ book.shujimingcheng }}</h4>
						<p class="book-author">{{ book.zuozhe || '未知作者' }}</p>
						<p class="book-category">{{ book.shujifenlei }}</p>
					</div>
					<div class="book-score">
						<span class="star">★</span>
						<span>{{ book.totalscore || '0' }}</span>
					</div>
				</div>
			</div>
			<div class="empty-state" v-else>
				<div class="empty-icon">📚</div>
				<p>暂无浏览记录</p>
				<button class="empty-btn" @click="goToBooks">去逛逛</button>
			</div>
		</div>

		<!-- 编辑资料弹窗 -->
		<el-dialog title="编辑资料" :visible.sync="showEditModal" width="600px" center>
			<el-tabs v-model="editTab" type="card">
				<el-tab-pane label="个人信息" name="info">
					<el-form class="edit-form" ref="sessionForm" :model="sessionForm" :rules="rules" label-width="120px">
						<el-form-item label="用户账号" prop="yonghuzhanghao">
							<el-input v-model="sessionForm.yonghuzhanghao" placeholder="用户账号" :disabled="ro.yonghuzhanghao"></el-input>
						</el-form-item>
						<el-form-item label="用户姓名" prop="yonghuxingming">
							<el-input v-model="sessionForm.yonghuxingming" placeholder="用户姓名" :disabled="ro.yonghuxingming"></el-input>
						</el-form-item>
						<el-form-item label="头像" prop="touxiang">
							<file-upload
								tip="点击上传头像"
								action="file/upload"
								:limit="1"
								:multiple="true"
								:fileUrls="sessionForm.touxiang?sessionForm.touxiang:''"
								@change="yonghutouxiangHandleAvatarSuccess"
								></file-upload>
						</el-form-item>
						<el-form-item label="性别" prop="xingbie">
							<el-select filterable v-model="sessionForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
								<el-option v-for="(item, index) in dynamicProp.xingbie" :key="index" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
						<el-form-item label="联系方式" prop="lianxifangshi">
							<el-input v-model="sessionForm.lianxifangshi" placeholder="联系方式" :disabled="ro.lianxifangshi"></el-input>
						</el-form-item>
						<el-form-item label="书籍分类" prop="shujifenlei">
								<el-select filterable v-model="sessionForm.shujifenlei" placeholder="请选择书籍分类" :disabled="ro.shujifenlei">
									<el-option v-for="(item, index) in dynamicProp.shujifenlei" :key="index" :label="item" :value="item"></el-option>
								</el-select>
							</el-form-item>
							<el-form-item label="个人签名" prop="gerenqianming">
								<el-input v-model="sessionForm.gerenqianming" placeholder="请输入个人签名" :disabled="ro.gerenqianming"></el-input>
							</el-form-item>
						</el-form>
				</el-tab-pane>
				<el-tab-pane label="修改密码" name="password">
					<el-form class="edit-form" ref="passwordForm" :model="passwordForm" :rules="passwordRules" label-width="120px">
						<el-form-item label="原密码" prop="password">
							<el-input type="password" v-model="passwordForm.password" placeholder="原密码"></el-input>
						</el-form-item>
						<el-form-item label="新密码" prop="newpassword">
							<el-input type="password" v-model="passwordForm.newpassword" placeholder="新密码"></el-input>
						</el-form-item>
						<el-form-item label="确认密码" prop="repassword">
							<el-input type="password" v-model="passwordForm.repassword" placeholder="确认密码"></el-input>
						</el-form-item>
					</el-form>
				</el-tab-pane>
			</el-tabs>
			<div slot="footer" class="dialog-footer">
				<el-button @click="showEditModal = false">取消</el-button>
				<el-button type="primary" @click="saveEdit">保存</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	import config from '@/config/config';
	import menu from '@/config/menu';
	import Vue from 'vue';
	export default {
		//数据集合
		data() {
			return {
				title: '个人中心',
				title2: '个人中心',
				showActive: '',
				activeName: '个人中心',
				baseUrl: config.baseUrl,
				sessionForm: {},
				ro: {},
				passwordForm: {},
				psdType: '1',
				passwordRules: {
					password: [
						{
							required: true,
							message: "密码不能为空",
							trigger: "blur"
						}
					],
					newpassword: [
						{
							required: true,
							message: "新密码不能为空",
							trigger: "blur"
						}
					],
					repassword: [
						{
							required: true,
							message: "确认密码不能为空",
							trigger: "blur"
						}
					]
				},
				rules: {},
				menuList: [],
				disabled: false,
				uploadUrl: config.baseUrl + 'file/upload',
				imageUrl: '',
				headers: {Token: localStorage.getItem('frontToken')},
				userTableName: localStorage.getItem('UserTableName'),
				dynamicProp: {},
				sensitiveWordsArr: [],
				// 新增数据
			showEditModal: false,
			editTab: 'info',
			userStats: {
			books: 0,
			forums: 0,
			thumbsup: 0,
			history: 0
		},
			recentBooks: [],
			collectionBooks: []
		}
		},
		async created() {
			if ('yonghu' == this.userTableName) {
				this.$set(this.sessionForm, 'yonghuzhanghao', null);
				this.$set(this.sessionForm, 'mima', null);
				this.$set(this.sessionForm, 'yonghuxingming', null);
				this.$set(this.sessionForm, 'touxiang', null);
				this.$set(this.sessionForm, 'xingbie', null);
				this.$set(this.sessionForm, 'lianxifangshi', null);
				this.$set(this.sessionForm, 'shujifenlei', null);
				this.$set(this.sessionForm, 'gerenqianming', null);
				this.$set(this.sessionForm, 'status', null);

				this.$set(this.rules, 'yonghuzhanghao', [{ required: true, message: '请输入用户账号', trigger: 'blur' }]);
				this.$set(this.rules, 'mima', [{ required: true, message: '请输入密码', trigger: 'blur' }]);
				this.$set(this.rules, 'yonghuxingming', [{ required: true, message: '请输入用户姓名', trigger: 'blur' }]);
				this.$set(this.rules, 'lianxifangshi', [{ required: false, validator: this.$validate.isMobile, trigger: 'blur' }]);
				this.$set(this.rules, 'status', [{ required: false, validator: this.$validate.isIntNumer, trigger: 'blur' }]);
				this.ro = {
					yonghuzhanghao: true,
					mima: false,
					yonghuxingming: false,
					touxiang: false,
					xingbie: false,
					lianxifangshi: false,
					shujifenlei: false,
					gerenqianming: false,
					status: false,
				}
			}

			this.init();
			await this.$http.get(`${localStorage.getItem('UserTableName')}/session`, {emulateJSON: true}).then(res => {
				if (res.data.code == 0) {
					this.sessionForm = res.data.data;
					// 获取用户统计数据
				this.getUserStats();
					// 获取最近浏览
					this.getRecentBooks();
					// 获取收藏书籍
					this.getCollectionBooks();
				}
			});
		},
		//计算属性
			computed: {
				// 获取用户等级
				userLevel() {
					return this.sessionForm.dengji || 1;
				},
				// 获取用户经验
				userExp() {
					return this.sessionForm.jingyan || 10;
				},
				// 判断今天是否已签到
				hasSignedToday() {
					return this.sessionForm.qiandaoriqi === new Date().toISOString().split('T')[0];
				},
				// 获取等级颜色类（每5级变一个颜色）
				levelColorClass() {
					const level = this.userLevel;
					if (level >= 21) return 'level-legendary';
					if (level >= 16) return 'level-mythic';
					if (level >= 11) return 'level-epic';
					if (level >= 6) return 'level-rare';
					return 'level-common';
				},
				// 计算升级所需经验（等级数 * 10）
			expForNextLevel() {
				return this.userLevel * 10;
			},
				// 计算经验进度百分比
				expProgressPercent() {
					return Math.min((this.userExp / this.expForNextLevel) * 100, 100);
				}
			},
		//方法集合
		methods: {
			init() {
				if ('yonghu' == this.userTableName) {
					this.dynamicProp.xingbie = '男,女'.split(',');
					this.$http.get('option/shujifenlei/shujifenlei', {}).then(res => {
						if (res.data.code == 0) {
						  this.dynamicProp.shujifenlei = res.data.data;
						}
					});
				}
				this.getSensitiveWords()
			},
			// 获取用户统计数据
			// 签到
			handleSignIn() {
				if (this.hasSignedToday) {
					this.$message.info('今天已经签到过了');
					return;
				}
				// 调用后端签到接口
				this.$http.post('yonghu/qiandao').then(res => {
					if (res.data.code == 0) {
						this.$message.success(res.data.msg);
						// 更新用户信息
						this.sessionForm = res.data.data;
					} else {
						this.$message.error(res.data.msg);
					}
				});
			},
			getUserStats() {
				// 获取用户发布的书籍数量（传入当前用户账号进行过滤）
				this.$http.get('shujixinxi/list', {params: {page: 1, limit: 1, yonghuzhanghao: this.sessionForm.yonghuzhanghao}}).then(res => {
					if (res.data.code == 0) {
						this.userStats.books = res.data.data.total || 0;
					}
				});
				// 获取用户发布的帖子数量
      this.$http.get('forum/list', {params: {
          page: 1,
          limit: 1,
          centerType: 1,
          userid: Number(localStorage.getItem('frontUserid'))
        }}).then(res => {
        if (res.data.code == 0) {
          this.userStats.forums = res.data.data.total || 0;
        }
      });
				// 获取点赞数量
					this.$http.get('storeup/list', {params: {page: 1, limit: 1, type: 21}}).then(res => {
						if (res.data.code == 0) {
							this.userStats.thumbsup = res.data.data.total || 0;
						}
					});
				// 获取浏览历史数量
				this.$http.get('storeup/list', {params: {page: 1, limit: 1, type: 51}}).then(res => {
					if (res.data.code == 0) {
						this.userStats.history = res.data.data.total || 0;
					}
				});
			},
			// 获取最近浏览
		getRecentBooks() {
			if (!this.sessionForm.yonghuzhanghao) return;
			this.$http.get('storeup/list', {params: {page: 1, limit: 5, type: 51, yonghuzhanghao: this.sessionForm.yonghuzhanghao}}).then(res => {
				if (res.data.code == 0) {
					const list = res.data.data.list;
					if (list && list.length > 0) {
						const bookIds = list.map(item => item.refid).filter(id => id).join(',');
							if (bookIds) {
								this.$http.get('shujixinxi/list', {params: {ids: bookIds}}).then(res2 => {
									if (res2.data.code == 0) {
										this.recentBooks = res2.data.data.list || [];
									}
								});
							} else {
								this.recentBooks = [];
							}
						} else {
							this.recentBooks = [];
						}
					}
				});
			},
			// 获取收藏书籍
		getCollectionBooks() {
			if (!this.sessionForm.yonghuzhanghao) return;
			this.$http.get('storeup/list', {params: {page: 1, limit: 3, type: 1, yonghuzhanghao: this.sessionForm.yonghuzhanghao}}).then(res => {
				if (res.data.code == 0) {
					const list = res.data.data.list;
					if (list && list.length > 0) {
						const bookIds = list.map(item => item.refid).filter(id => id).join(',');
							if (bookIds) {
								this.$http.get('shujixinxi/list', {params: {ids: bookIds}}).then(res2 => {
									if (res2.data.code == 0) {
										this.collectionBooks = res2.data.data.list || [];
									}
								});
							} else {
								this.collectionBooks = [];
							}
						} else {
							this.collectionBooks = [];
						}
					}
				});
			},
			// 跳转我的书籍
			goToMyBooks() {
				this.$router.push('/index/shujixinxi?centerType=1');
			},
			// 跳转我的帖子
			goToMyForum() {
				this.$router.push('/index/myForumList');
			},
			// 跳转我的收藏
		goToCollection() {
			localStorage.setItem('storeupType', 1);
			this.$router.push('/index/storeup');
		},
		// 跳转浏览历史
		goToHistory() {
			localStorage.setItem('storeupType', 51);
			this.$router.push('/index/storeup');
		},
		// 跳转我的点赞
		goToThumbsup() {
			localStorage.setItem('storeupType', 21);
			this.$router.push('/index/storeup');
		},
			// 保存编辑
			saveEdit() {
				if (this.editTab === 'info') {
					// 保存个人信息
					if (this.sessionForm.touxiang) {
						this.sessionForm.touxiang = this.sessionForm.touxiang.replace(new RegExp(this.$config.baseUrl, 'g'), '');
					}
					this.$refs['sessionForm'].validate((valid) => {
						if (valid) {
							this.$http.post(this.userTableName + '/update', this.sessionForm).then(res => {
								if (res.data.code == 0) {
									this.setSession();
									this.showEditModal = false;
									this.$message({ message: '更新成功', type: 'success', duration: 1500 });
								}
							});
						} else {
							return false;
						}
					});
				} else {
					// 修改密码
					this.updatePassword();
				}
			},
			// 跳转到书籍详情
			goToBookDetail(book) {
				this.$router.push({path: '/index/shujixinxiDetail', query: {id: book.id}});
			},
			// 跳转到书籍列表
			goToBooks() {
				this.$router.push('/index/shujixinxi');
			},
			// 获取评分样式
			getScoreClass(score) {
				score = Number(score) || 0;
				if (score >= 4.5) return 'score-excellent';
				if (score >= 4.0) return 'score-good';
				if (score >= 3.0) return 'score-medium';
				return 'score-low';
			},
			getSensitiveWords(){
				this.$http.get('sensitivewords/detail/1').then(rs=>{
					this.sensitiveWordsArr = rs.data.data.content.split(',')
				})
			},
			setSession(){
				localStorage.setItem('sessionForm',JSON.stringify(this.sessionForm))
			},
			onSubmit(formName) {
				if(`yonghu` == this.userTableName && this.sessionForm.touxiang!=null){
					this.sessionForm.touxiang = this.sessionForm.touxiang.replace(new RegExp(this.$config.baseUrl,"g"),"");
				}
				this.$refs[formName].validate((valid) => {
					if (valid) {
						this.$http.post(this.userTableName + '/update', this.sessionForm).then(res => {
							if (res.data.code == 0) {
								this.setSession()
								this.$message({
									message: '更新成功',
									type: 'success',
									duration: 1500
								});
							}
						});
					} else {
						return false;
					}
				});
			},
			yonghutouxiangHandleAvatarSuccess(fileUrls) {
				this.sessionForm.touxiang = fileUrls;
			},
			handleClick(name) {
							if (name === '个人中心') {
								this.showEditModal = true;
								this.editTab = 'info';
							} else if (name === '修改密码') {
								this.showEditModal = true;
								this.editTab = 'password';
								this.passwordForm = { password: '', newpassword: '', repassword: '' };
							}
						},
						async updatePassword(fromModal = true){
				this.$refs["passwordForm"].validate(async valid => {
					if (valid) {
						var password = "";
						this.passwordForm.newpassword = this.passwordForm.newpassword.trim()
						this.passwordForm.repassword = this.passwordForm.repassword.trim()
						if (this.sessionForm.mima) {
							password = this.sessionForm.mima;
						} else if (this.sessionForm.password) {
							password = this.sessionForm.password;
						}
						if (this.userTableName == 'yonghu') {
						}
						if (this.passwordForm.password != password) {
							this.$message.error("原密码错误");
							return;
						}
						if (this.passwordForm.newpassword != this.passwordForm.repassword) {
							this.$message.error("两次密码输入不一致");
							return;
						}
						if (this.passwordForm.newpassword == this.passwordForm.password) {
							this.$message.error("新密码与原密码相同！");
							return;
						}
						this.sessionForm.password = this.passwordForm.newpassword;
						this.sessionForm.mima = this.passwordForm.newpassword;
						this.$http.post(`${this.userTableName}/update`,this.sessionForm).then(({data})=>{
							if (data && data.code === 0) {
														this.$message({
															message: "修改密码成功,下次登录系统生效",
															type: "success",
															duration: 1500,
															onClose: () => {
															}
														});
														this.setSession();
														if (fromModal) {
															this.showEditModal = false;
														}
													} else {
														this.$message.error(data.msg);
													}
												});
											}
										})
									},
									logout() {
									localStorage.clear();
									Vue.http.headers.common['Token'] = "";
									this.$router.push('/index/home');
									localStorage.setItem('keyPath', '0');
									this.$message({
										message: '登出成功',
										type: 'success',
										duration: 1500,
									});
								},
							}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.center-preview {
		padding: 0 10%;
		margin: 0 auto;
		background: #f5f8fc;
		min-height: 100vh;
		position: relative;

		// 顶部渐变背景
		.center-header-bg {
			position: absolute;
			top: 0;
			left: 0;
			width: 100%;
			height: 280px;
			background: linear-gradient(135deg, #6a9bd8 0%, #8bb8e8 50%, #7baed8 100%);
			background-size: 200% 200%;
			animation: gradientShift 8s ease infinite;
		}

		@keyframes gradientShift {
			0% { background-position: 0% 50%; }
			50% { background-position: 100% 50%; }
			100% { background-position: 0% 50%; }
		}

		// 用户信息卡片
		.user-info-card {
			position: relative;
			z-index: 10;
			margin: 60px auto 30px;
			padding: 40px 30px;
			background: #fff;
			border-radius: 20px;
			box-shadow: 0 8px 32px rgba(106,155,216,0.15);
			display: flex;
			align-items: center;
			flex-wrap: wrap;
			gap: 24px;

			.avatar-wrapper {
				position: relative;
				flex-shrink: 0;

				.avatar {
					width: 120px;
					height: 120px;
					border-radius: 50%;
					object-fit: cover;
					border: 4px solid #fff;
					box-shadow: 0 4px 20px rgba(0,0,0,0.1);
				}

				.status-indicator {
					position: absolute;
					bottom: 8px;
					right: 8px;
					width: 18px;
					height: 18px;
					border-radius: 50%;
					background: #4CAF50;
					border: 3px solid #fff;
				}
			}

			.user-details {
				flex: 1;
				min-width: 200px;

				.user-name {
					margin: 0 0 8px;
					font-size: 26px;
					font-weight: 700;
					color: #2c3e6b;
				}

				.user-account {
						margin: 0 0 8px;
						font-size: 14px;
						color: #8899b0;
					}

					.user-signature {
						margin: 0 0 12px;
						font-size: 14px;
						color: #6a9bd8;
						font-style: italic;
					}

				.level-section {
						margin-top: 12px;
						
						.level-info {
							display: flex;
							align-items: center;
							gap: 10px;
							margin-bottom: 6px;
							
							.level-label {
								padding: 3px 12px;
								border-radius: 14px;
								font-size: 12px;
								font-weight: 600;
								color: #fff;
								transition: all 0.3s ease;
								
								&.level-common {
									background: linear-gradient(135deg, #9E9E9E, #BDBDBD);
								}
								&.level-rare {
									background: linear-gradient(135deg, #2196F3, #64B5F6);
								}
								&.level-epic {
									background: linear-gradient(135deg, #9C27B0, #CE93D8);
								}
								&.level-mythic {
									background: linear-gradient(135deg, #FF5722, #FF8A65);
								}
								&.level-legendary {
									background: linear-gradient(135deg, #FFD700, #FFA000);
									box-shadow: 0 0 12px rgba(255, 215, 0, 0.4);
								}
							}
							
							.exp-progress {
								font-size: 12px;
								color: #8899b0;
							}
						}
						
						.exp-bar {
							height: 6px;
							background: #e8edf3;
							border-radius: 3px;
							overflow: hidden;
							
							.exp-fill {
								height: 100%;
								background: linear-gradient(90deg, #FFD700, #FFA500);
								border-radius: 3px;
								transition: width 0.3s ease;
							}
						}
					}
					
					.user-tags {
						.tag {
							padding: 4px 12px;
							background: rgba(106,155,216,0.1);
							border-radius: 20px;
							font-size: 13px;
							color: #6a9bd8;
						}
					}
				}

			.user-actions {
				display: flex;
				align-items: center;
				justify-content: flex-end;
				gap: 16px;
				padding-left: 20px;
				
				.action-btn {
					display: flex;
					align-items: center;
					justify-content: center;
					gap: 6px;
					padding: 12px 28px;
					border: none;
					border-radius: 25px;
					font-size: 14px;
					font-weight: 500;
					cursor: pointer;
					transition: all 0.3s;
					height: 44px;
					min-width: 100px;
				}
				
				.sign-btn {
					background: linear-gradient(135deg, #FFD700, #FFA500);
					color: #fff;
					
					&:hover:not(.signed) {
						transform: translateY(-2px);
						box-shadow: 0 4px 16px rgba(255,215,0,0.3);
					}
					
					&.signed {
						background: #e8edf3;
						color: #8899b0;
						cursor: not-allowed;
					}
				}
				
				.edit-btn {
					background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
					color: #fff;
					
					&:hover {
						transform: translateY(-2px);
						box-shadow: 0 4px 16px rgba(106,155,216,0.3);
					}
				}
			}
		}

		// 统计数据卡片
		.stats-section {
			position: relative;
			z-index: 10;
			margin-bottom: 30px;

			.stats-grid {
				display: grid;
				grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
				gap: 16px;
			}

			.stat-card {
				background: #fff;
				border-radius: 16px;
				padding: 24px;
				text-align: center;
				cursor: pointer;
				transition: all 0.35s ease;
				border: 1px solid #e8edf3;

				&:hover {
					transform: translateY(-4px);
					box-shadow: 0 8px 24px rgba(106,155,216,0.12);
					border-color: #c0d8ef;
				}

				.stat-icon {
					font-size: 36px;
					margin-bottom: 12px;
				}

				.stat-value {
					font-size: 28px;
					font-weight: 700;
					color: #2c3e6b;
					margin-bottom: 4px;
				}

				.stat-label {
					font-size: 13px;
					color: #8899b0;
				}
			}
		}

		// 最近浏览和收藏区域
		.recent-section, .collection-section {
			position: relative;
			z-index: 10;
			background: #fff;
			border-radius: 20px;
			padding: 30px;
			margin-bottom: 30px;
			box-shadow: 0 4px 16px rgba(100,130,180,0.06);

			.section-header {
				display: flex;
				justify-content: space-between;
				align-items: center;
				margin-bottom: 24px;

				.section-title {
					display: flex;
					align-items: center;
					gap: 10px;

					.icon {
						font-size: 24px;
					}

					.text {
						font-size: 20px;
						font-weight: 700;
						color: #2c3e6b;
					}
				}

				.section-more {
					font-size: 14px;
					color: #6a9bd8;
					text-decoration: none;
					transition: color 0.3s;

					&:hover {
						color: #4a8bd8;
					}
				}
			}

			.empty-state {
				text-align: center;
				padding: 40px;

				.empty-icon {
					font-size: 56px;
					margin-bottom: 16px;
				}

				p {
					color: #8899b0;
					font-size: 15px;
					margin: 0 0 20px;
				}

				.empty-btn {
					padding: 10px 30px;
					background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
					color: #fff;
					border: none;
					border-radius: 25px;
					font-size: 14px;
					cursor: pointer;
					transition: all 0.3s;

					&:hover {
						transform: translateY(-2px);
						box-shadow: 0 4px 16px rgba(106,155,216,0.3);
					}
				}
			}
		}

		// 最近浏览书籍列表
		.recent-books {
			.recent-book-item {
				display: flex;
				align-items: center;
				padding: 16px;
				border-radius: 12px;
				cursor: pointer;
				transition: all 0.3s;
				border: 1px solid #e8edf3;

				&:not(:last-child) {
					margin-bottom: 12px;
				}

				&:hover {
					background: #f8fafc;
					border-color: #c0d8ef;
				}

				.book-cover {
					width: 70px;
					height: 90px;
					border-radius: 8px;
					overflow: hidden;
					margin-right: 16px;
					flex-shrink: 0;

					img {
						width: 100%;
						height: 100%;
						object-fit: cover;
					}
				}

				.book-info {
					flex: 1;
					min-width: 0;

					.book-title {
						margin: 0 0 6px;
						font-size: 16px;
						font-weight: 600;
						color: #2c3e6b;
						overflow: hidden;
						white-space: nowrap;
						text-overflow: ellipsis;
					}

					.book-author {
						margin: 0 0 4px;
						font-size: 13px;
						color: #8899b0;
					}

					.book-category {
						font-size: 12px;
						color: #6a9bd8;
					}
				}

				.book-score {
					flex-shrink: 0;
					display: flex;
					align-items: center;
					gap: 4px;
					font-size: 16px;
					font-weight: 600;
					color: #FFB74D;

					.star {
						color: #FFB74D;
					}
				}
			}
		}

		// 收藏书籍卡片
		.collection-books {
			display: grid;
			grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
			gap: 20px;

			.collection-book-card {
				background: #fff;
				border-radius: 16px;
				overflow: hidden;
				cursor: pointer;
				transition: all 0.35s ease;
				border: 1px solid #e8edf3;

				&:hover {
					transform: translateY(-6px);
					box-shadow: 0 10px 32px rgba(106,155,216,0.15);
					border-color: #c0d8ef;
				}

				.book-cover-wrapper {
					position: relative;
					width: 100%;
					height: 260px;
					overflow: hidden;

					img {
						width: 100%;
						height: 100%;
						object-fit: cover;
						transition: transform 0.35s ease;
					}

					&:hover img {
						transform: scale(1.05);
					}

					.score-badge {
						position: absolute;
						top: 10px;
						right: 10px;
						display: flex;
						align-items: center;
						gap: 4px;
						padding: 4px 10px;
						border-radius: 15px;
						font-size: 12px;
						font-weight: 600;
						color: #fff;

						&.score-excellent {
							background: linear-gradient(135deg, #4CAF50, #66BB6A);
						}
						&.score-good {
							background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
						}
						&.score-medium {
							background: linear-gradient(135deg, #FFB74D, #FFCA28);
						}
						&.score-low {
							background: linear-gradient(135deg, #EF5350, #E53935);
						}
					}
				}

				.book-content {
					padding: 16px;

					.book-title {
						margin: 0 0 8px;
						font-size: 16px;
						font-weight: 600;
						color: #2c3e6b;
						overflow: hidden;
						white-space: nowrap;
						text-overflow: ellipsis;
					}

					.book-author {
						margin: 0 0 10px;
						font-size: 13px;
						color: #8899b0;
					}

					.book-stats {
						display: flex;
						justify-content: space-around;

						span {
							display: flex;
							align-items: center;
							gap: 4px;
							font-size: 12px;
							color: #8899b0;
						}
					}
				}
			}
		}

		// 编辑弹窗样式
		.edit-form {
			.el-form-item {
				margin-bottom: 20px;
				
				::v-deep .el-form-item__label {
					color: #5a6a8a;
					font-weight: 500;
				}
			}
			
			.el-input {
				width: 100%;
			}
			
			.el-select {
				width: 100%;
			}
		}
	}
</style>