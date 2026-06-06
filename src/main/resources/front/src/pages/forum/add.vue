<template>
	<div class="post-container">
		<!-- 顶部导航栏 -->
		<div class="post-header">
			<div class="header-left">
				<el-button class="back-btn" @click="backClick">
					<i class="icon iconfont icon-fanhui12"></i>
				</el-button>
				<h1 class="post-title">{{ isEdit ? '编辑帖子' : '发表新帖' }}</h1>
			</div>
			<div class="header-right">
				<el-button class="publish-btn" type="primary" @click="submitForm('form')">
					{{ isEdit ? '保存修改' : '发布帖子' }}
				</el-button>
			</div>
		</div>

		<!-- 主内容区 -->
		<div class="post-content">
			<el-form class="post-form" :model="form" :rules="rules" ref="form">
				<!-- 标题输入 -->
				<div class="form-section">
					<label class="form-label">标题</label>
					<el-input 
						v-model="form.title" 
						placeholder="写个吸引人的标题吧~"
						class="title-input"
						prop="title">
					</el-input>
					<span class="title-tip">{{ form.title.length }}/50</span>
				</div>

				<!-- 分类选择 -->
				<div class="form-section">
					<label class="form-label">分类</label>
					<el-select 
						v-model="form.typename" 
						placeholder="选择帖子分类"
						class="category-select"
						prop="typename">
						<el-option
							v-for="(item,index) in categoryList"
							:key="index"
							:label="item.typename"
							:value="item.typename">
						</el-option>
					</el-select>
				</div>

				<!-- 工具栏 -->
				<div class="form-section toolbar-section">
					<label class="form-label">设置</label>
					<div class="toolbar-row">
						<!-- 帖子类型 -->
						<div class="toolbar-group">
							<span class="toolbar-label">帖子类型</span>
							<el-radio-group v-model="form.isdone" class="radio-group">
								<el-radio label="开放" class="radio-btn">
									<i class="icon iconfont icon-globe"></i>
									公开
								</el-radio>
								<el-radio label="关闭" class="radio-btn">
									<i class="icon iconfont icon-lock"></i>
									私人
								</el-radio>
							</el-radio-group>
						</div>

						<!-- 是否匿名 -->
						<div class="toolbar-group">
							<span class="toolbar-label">匿名发布</span>
							<el-radio-group v-model="form.isanon" class="radio-group">
								<el-radio :label="1" class="radio-btn">
									<i class="icon iconfont icon-anonymous"></i>
									是
								</el-radio>
								<el-radio :label="0" class="radio-btn">
									<i class="icon iconfont icon-user"></i>
									否
								</el-radio>
							</el-radio-group>
						</div>
					</div>
				</div>

				<!-- 封面图上传 -->
				<div class="form-section">
					<label class="form-label">封面图片</label>
					<div class="upload-area">
						<file-upload
							tip="点击或拖拽上传封面图"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="form.cover?form.cover:''"
							@change="coverUploadChange"
							class="cover-upload">
						</file-upload>
						<span class="upload-tip">建议上传清晰的图片，支持 jpg、png 格式</span>
					</div>
				</div>

				<!-- 内容编辑器 -->
				<div class="form-section content-section">
					<label class="form-label">正文内容</label>
					<editor
						myQuillEditor="content"
						v-model="form.content" 
						class="content-editor" 
						action="file/upload">
					</editor>
					<div class="content-footer">
						<span class="content-tip">支持 Markdown 格式</span>
					</div>
				</div>

				<!-- 底部按钮 -->
				<div class="form-actions">
					<el-button class="reset-btn" @click="resetForm('form')">
						<i class="icon iconfont icon-shanchu7"></i>
						重置
					</el-button>
					<el-button class="submit-btn" type="primary" @click="submitForm('form')">
						<i class="icon iconfont icon-fabiao"></i>
						{{ isEdit ? '保存修改' : '发布帖子' }}
					</el-button>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>
	export default {
		//数据集合
		data() {
			return {
				form: {
					title: '',
					isdone: '开放',
					content: '',
					parentid: 0,
					userid: Number(localStorage.getItem('frontUserid')),
					username: localStorage.getItem('username'),
					toptime: '',
					cover: '',
					isanon: 0,
				},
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
				isEdit: false,
				rules: {
					title: [
						{ required: true, message: '请输入标题', trigger: 'blur' }
					],
					cover: [
						{ required: true, message: '请上传封面图', trigger: 'blur' }
					],
					content: [
						{ required: true, message: '请输入内容', trigger: 'blur' }
					],
					typename: [
						{ required: true, message: '请选择分类', trigger: 'blur' }
					]
				},
				categoryList: [],
				sensitiveWordsArr: [],
			}
		},
		created() {
			this.getCategoryList()
			if (this.$route.query.id != undefined) {
				this.isEdit = true;
				this.$http.get('forum/detail/' + this.$route.query.id,{}).then(res=>{
					if(res.data.code==0){
						this.form = res.data.data
					}
				})
			}
			this.getSensitiveWords()
		},
		//方法集合
		methods: {
			getSensitiveWords(){
				this.$http.get('sensitivewords/detail/1').then(rs=>{
					this.sensitiveWordsArr = rs.data.data.content.split(',')
				})
			},
			getCategoryList(){
				this.$http.get('forumtype/list', {}).then(res => {
					if (res.data.code == 0) {
						this.categoryList = res.data.data.list
					}
				});
			},
			// 返回按钮
			backClick(){
				history.back()
			},
			onEditorReady(editor) {
				editor.root.setAttribute('data-placeholder', "请输入内容...");
			},
			coverUploadChange(fileUrls) {
				this.form.cover = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
			submitForm(formName) {
				this.$refs[formName].validate((valid) => {
					if (valid) {
						if(!this.isEdit){
							this.form.toptime = this.getCurDateTime()
						}
						if(this.form.cover==''){
							this.$message.error('请上传封面图')
							return false
						}
						for(var i=0; i<this.sensitiveWordsArr.length; i++){
							//全局替换
							var reg = new RegExp(this.sensitiveWordsArr[i],"g");
							//判断内容中是否包括敏感词
							if (this.form.content.indexOf(this.sensitiveWordsArr[i]) > -1) {
								// 将敏感词替换为 **
								this.form.content = this.form.content.replace(reg,"**");
							}
						}
						this.$http.post(`forum/${this.isEdit ? 'update' : 'add'}`, this.form).then(res => {
							if (res.data.code === 0) {
								this.$message({
									message: `${this.isEdit ? '修改' : '发布'}成功`,
									type: 'success',
									duration: 1500,
									onClose: () => {
										if (this.isEdit) {
											this.$router.push('/index/myForumList');
										} else {
											this.$router.push('/index/forum');
										}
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
				this.form = {
					title: '',
					isdone: '开放',
					content: '',
					parentid: 0,
					userid: Number(localStorage.getItem('frontUserid')),
					username: localStorage.getItem('username'),
					toptime: '',
					cover: '',
					isanon: 0
				}
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.post-container {
		min-height: 100vh;
		background: linear-gradient(180deg, #f5f7fa 0%, #e4e8ec 100%);
	}

	/* 顶部导航 */
	.post-header {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 12px 24px;
		background: #fff;
		box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
		position: sticky;
		top: 0;
		z-index: 100;

		.header-left {
			display: flex;
			align-items: center;
			gap: 16px;

			.back-btn {
				width: 36px;
				height: 36px;
				border-radius: 50%;
				border: none;
				background: #f5f5f5;
				color: #666;
				font-size: 18px;
				transition: all 0.2s;

				&:hover {
					background: #e8e8e8;
				}
			}

			.post-title {
				font-size: 18px;
				font-weight: 600;
				color: #333;
			}
		}

		.header-right {
			.publish-btn {
				padding: 8px 24px;
				border-radius: 20px;
				font-size: 14px;
				font-weight: 500;
				background: linear-gradient(135deg, #6a9bd8 0%, #8ab8e6 100%);
				border: none;
				box-shadow: 0 4px 12px rgba(106, 155, 216, 0.3);
				transition: all 0.3s;

				&:hover {
					transform: translateY(-2px);
					box-shadow: 0 6px 16px rgba(106, 155, 216, 0.4);
				}
			}
		}
	}

	/* 主内容区 */
	.post-content {
		max-width: 800px;
		margin: 24px auto;
		padding: 0 20px;
	}

	.post-form {
		background: #fff;
		border-radius: 12px;
		box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
		padding: 24px;
	}

	/* 表单区块 */
	.form-section {
		margin-bottom: 24px;

		&:last-of-type {
			margin-bottom: 0;
		}

		.form-label {
			display: block;
			font-size: 14px;
			font-weight: 600;
			color: #333;
			margin-bottom: 12px;
			padding-left: 8px;
			border-left: 3px solid #6a9bd8;
		}
	}

	/* 标题输入 */
	.title-input {
		width: 100%;
		padding: 14px 16px;
		border: 1px solid #e8e8e8;
		border-radius: 8px;
		font-size: 16px;
		transition: all 0.3s;

		&:focus {
			border-color: #6a9bd8;
			box-shadow: 0 0 0 3px rgba(106, 155, 216, 0.1);
		}
	}

	.title-tip {
		display: block;
		text-align: right;
		font-size: 12px;
		color: #999;
		margin-top: 8px;
	}

	/* 分类选择 */
	.category-select {
		width: 200px;
		padding: 12px 16px;
		border: 1px solid #e8e8e8;
		border-radius: 8px;
		font-size: 14px;

		&:focus {
			border-color: #6a9bd8;
		}
	}

	/* 工具栏区域 */
	.toolbar-section {
		background: #fafafa;
		padding: 16px;
		border-radius: 8px;
		margin-top: 8px;

		.toolbar-row {
			display: flex;
			gap: 48px;
		}

		.toolbar-group {
			display: flex;
			align-items: center;
			gap: 16px;

			.toolbar-label {
				font-size: 14px;
				color: #666;
			}

			.radio-group {
				display: flex;
				gap: 16px;
			}

			.radio-btn {
				font-size: 14px;
				color: #666;

				i {
					margin-right: 6px;
				}

				&.is-checked {
					color: #e61f4d;
				}
			}
		}
	}

	/* 上传区域 */
	.upload-area {
		background: #fafafa;
		padding: 24px;
		border-radius: 8px;
		border: 2px dashed #d9d9d9;
		transition: all 0.3s;

		&:hover {
			border-color: #6a9bd8;
			background: #f0f6fc;
		}

		.upload-tip {
			display: block;
			text-align: center;
			font-size: 12px;
			color: #999;
			margin-top: 12px;
		}
	}

	/* 内容编辑器 */
	.content-section {
		.content-editor {
			border: 1px solid #e8e8e8;
			border-radius: 8px;
			min-height: 300px;
		}

		.content-footer {
			display: flex;
			justify-content: space-between;
			align-items: center;
			margin-top: 12px;

			.content-tip {
				font-size: 12px;
				color: #999;
			}
		}
	}

	/* 底部按钮 */
	.form-actions {
		display: flex;
		justify-content: flex-end;
		gap: 16px;
		padding-top: 24px;
		border-top: 1px solid #f0f0f0;

		.reset-btn {
			padding: 10px 24px;
			border-radius: 25px;
			border: 1px solid #d9d9d9;
			color: #666;
			font-size: 14px;
			transition: all 0.2s;

			&:hover {
				border-color: #6a9bd8;
				color: #6a9bd8;
			}

			i {
				margin-right: 6px;
			}
		}

		.submit-btn {
			padding: 10px 32px;
			border-radius: 25px;
			font-size: 14px;
			font-weight: 500;
			background: linear-gradient(135deg, #6a9bd8 0%, #8ab8e6 100%);
			border: none;
			box-shadow: 0 4px 12px rgba(106, 155, 216, 0.3);
			transition: all 0.3s;

			&:hover {
				transform: translateY(-2px);
				box-shadow: 0 6px 16px rgba(106, 155, 216, 0.4);
			}

			i {
				margin-right: 6px;
			}
		}
	}

	/* 全局样式覆盖 */
	.post-form ::v-deep .el-input__inner {
		border-radius: 8px;
		transition: all 0.3s;
	}

	.post-form ::v-deep .el-select__input {
		border-radius: 8px;
	}

	.post-form ::v-deep .el-radio__input.is-checked .el-radio__inner {
		border-color: #6a9bd8;
		background: #6a9bd8;
	}
</style>