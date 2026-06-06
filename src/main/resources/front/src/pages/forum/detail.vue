<template>
	<div class="forumdetail-preview">
		<div class="forumdetail-title">
			<div>论坛</div>
		</div>
		<div class="back_box">
			<el-button class="backBtn" size="mini" @click="backClick">
				<span class="icon iconfont icon-fanhui12"></span>
				<span class="text">返回</span>
			</el-button>
		</div>

		<el-carousel class="forumdetail-carousel" v-if="detailBanner.length" trigger="click" indicator-position="inside" arrow="hover" type="default" direction="horizontal" height="400px" :autoplay="false" :interval="3000" :loop="true">
			<el-carousel-item v-for="item in detailBanner" :key="item.id">
				<img :preview-src-list="[item]" v-if="item.substr(0,4)=='http'" :src="item" class="image">
				<img :preview-src-list="[baseUrl + item]" v-else :src="baseUrl + item" class="image">
			</el-carousel-item>
		</el-carousel>
		<div class="section-content">
			<div class="content-title">{{detail.title}}</div>
			<div class="subhead-box">
				<div class="time_item" v-if="detail.addtime">
					<span class="icon iconfont icon-shijian21"></span>
					<span class="label">发布时间：</span>
					<span class="text">{{detail.addtime.split(' ')[0]}}</span>
				</div>
				<div class="publisher_item">
					<span class="icon iconfont icon-geren16"></span>
					<span class="label">发布人：</span>
					<span class="text">{{detail.isanon==1&&detail.userid!=userid?'匿名':detail.username}}</span>
				</div>
			</div>
			<div class="content-detail ql-snow ql-editor" v-html="detail.content"></div>
			<div class="report-box" title="举报" @click="reportClick">
				<span class="icon iconfont "></span>
				<div class="report-text">举报</div>
			</div>
			<div class="comment-box">
				<div class="comment-top-box">
					<div class="comment-title">评论列表</div>
					<el-button class="pubAdd" type="primary" @click="addComment">
						<span class="icon iconfont icon-tianjia14"></span>
						<span class="text">点击评论</span>
					</el-button>
				</div>
				<div class="comment-list">
					<template v-if="commentList && commentList.length">
						<div  class="comment-item" 
							v-for="(item, index) in (showAllComments ? commentList : commentList.slice(0, 3))" 
							:key="item.id" 
							@mouseenter="commentEnter(item.id)" 
							@mouseleave="commentLeave">
							<div class="comment-user" @click="showUserCard(item.userid)">
							<img v-if="item.avatarurl" :src="baseUrl + item.avatarurl" style="cursor: pointer;">
							<img v-if="!item.avatarurl" :src="require('@/assets/touxiang.png')" style="cursor: pointer;">
							<div class="name-wrap">
									<div class="name" :class="{ 'is-own': item.userid === userid }">
										<span class="level-badge" :class="getLevelClass(item.dengji)">Lv.{{item.dengji || 1}}</span>
										{{item.username}}
										<span v-if="item.userid === userid" class="own-tag">我</span>
									</div>
									<div class="comment-time" v-if="item.addtime">{{item.addtime}}</div>
								</div>
							</div>
							<div class="comment-content ql-snow ql-editor" v-html="item.content"></div>
							<div class="comment-btn">
								<el-button class="replyBtn" v-if="showIndex==item.id&&showIndex1 == -1" @click="replyClick(item.id)">回复</el-button>
								<el-button class="delBtn" v-if="showIndex==item.id&&userid==item.userid&&showIndex1 == -1" @click="commentDel(item.id)">删除</el-button>
							</div>

							<template v-if="item.childs && item.childs.length">
								<div class="comment">
									<div class="item" v-for="items in item.childs" :key="items.id" @mouseenter="commentEnter1(items.id)" @mouseleave="commentLeave1">
										<div class="user" @click="showUserCard(items.userid)">
										<img v-if="items.avatarurl" :src="baseUrl + items.avatarurl" style="cursor: pointer;">
										<img v-if="!items.avatarurl" :src="require('@/assets/touxiang.png')" style="cursor: pointer;">
										<div class="name-wrap">
												<div class="name" :class="{ 'is-own': items.userid === userid }">
													<span class="level-badge" :class="getLevelClass(items.dengji)">Lv.{{items.dengji || 1}}</span>
													{{items.username}}
													<span v-if="items.userid === userid" class="own-tag">我</span>
												</div>
												<div class="comment-time" v-if="items.addtime">{{items.addtime}}</div>
											</div>
										</div>
										<div class="reply ql-snow ql-editor" v-html="items.content"></div>
										<div class="reply-btn">
											<el-button class="delBtn" v-if="showIndex==item.id&&userid==items.userid&&showIndex1==items.id" @click="commentDel(items.id)">删除</el-button>
										</div>
									</div>
								</div>
							</template>
						</div>
						<!-- 展开/折叠按钮 -->
						<div v-if="commentList.length > 3" class="expand-btn">
							<el-button type="text" @click="toggleComments" class="expandBtn">
								{{showAllComments ? '收起' : `查看全部(${commentList.length})`}}
							</el-button>
						</div>
					</template>
				</div>
			</div>
		</div>
		<el-dialog title="添加评论" :visible.sync="dialogFormVisible">
			<el-form :model="form" :rules="rules" ref="form">
				<el-form-item label="评论" label-width="60px" prop="content">
					<editor
						myQuillEditor="content"
						style="width: 100%"
						v-model="form.content" 
						class="editor" 
						action="file/upload">
					</editor>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addForum('form')">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="论坛举报" :visible.sync="reportVisible">
			<el-form :model="reportForm" :rules="reportRules" ref="reportForm">
				<el-form-item label="举报原因" label-width="120px" prop="reason">
					<el-input type="textarea" v-model="reportForm.reason"></el-input>
				</el-form-item>
				<el-form-item label="图片补充" label-width="120px">
					<file-upload
						tip="点击上传图片补充"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="reportForm.picture?reportForm.picture:''"
						@change="pictureUploadChange"
					></file-upload>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="reportVisible = false">取 消</el-button>
				<el-button type="primary" @click="reportSave('reportForm')">确 定</el-button>
			</div>
		</el-dialog>
		
		<!-- 用户卡片弹窗遮罩层 -->
		<div class="user-card-mask" v-if="userCardVisible" @click="hideUserCard"></div>
		
		<!-- 浮动用户卡片 -->
		<div class="user-card-popup" :class="{ show: userCardVisible }">
			<div class="user-card-inner" @click.stop>
				<!-- 关闭按钮 -->
				<button class="card-close-btn" @click="hideUserCard">
					<i class="icon iconfont icon-guanbi"></i>
				</button>
				
				<!-- 头像区域 -->
				<div class="card-avatar-section">
					<img :src="currentUserInfo && (currentUserInfo.touxiang ? baseUrl + currentUserInfo.touxiang : require('@/assets/touxiang.png'))" class="card-avatar" />
					<div class="card-online-dot" :class="{ online: isUserOnline }"></div>
				</div>
				
				<!-- 信息区域 -->
			<div class="card-info-section">
				<div class="card-username">{{ currentUserInfo && currentUserInfo.yonghuxingming }}</div>
				<div class="card-account">@{{ currentUserInfo && currentUserInfo.yonghuzhanghao }}</div>
				<div class="card-signature" v-if="currentUserInfo && currentUserInfo.gerenqianming && currentUserInfo.gerenqianming.trim()">
					{{ currentUserInfo.gerenqianming }}
				</div>
				<div class="card-signature-empty" v-else>
					暂无个性签名
				</div>
				<div class="card-level-section">
					<span class="card-level-badge">Lv.{{ currentUserInfo && (currentUserInfo.dengji || 1) }}</span>
					<span class="card-exp-info">{{ currentUserInfo && (currentUserInfo.jingyan || 0) }}/{{ getNextLevelExp(currentUserInfo && currentUserInfo.dengji || 1) }}</span>
				</div>
				<div class="card-exp-bar">
					<div class="card-exp-progress" :style="{ width: getUserExpPercent() + '%' }"></div>
				</div>
			</div>
			
			<!-- 操作按钮区域 -->
			<div class="card-actions">
				<button 
					class="action-btn" 
					:class="isFriend ? 'already-friend-btn' : 'add-friend-btn'"
					:disabled="isFriend"
					@click="!isFriend && handleAddFriend()">
					<i class="icon iconfont" :class="isFriend ? 'icon-check' : 'icon-jiahao'"></i>
					<span>{{ isFriend ? '已是好友' : '加好友' }}</span>
				</button>
			</div>
			</div>
		</div>
	</div>
