<template>
	<div class="forum-preview">
		<div class="forum-title">
			<div>论坛</div>
		</div>
		<el-form :inline="true" :model="formSearch" class="list-form-pv">
			<el-form-item class="search-item">
				<el-input v-model="title" placeholder="标题"></el-input>
			</el-form-item>
			<div class="search-btn-item">
				<el-button class="searchBtn" type="primary" @click="getForumList(1)">
					<span class="icon iconfont icon-fangdajing07"></span>
					查询
				</el-button>
				<el-button class="pubBtn" type="primary" @click="toForumAdd">
					<span class="icon iconfont icon-tianjia13"></span>
					发布帖子
				</el-button>
			</div>
		</el-form>
		<div class="category-list">
			<div class="item" @click="categoryClick(0)" :class="categoryIndex == 0 ? 'active' : ''">全部</div>
			<div v-for="(item,index) in categoryList" @click="categoryClick(index+1)" :key="index" class="item" :class="categoryIndex == index+1 ? 'active' : ''">{{item.typename}}</div>
		</div>
		<div class="z-box">
			<div class="section-content" v-for="item in forumList" :key="item.id" @click.stop="toForumDetail(item)">
				<img class="item-img" :src="$config.baseUrl + item.cover.split(',')[0]" @click.stop="imgPreView($config.baseUrl + item.cover.split(',')[0])" />
				<div class="item-title">{{item.title}}</div>
				<div class="item-user">发布人：{{item.isanon==1&&item.userid!=userid?'匿名':item.username}}</div>
				<div class="item-time">{{item.addtime}}</div>
			</div>
		</div>
		<el-pagination
			background
			id="pagination" class="pagination"
			:pager-count="7"
			:page-size="pageSize"
			:page-sizes="pageSizes"
			prev-text="<"
			next-text=">"
			:hide-on-single-page="true"
			:layout='["total","prev","pager","next","sizes","jumper"].join()'
			:total="total"
			@current-change="curChange"
			@size-change="sizeChange"
			@prev-click="prevClick"
			@next-click="nextClick"
			></el-pagination>
		<el-dialog title="预览图" :visible.sync="previewVisible" width="50%">
			<img :src="previewImg" alt="" style="width: 100%;">
		</el-dialog>
	</div>
</template>