</template>

<script>
	import Swiper from "swiper";
	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				id: '',
				detail: {},
				commentList: [],
				dialogFormVisible: false,
				detailBanner: [],
				form: {
					content: '',
					parentid: '',
					userid: Number(localStorage.getItem('frontUserid')),
					username: localStorage.getItem('username'),
					avatarurl: '',
				},
				userid: Number(localStorage.getItem('frontUserid')),
				editorOption: {
					modules: {
						toolbar: [
							["bold", "italic", "underline", "strike"],
							["blockquote", "code-block"],
							[{ header: 1 }, { header: 2 }],
							[{ list: "ordered" }, { list: "bullet" }],
							[{ script: "sub" }, { script: "super" }],
							[{ indent: "-1" }, { indent: "+1" }],
							[{ direction: "rtl" }],
							[{ size: ["small", false, "large", "huge"] }],
							[{ header: [1, 2, 3, 4, 5, 6, false] }],
							[{ color: [] }, { background: [] }],
							[{ font: [] }],
							[{ align: [] }],
							["clean"],
							["image", "video"]
						]
					}
				},
				rules: {
				content: [
					{ required: true, message: '请输入评论', trigger: 'blur' }
				]
			},
			showIndex: -1,
			showIndex1: -1,
			sensitiveWordsArr: [],
			showAllComments: false,
			reportVisible: false,
			// 用户卡片弹窗相关
			userCardVisible: false,
			selectedUserId: null,
			currentUserInfo: null,
			isUserOnline: false,
			isFriend: false,
				reportForm: {
					forumid: '',
					title: '',
					userid: Number(localStorage.getItem('frontUserid')),
					username: localStorage.getItem('username'),
					reporteduserid: '',
					reportedusername: '',
					reason: '',
					picture: '',
					handleadvise: '',
					status: '处理中',
					reporttype: '主题帖举报'
				},
				reportRules: {
					reason: [
						{ required: true, message: '请输入举报理由', trigger: 'blur' }
					]
				},
			}
		},
		watch: {
			selectedUserId(val) {
				if (val) {
					this.loadUserInfo(val);
					this.checkOnlineStatus(val);
				}
			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.id = this.$route.query.id
			this.getDetail()
			this.getSensitiveWords()
		},
		mounted() {
		},
		//方法集合
		methods: {
			getLevelClass(level) {
				if (!level) return 'level-common';
				if (level >= 1 && level <= 10) return 'level-common';
				if (level >= 11 && level <= 20) return 'level-rare';
				if (level >= 21 && level <= 30) return 'level-epic';
				if (level >= 31 && level <= 40) return 'level-mythic';
				return 'level-legendary';
			},
			reportClick(){
				if(this.detail.userid == this.userid) {
					this.$message.error('不能举报自己的帖子')
					return false
				}
				this.reportForm.forumid = this.detail.id
				this.reportForm.title = this.detail.title
				this.reportForm.reporteduserid = this.detail.userid
				this.reportForm.reportedusername = this.detail.username
				this.reportForm.reason = ''
				this.reportForm.picture = ''
				this.reportVisible = true
			},
			pictureUploadChange(fileUrls) {
				this.reportForm.picture = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
			reportSave(formName){
				this.$refs[formName].validate((valid) => {
					if (valid) {
						this.$http.post('forumreport/add', this.reportForm).then(res => {
							if (res.data.code == 0) {
								this.$message({
									type: 'success',
									message: '提交成功!',
									duration: 1500,
									onClose: () => {
										this.reportVisible = false;
									}
								});
							}
						});
					} else {
						return false;
					}
				});
			},
			getSensitiveWords(){
				this.$http.get('sensitivewords/detail/1').then(rs=>{
					this.sensitiveWordsArr = rs.data.data.content.split(',')
				})
			},
			// 显示用户浮动卡片
		showUserCard(userId) {
			if (!userId) {
				console.warn('用户ID不能为空');
				return;
			}
			// 防止点击自己
			if (userId === Number(localStorage.getItem('frontUserid'))) {
				return;
			}
			this.selectedUserId = userId;
			this.userCardVisible = true;
			document.body.style.overflow = 'hidden';
			// 检查是否为好友
			this.checkFriendStatus(userId);
		},
			// 隐藏用户浮动卡片
			hideUserCard() {
				this.userCardVisible = false;
				this.selectedUserId = null;
				this.currentUserInfo = null;
				document.body.style.overflow = '';
			},
			// 加载用户信息
			loadUserInfo(userId) {
				if (!userId) return;
				this.$http.get('yonghu/detail/' + userId).then(res => {
					if (res.data.code == 0) {
						this.currentUserInfo = res.data.data;
					}
				}).catch(() => {
					this.currentUserInfo = null;
				});
			},
			// 检查在线状态
			checkOnlineStatus(userId) {
				this.$http.get('friend/online').then(res => {
					if (res.data.code == 0) {
						const onlineIds = res.data.data;
						this.isUserOnline = onlineIds.includes(String(userId));
					}
				});
			},
			// 获取下一级经验值
			getNextLevelExp(level) {
				return level * 120;
			},
			// 获取经验百分比
			getUserExpPercent() {
				if (!this.currentUserInfo) return 0;
				const currentExp = this.currentUserInfo.jingyan || 0;
				const nextExp = this.getNextLevelExp(this.currentUserInfo.dengji || 1);
				return Math.min(100, (currentExp / nextExp) * 100);
			},
			// 加好友操作
		handleAddFriend() {
			if (!this.currentUserInfo) return;
			this.$http.post('friend/add', {
				friendid: this.currentUserInfo.id
			}).then(res => {
				if (res.data && res.data.code == 0) {
					this.$message.success('好友请求已发送');
					this.hideUserCard();
				} else {
					this.$message.error(res.data.msg || '发送失败');
				}
			}).catch(() => {
				this.$message.error('发送失败');
			});
		},
		// 检查好友关系
		checkFriendStatus(userId) {
			if (!userId) return;
			this.$http.get('friend/checkFriend', {
				params: {
					friendUserId: userId
				}
			}).then(res => {
				if (res.data && res.data.code == 0) {
					const friendStatus = res.data.data.isFriend;
					this.isFriend = friendStatus === true || friendStatus === 'true' || friendStatus === 1;
				} else {
					this.isFriend = false;
				}
			}).catch(() => {
				this.isFriend = false;
			});
		},
			// 返回按钮
			backClick(){
				history.back()
			},
			// 获取等级样式类
			getLevelClass(level) {
				level = level || 1;
				if (level >= 21) return 'level-legendary';
				if (level >= 16) return 'level-mythic';
				if (level >= 11) return 'level-epic';
				if (level >= 6) return 'level-rare';
				return 'level-common';
			},
			onEditorReady(editor) {
				editor.root.setAttribute('data-placeholder', "请输入内容...");
			},
			getDetail() {
				this.$http.get(`forum/list/${this.id}`).then(res => {
					if (res.data.code == 0) {
						this.detailBanner = res.data.data.cover ? res.data.data.cover.split(",") : [];
						res.data.data.content = res.data.data.content.replace(/img src/gi,"img style=\"width:100%;\" src");
						this.detail = res.data.data
						// 用户自己的评论置顶
						let comments = res.data.data.childs || [];
						this.commentList = comments.sort((a, b) => {
							// 自己的评论排前面
							if (a.userid === this.userid && b.userid !== this.userid) return -1;
							if (a.userid !== this.userid && b.userid === this.userid) return 1;
							return 0;
						});
						this.showAllComments = false;
					}
				});
			},
			toggleComments() {
				this.showAllComments = !this.showAllComments;
			},
			// 新增评论
			addComment(){
				this.form.parentid = this.detail.id
				this.dialogFormVisible = true
			},
			// 鼠标移入
			commentEnter(index){
				this.showIndex = index
			},
			// 鼠标移出
			commentLeave(){
				this.showIndex = -1
			},
			// 二级评论鼠标移入
			commentEnter1(index){
				this.showIndex1 = index
			},
			// 二级评论鼠标移出
			commentLeave1(){
				this.showIndex1 = -1
			},
			// 删除评论
			commentDel(id){
				this.$confirm('是否删除此评论？')
				  .then(_ => {
					this.$http.post('forum/delete',[id]).then(res=>{
						if(res.data&&res.data.code==0){
							this.$message({
								type: 'success',
								message: '删除成功!',
								duration: 1500,
								onClose: () => {
									this.getDetail();
								}
							});
						}
					})
				}).catch(_ => {});
			},
			// 回复评论
			replyClick(id){
				this.form.parentid = id
				this.dialogFormVisible = true
			},
			addForum(formName) {
				for(var i=0; i<this.sensitiveWordsArr.length; i++){
					//全局替换
					var reg = new RegExp(this.sensitiveWordsArr[i],"g");
					//判断内容中是否包括敏感词
					if (this.form.content.indexOf(this.sensitiveWordsArr[i]) > -1) {
						// 将敏感词替换为 **
						this.form.content = this.form.content.replace(reg,"**");
					}
				}
				this.$refs[formName].validate((valid) => {
					if (valid) {
						this.form.typename = this.detail.typename
						this.form.avatarurl = localStorage.getItem('frontHeadportrait')?localStorage.getItem('frontHeadportrait'):'';
						this.$http.post('forum/add', this.form).then(res => {
												if (res.data.code == 0) {
													let msg = '评论成功!';
													if (res.data.expReward) {
														msg = '评论成功！获得' + res.data.expReward + '点经验';
													}
													this.$message({
														type: 'success',
														message: msg,
														duration: 2000,
														onClose: () => {
															this.form.content = '';
															this.getDetail();
															this.dialogFormVisible = false;
														}
													});
												}
											});
					} else {
						return false;
					}
				});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.forumdetail-preview {
    padding: 20px 10%;
    margin: 0px auto;
    background: none;
    width: 100%;
    position: relative;

    .forumdetail-title {
      margin: 20px auto;
      display: none;
      width: 100%;

      div {
        padding: 0;
        color: #6a9bd8;
        display: block;
        width: 100%;
        font-size: 30px;
        border-color: #e61f4d;
        border-width: 0 0 0px;
        line-height: 40px;
        border-style: solid;
        text-align: center;
      }
    }

    .el-carousel.forumdetail-carousel {
      border-radius: 10px;
      margin: 0 0px 20px 0;
      background: rgba(255, 255, 255, .1);
      width: 100%;
      height: 400px;

      ::v-deep .el-carousel__indicator button {
        width: 0;
        height: 0;
        display: none;
      }

      ::v-deep .el-carousel__container {
        .el-carousel__arrow--left {
          display: block;
          width: 36px;
          font-size: 12px;
          height: 36px;
        }

        .el-carousel__arrow--left:hover {
          background: #6a9bd8;
        }

        .el-carousel__arrow--right {
          display: block;
          width: 36px;
          font-size: 12px;
          height: 36px;
        }

        .el-carousel__arrow--right:hover {
          background: #6a9bd8;
        }

        .el-carousel__item {
          border-radius: 10px;
          width: 100%;
          height: 100%;

          img {
            border: 0px solid #eee;
            border-radius: 10px;
            padding: 10px;
            object-fit: contain;
            width: 100%;
            height: 100%;
          }
        }
      }

      ::v-deep .el-carousel__indicators {
        padding: 0;
        margin: 0 0 10px;
        z-index: 2;
        position: absolute;
        list-style: none;

        li {
          padding: 0;
          margin: 0 4px;
          background: #fff;
          display: inline-block;
          width: 12px;
          opacity: 0.4;
          transition: 0.3s;
          height: 12px;
        }

        li:hover {
          padding: 0;
          margin: 0 4px;
          background: #fff;
          display: inline-block;
          width: 12px;
          opacity: 0.7;
          height: 12px;
        }

        li.is-active {
          padding: 0;
          margin: 0 4px;
          background: #fff;
          display: inline-block;
          width: 12px;
          opacity: 1;
          height: 12px;
        }
      }
    }

    .section-content {
      border: 0px solid #eee;
      border-radius: 10px;
      padding: 10px;
      margin: 20px auto;
      background: #fff;
      border-radius: 12px;
      box-shadow: 0 2px 12px rgba(100, 140, 200, 0.07);
      width: 100%;
      position: relative;

      .content-title {
        padding: 20px 10px 0;
        color: #000;
        background: none;
        font-weight: 500;
        width: 100%;
        font-size: 20px;
        line-height: 50px;
        text-align: left;
        height: auto;
      }

      .subhead-box {
        background: none;
        display: flex;
        width: 100%;
        justify-content: flex-start;
        align-items: center;

        .time_item {
          padding: 0 10px;
          color: #999;
          font-size: 15px;

          .icon {
            margin: 0 2px 0 0;
            line-height: 1.5;
          }

          .label {
            line-height: 1.5;
          }

          .text {
            line-height: 1.5;
          }
        }

        .publisher_item {
          padding: 0 10px;
          color: #999;
          font-size: 15px;

          .icon {
            margin: 0 2px 0 0;
            line-height: 1.5;
          }

          .label {
            line-height: 1.5;
          }

          .text {
            line-height: 1.5;
          }
        }
      }

      .content-detail {
        padding: 10px;
        color: #666;
        background: none;
        font-size: 16px;
        line-height: 1.8;
      }

      .report-box {
        cursor: pointer;
        border-radius: 100%;
        box-shadow: none;
        padding: 8px 16px;
        bottom: 20%;
        background: #fff;
        width: auto;
        line-height: 1.2;
        position: fixed;
        right: 3%;
        text-align: center;
        height: auto;

        .iconfont {
          color: #000;
          background: url(http://codegen.caihongy.cn/20251009/94d1eabc22634811b4740c5ea2c586ff.png) no-repeat center top;
          display: block;
          width: 32px;
          font-size: 28px;
          height: 32px;
        }

        .report-text {
          margin: 3px 0 0;
          color: #666;
          font-size: 14px;
        }
      }

      .comment-box {
        margin: 24px 0 0;
        background: #fff;
        border-radius: 12px;
        box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
        overflow: hidden;

        .comment-top-box {
          padding: 16px 20px;
          background: linear-gradient(135deg, #6a9bd8 0%, #8ab8e6 100%);
          display: flex;
          justify-content: space-between;
          align-items: center;

          .comment-title {
            color: #fff;
            font-size: 18px;
            font-weight: 600;
          }

          .pubAdd {
            cursor: pointer;
            border: none;
            padding: 8px 20px;
            border-radius: 20px;
            background: #fff;
            color: #6a9bd8;
            font-size: 14px;
            font-weight: 500;
            transition: all 0.3s;

            &:hover {
              background: #f0f6fc;
              transform: translateY(-1px);
            }

            .icon {
              margin-right: 6px;
              font-size: 16px;
            }
          }
        }

        .comment-list {
          padding: 16px;

          .comment-item {
            margin-bottom: 20px;
            padding: 16px;
            background: #fafafa;
            border-radius: 10px;
            transition: all 0.3s;

            &:hover {
              background: #f5f8fc;
              box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
            }

            &:last-child {
              margin-bottom: 0;
            }

            .comment-user {
              display: flex;
              align-items: center;
              margin-bottom: 12px;
              img {
                width: 44px;
                height: 44px;
                border-radius: 50%;
                object-fit: cover;
                margin-right: 12px;
                box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
              }
              .name-wrap {
                display: flex;
                flex-direction: column;
              }
              .name {
                    color: #333;
                    font-size: 15px;
                    font-weight: 500;
                    display: flex;
                    align-items: center;
                    &.is-own {
                      color: #6a9bd8;
                    }
                    .own-tag {
                      margin-left: 6px;
                      padding: 2px 8px;
                      background: #6a9bd8;
                      color: #fff;
                      font-size: 11px;
                      border-radius: 10px;
                    }
                    .level-badge {
                      margin-right: 6px;
                      padding: 1px 6px;
                      border-radius: 8px;
                      font-size: 10px;
                      font-weight: 600;
                      color: #fff;
                      &.level-common { background: linear-gradient(135deg, #9E9E9E, #BDBDBD); }
                      &.level-rare { background: linear-gradient(135deg, #2196F3, #64B5F6); }
                      &.level-epic { background: linear-gradient(135deg, #9C27B0, #CE93D8); }
                      &.level-mythic { background: linear-gradient(135deg, #FF5722, #FF8A65); }
                      &.level-legendary { background: linear-gradient(135deg, #FFD700, #FFA000); }
                    }
                  }
              .comment-time {
                color: #999;
                font-size: 12px;
                margin-top: 2px;
              }
            }

            .comment-content {
              color: #555;
              font-size: 15px;
              line-height: 1.8;
              padding: 0 0 12px;
              border-bottom: 1px solid #eee;
            }

            .comment-btn {
              display: flex;
              justify-content: flex-end;
              padding-top: 12px;

              .replyBtn {
                border: none;
                padding: 6px 16px;
                border-radius: 18px;
                background: #6a9bd8;
                color: #fff;
                font-size: 13px;
                transition: all 0.2s;

                &:hover {
                  background: #5a89c4;
                }
              }

              .delBtn {
                border: none;
                padding: 6px 16px;
                border-radius: 18px;
                background: #e0e4eb;
                color: #666;
                font-size: 13px;
                margin-left: 10px;
                transition: all 0.2s;

                &:hover {
                  background: #d0d4de;
                }
              }
            }

            .comment {
              margin-top: 16px;
              padding-left: 56px;

              .item {
                padding: 12px;
                background: #fff;
                border-radius: 8px;
                margin-bottom: 12px;
                border-left: 3px solid #6a9bd8;

                &:last-child {
                  margin-bottom: 0;
                }

                .user {
                  display: flex;
                  align-items: center;
                  margin-bottom: 8px;
                  img {
                    width: 36px;
                    height: 36px;
                    border-radius: 50%;
                    object-fit: cover;
                    margin-right: 10px;
                  }
                  .name-wrap {
                    display: flex;
                    flex-direction: column;
                  }
                  .name {
                    color: #333;
                    font-size: 14px;
                    &.is-own {
                      color: #6a9bd8;
                    }
                    .own-tag {
                      margin-left: 6px;
                      padding: 2px 8px;
                      background: #6a9bd8;
                      color: #fff;
                      font-size: 11px;
                      border-radius: 10px;
                    }
                    .level-badge {
                      margin-right: 6px;
                      padding: 1px 6px;
                      border-radius: 8px;
                      font-size: 10px;
                      font-weight: 600;
                      color: #fff;
                      &.level-common { background: linear-gradient(135deg, #9E9E9E, #BDBDBD); }
                      &.level-rare { background: linear-gradient(135deg, #2196F3, #64B5F6); }
                      &.level-epic { background: linear-gradient(135deg, #9C27B0, #CE93D8); }
                      &.level-mythic { background: linear-gradient(135deg, #FF5722, #FF8A65); }
                      &.level-legendary { background: linear-gradient(135deg, #FFD700, #FFA000); }
                    }
          .expand-btn {
            text-align: center;
            padding: 12px 0;
            .expandBtn {
              color: #6a9bd8;
              font-size: 14px;
            }
          }
        }
      }
    }
  }
}             .comment-time {
                    color: #999;
                    font-size: 12px;
                    margin-top: 2px;
                  }
                }

                .reply {
                  color: #555;
                  font-size: 14px;
                  line-height: 1.7;
                }

                .reply-btn {
                  display: flex;
                  justify-content: flex-end;
                  padding-top: 8px;

                  .delBtn {
                    border: none;
                    padding: 4px 12px;
                    border-radius: 14px;
                    background: #f0f0f0;
                    color: #666;
                    font-size: 12px;
                  }
                }
              }
            }
          }

      .editor {
        border: 0px solid #ddd;
        border-radius: 4px;
        box-shadow: none;
        outline: none;
        margin: 30px 0 0 0;
        color: #333;
        background: #FFF;
        width: 100%;
        clear: both;
        font-size: 14px;
        line-height: 32px;
      }

      .editor ::v-deep .ql-toolbar {
        background: none;
      }

      .editor ::v-deep .ql-container {
        background: none;
        min-height: 180px;
      }

      .editor ::v-deep .ql-container .ql-blank::before {
        color: #999;
      }

      video {
        border: 0;
        border-radius: 4px;
        margin: 10px auto;
        outline: none;
        display: block;
        width: 100%;
        order: 4;
      }

      // 用户卡片遮罩层
      .user-card-mask {
        position: fixed;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        background: rgba(0, 0, 0, 0.5);
        z-index: 9998;
        animation: fadeIn 0.2s ease;
      }

      // 浮动用户卡片样式
      .user-card-popup {
        position: fixed;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%) scale(0.8);
        opacity: 0;
        visibility: hidden;
        z-index: 9999;
        transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);

        &.show {
          opacity: 1;
          visibility: visible;
          transform: translate(-50%, -50%) scale(1);
        }

        .user-card-inner {
          position: relative;
          background: linear-gradient(135deg, #ffffff 0%, #f8fafc 100%);
          border-radius: 16px;
          padding: 24px;
          box-shadow: 0 20px 60px rgba(0, 0, 0, 0.2);
          width: 320px;
          max-width: 90vw;
          overflow: hidden;
        }

        // 关闭按钮
        .card-close-btn {
          position: absolute;
          top: 12px;
          right: 12px;
          width: 32px;
          height: 32px;
          border: none;
          border-radius: 50%;
          background: rgba(0, 0, 0, 0.05);
          color: #999;
          cursor: pointer;
          display: flex;
          align-items: center;
          justify-content: center;
          font-size: 16px;
          transition: all 0.2s ease;

          &:hover {
            background: rgba(0, 0, 0, 0.1);
            color: #666;
          }
        }

        .card-avatar-section {
          position: relative;
          display: flex;
          justify-content: center;
          margin-bottom: 20px;
          padding-top: 8px;

          .card-avatar {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            object-fit: cover;
            border: 4px solid #fff;
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.12);
          }

          .card-online-dot {
            position: absolute;
            bottom: 10px;
            right: 50%;
            transform: translateX(32px);
            width: 14px;
            height: 14px;
            border-radius: 50%;
            background: #d9d9d9;
            border: 3px solid #fff;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

            &.online {
              background: #52c41a;
              box-shadow: 0 0 8px rgba(82, 196, 26, 0.5);
            }
          }
        }

        .card-info-section {
          text-align: center;
          padding-bottom: 20px;
          border-bottom: 1px solid #f0f0f0;

          .card-username {
            font-size: 22px;
            font-weight: 600;
            color: #1a1a1a;
            margin-bottom: 6px;
          }

          .card-account {
            font-size: 13px;
            color: #999;
            margin-bottom: 8px;
          }

          .card-signature {
            font-size: 13px;
            color: #666;
            margin-bottom: 14px;
            line-height: 1.6;
            max-height: 42px;
            overflow: hidden;
            display: -webkit-box;
            -webkit-line-clamp: 2;
            -webkit-box-orient: vertical;
            background: #f8f9fa;
            padding: 8px 12px;
            border-radius: 8px;
            min-height: 42px;
          }

          .card-signature-empty {
            font-size: 13px;
            color: #bbb;
            margin-bottom: 14px;
            font-style: italic;
          }
        }

        .card-level-section {
          display: flex;
          align-items: center;
          justify-content: center;
          gap: 12px;
          margin-bottom: 12px;

          .card-level-badge {
            padding: 4px 12px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: #fff;
            font-size: 12px;
            font-weight: 600;
            border-radius: 12px;
            box-shadow: 0 2px 8px rgba(102, 126, 234, 0.3);
          }

          .card-exp-info {
            font-size: 13px;
            color: #888;
          }
        }

        .card-exp-bar {
          height: 6px;
          background: #f0f0f0;
          border-radius: 3px;
          overflow: hidden;
          margin: 0 8px;

          .card-exp-progress {
            height: 100%;
            background: linear-gradient(90deg, #667eea 0%, #764ba2 100%);
            border-radius: 3px;
            transition: width 0.5s cubic-bezier(0.4, 0, 0.2, 1);
          }
        }

        // 操作按钮区域
        .card-actions {
          display: flex;
          justify-content: center;
          margin-top: 20px;

          .action-btn {
            width: 200px;
            height: 44px;
            border: none;
            border-radius: 22px;
            font-size: 15px;
            font-weight: 500;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 6px;
            transition: all 0.2s ease;
          }

          .add-friend-btn {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: #fff;
            box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);

            &:hover {
              transform: translateY(-2px);
              box-shadow: 0 6px 16px rgba(102, 126, 234, 0.5);
            }

            &:active {
              transform: translateY(0);
            }
          }

          .send-message-btn {
            background: linear-gradient(135deg, #52c41a 0%, #73d13d 100%);
            color: #fff;
            box-shadow: 0 4px 12px rgba(82, 196, 26, 0.4);

            &:hover {
              transform: translateY(-2px);
              box-shadow: 0 6px 16px rgba(82, 196, 26, 0.5);
            }

            &:active {
              transform: translateY(0);
            }
          }

          .already-friend-btn {
            background: #ccc;
            color: #666;
            cursor: not-allowed;
            box-shadow: none;

            &:hover {
              transform: none;
              box-shadow: none;
            }

            &:active {
              transform: none;
            }
          }
        }
      }

      // 淡入动画
      @keyframes fadeIn {
        from {
          opacity: 0;
        }
        to {
          opacity: 1;
        }
      }
</style>