<script>
	export default {
		//数据集合
		data() {
			return {
				formSearch: {},
				title: '',
				layouts: '',
				forumList: [],
				total: 1,
				pageSize: 10,
				pageSizes: [],
				totalPage: 1,
				previewImg: '',
				previewVisible: false,
				userid: Number(localStorage.getItem('frontUserid')),
				categoryIndex: 0,
				categoryList: [],
			}
		},
		created() {
			this.getCategoryList()
		},
		//方法集合
		methods: {
			getCategoryList(){
				this.$http.get('forumtype/list', {params: {
					limit: 1000
				}}).then(res => {
					if (res.data.code == 0) {
						this.categoryList = res.data.data.list
						this.getForumList(1);
					}
				});
			},
			categoryClick(index) {
				this.categoryIndex = index
				this.getForumList()
			},
			imgPreView(url){
				this.previewImg = url
				this.previewVisible = true
			},
			getForumList(page) {
				let params = {
					page,
					limit: this.pageSize,
					isdone: '开放',
					sort: 'istop,toptime',
					order: 'desc,desc',
					delflag: 0,
				};
				let searchWhere = {};
				if(this.title != '') searchWhere.title = '%' + this.title + '%';
				if(this.categoryIndex!=0){
					searchWhere.typename = this.categoryList[this.categoryIndex - 1].typename
				}
				this.$http.get('forum/flist', {params: Object.assign(params, searchWhere)}).then(res => {
					if (res.data.code == 0) {
						this.forumList = res.data.data.list;
						this.total = res.data.data.total;
						this.pageSize = Number(res.data.data.pageSize);
						this.totalPage = res.data.data.totalPage;
						if(this.pageSizes.length==0){
							this.pageSizes = [this.pageSize, this.pageSize*2, this.pageSize*3, this.pageSize*5];
						}
					}
				});
			},
			curChange(page) {
				this.getForumList(page);
			},
			prevClick(page) {
				this.getForumList(page);
			},
			sizeChange(size){
				this.pageSize = size
				this.getForumList(1);
			},
			nextClick(page) {
				this.getForumList(page);
			},
			toForumAdd() {
				this.$router.push('/index/forumAdd');
			},
			toForumDetail(item) {
				this.$router.push({path: '/index/forumDetail', query: {id: item.id}});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.forum-preview {
				padding: 0 10%;
				margin: 0px auto;
				align-content: flex-start;
				background: none;
				display: flex;
				width: 100%;
				align-items: flex-start;
				position: relative;
				flex-wrap: wrap;
				.forum-title {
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
		.list-form-pv {
						padding: 10px;
						margin: 10px auto;
						background: linear-gradient(180deg, #FFFFFF 0%, #e8f0fa 100%);
						border-radius: 12px;
						display: flex;
						width: 90%;
						justify-content: center;
						align-items: center;
						flex-wrap: wrap;
						height: auto;
						.search-item {
								margin: 0 10px;
								::v-deep .el-form-item__content {
										display: flex;
										align-items: center;
									}
				.el-input {
										width: 100%;
									}
				.el-input ::v-deep .el-input__inner {
										border: 1px solid #ddd;
										border-radius: 0px;
										padding: 0 10px;
										margin: 0;
										outline: none;
										color: #666;
										background: none;
										width: 500px;
										font-size: 16px;
										line-height: 42px;
										height: 42px;
									}
			}
			.search-btn-item {
								display: flex;
								.searchBtn {
										cursor: pointer;
										border: 0;
										border-radius: 20px;
										padding: 0px 15px;
										margin: 0 10px 0 0;
										outline: none;
										background: #6a9bd8;
										width: auto;
										font-size: 16px;
										line-height: 42px;
										height: 42px;
										.icon {
												margin: 0 5px 0 0;
												color: #fff;
											}
				}

				.searchBtn:hover {
										opacity: 0.8;
									}

				.pubBtn {
										cursor: pointer;
										border: 0;
										border-radius: 20px;
										padding: 0px 15px;
										margin: 0 10px 0 0;
										outline: none;
										color: #fff;
										background: #6a9bd8;
										width: auto;
										font-size: 16px;
										line-height: 42px;
										height: 42px;
										.icon {
												margin: 0 5px 0 0;
												color: #fff;
												font-size: 16px;
											}
				}

				.pubBtn:hover {
										opacity: 0.8;
									}
			}
		}
		.category-list {
						border: 0px solid #eee;
						padding: 0px 0 20px;
						margin: 20px 30px 0 0;
						background: #f5f8fc;
						border-radius: 12px;
						display: flex;
						width: 299px;
						justify-content: center;
						flex-wrap: wrap;
						height: auto;
						order: 3;
						.item {
								cursor: pointer;
								padding: 5px 10px;
								margin: 10px auto 0;
								color: #333;
								font-size: 16px;
								border-color: #efefef;
								line-height: 50px;
								background: #fff;
								width: 88%;
								border-width: 0 0 0px 0;
								border-style: solid;
								text-align: center;
								height: auto;
							}

			.item:hover {
								color: #fff;
								background: #6a9bd8;
							}

			.item.active {
								padding: 5px 10px;
								margin: 10px auto 0;
								color: #fff;
								background: #6a9bd8;
								width: 88%;
							}
		}
		.z-box {
						padding: 0;
						margin: 20px 0 0 0;
						align-content: space-between;
						flex: 1;
						display: flex;
						width: calc(100% - 350px);
						flex-wrap: wrap;
						order: 4;
						.section-content {
								cursor: pointer;
								border-radius: 10px;
								padding: 20px;
								margin: 0 10px 20px;
								background: #f5f8fc;
								display: flex;
								width: calc(100% - 0px);
								box-shadow: 0 1px 6px rgba(100,140,200,0.06);
								border-color: #eee;
								border-width: 0px;
								align-items: center;
								border-style: solid;
								.item-img {
										border-radius: 40px;
										margin: 0 10px 0 0;
										width: 40px;
										transition: all .4s;
										height: 40px;
									}
				.item-title {
										color: #333;
										flex: 1;
										font-size: 16px;
									}
				.item-user {
										margin: 0 20px 0 0;
										color: #666;
										font-size: 15px;
									}
				.item-time {
										color: #999;
										font-size: 15px;
									}
			}
			.section-content:hover {
								background: #6a9bd8;
								.item-title {
										color: #FFFFFF;
									}
				.item-user {
										color: #2c3e6b;
									}
				.item-time {
										color: #2c3e6b;
									}
			}
		}
	}
</style>
