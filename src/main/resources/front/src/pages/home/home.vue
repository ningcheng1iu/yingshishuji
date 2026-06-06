<template>
	<div class="home-preview">

		<!-- 欢迎区域 -->
		<div class="welcome-section">
			<div class="welcome-bg"></div>
			<div class="welcome-content">
				<h1 class="welcome-title">📚 探索知识的海洋</h1>
				<p class="welcome-subtitle">发现您的下一本好书，开启阅读之旅</p>
				<div class="search-box">
					<el-input v-model="searchKeyword" placeholder="搜索书籍名称或作者..." @keyup.enter="handleSearch">
						<i slot="prefix" class="icon iconfont icon-sousuo10"></i>
					</el-input>
					<el-button type="primary" @click="handleSearch">搜索</el-button>
				</div>
			</div>
		</div>

		<!-- 滚动书籍文案 -->
		<div class="book-quotes-bar">
			<div class="quotes-track">
				<span class="quote-item" v-for="(q, i) in bookQuotes" :key="i">
					<span class="quote-icon">📖</span> {{q}}
				</span>
				<span class="quote-item" v-for="(q, i) in bookQuotes" :key="'d'+i">
					<span class="quote-icon">📖</span> {{q}}
				</span>
			</div>
		</div>

		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">系统公告</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<div class="list list30 index-pv1">
				<div class="list30-div">
					<div class="list-body-left">
						<div class="list-item1" v-if="newsList.length" @click="toDetail('newsDetail', newsList[0])">
							<div class="img">
								<img :src="baseUrl + (newsList[0].picture?newsList[0].picture.split(',')[0]:'')">
							</div>
							<div class="infoBox">
								<div class="name">{{newsList[0].title}}</div>
								<div class="time-item">date：{{newsList[0].addtime}}</div>
							</div>
						</div>
						<div class="list-item2" v-if="newsList.length>1" @click="toDetail('newsDetail', newsList[1])">
							<div class="img">
								<img :src="baseUrl + (newsList[1].picture?newsList[1].picture.split(',')[0]:'')">
							</div>
							<div class="infoBox">
								<div class="name">{{newsList[1].title}}</div>
								<div class="time-item">date：{{newsList[1].addtime}}</div>
							</div>
						</div>
					</div>
					<div class="list-body-right">
						<div class="list-item" v-for="(item,index) in newsList" :key="index" @click="toDetail('newsDetail', item)" v-if="index>1&&index<(Number(3) + 2)">
							<div class="date-box">
								<div class="text">Day</div>
								<div class="day">{{item.addtime}}</div>
							</div>
							<div class="infoBox">
								<div class="name">{{item.title}}</div>
								<div class="desc">{{item.introduction}}</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
		<!-- 推荐书籍 -->
		<div id="animate_recommendshujixinxi" class="recommend animate__animated">
			<div class="section-header">
				<div class="section-title">
					<span class="icon">✨</span>
					<span class="text">精选推荐</span>
				</div>
				<span class="section-subtitle">为您推荐优质书籍</span>
			</div>
			<div class="book-grid">
				<div v-for="(item,index) in shujixinxiRecommend" class="book-card" :key="index" @click="toDetail('shujixinxiDetail', item)">
					<div class="book-cover-wrapper">
						<img v-if="preHttp(item.tushutupian)&&preHttp2(item.tushutupian)" :src="item.tushutupian" alt="书籍封面" />
						<img v-else-if="preHttp(item.tushutupian)" :src="item.tushutupian.split(',')[0]" alt="书籍封面" />
						<img v-else :src="baseUrl + (item.tushutupian?item.tushutupian.split(',')[0]:'')" alt="书籍封面" />
						<!-- 评分标签 -->
						<div class="score-badge" :class="getScoreClass(item.totalscore)">
							<span class="score-icon">★</span>
							<span class="score-num">{{item.totalscore || '0'}}</span>
						</div>
						<!-- 分类标签 -->
						<div class="category-tag">{{item.shujifenlei}}</div>
					</div>
					<div class="book-info">
						<h3 class="book-title">{{item.shujimingcheng}}</h3>
						<p class="book-author">{{item.zuozhe || '未知作者'}}</p>
						<div class="book-stats">
							<span class="stat-item">
								<i class="icon iconfont icon-zan10"></i>
								<span>{{item.thumbsupnum}}</span>
							</span>
							<span class="stat-item">
								<i class="icon iconfont icon-shoucang10"></i>
								<span>{{item.storeupnum}}</span>
							</span>
							<span class="stat-item">
								<i class="icon iconfont icon-chakan2"></i>
								<span>{{item.clicknum}}</span>
							</span>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('shujixinxi')">
				<span class="text">查看更多推荐</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 推荐书籍结束 -->
		<!-- 热门排行 -->
		<div id="animate_listshujixinxi" class="lists animate__animated">
			<div class="section-header">
				<div class="section-title">
					<span class="icon">🔥</span>
					<span class="text">热门排行榜</span>
				</div>
				<span class="section-subtitle">最受欢迎的书籍</span>
			</div>
			<div class="ranking-container">
				<div v-for="(item,index) in shujixinxiList" class="ranking-card" :key="index" @click="toDetail('shujixinxiDetail', item)">
					<!-- 排名徽章 -->
					<div class="rank-badge" :class="getRankClass(index)">{{index + 1}}</div>
					<div class="ranking-cover">
						<img v-if="preHttp(item.tushutupian)&&preHttp2(item.tushutupian)" :src="item.tushutupian" alt="书籍封面" />
						<img v-else-if="preHttp(item.tushutupian)" :src="item.tushutupian.split(',')[0]" alt="书籍封面" />
						<img v-else :src="baseUrl + (item.tushutupian?item.tushutupian.split(',')[0]:'')" alt="书籍封面" />
						<!-- 评分标签 -->
						<div class="score-badge-small" :class="getScoreClass(item.totalscore)">
							<span class="score-icon">★</span>
							<span class="score-num">{{item.totalscore || '0'}}</span>
						</div>
					</div>
					<div class="ranking-info">
						<h3 class="ranking-title">{{item.shujimingcheng}}</h3>
						<p class="ranking-author">{{item.zuozhe || '未知作者'}}</p>
						<div class="ranking-stats">
							<span class="stat-item">
								<i class="icon iconfont icon-chakan2"></i>
								<span>{{item.clicknum}} 阅读</span>
							</span>
							<span class="stat-item">
								<i class="icon iconfont icon-zan10"></i>
								<span>{{item.thumbsupnum}} 赞</span>
							</span>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('shujixinxi')">
				<span class="text">查看完整榜单</span>
				<i class="icon iconfont icon-zhankai16"></i>
			</div>
		</div>
		<!-- 热门排行结束 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],
				shujixinxiRecommend: [],
				shujixinxiList: [],
				searchKeyword: '',
				bookQuotes: [
					'书籍是人类进步的阶梯 —— 高尔基',
					'读一本好书，就是和一个高尚的人谈话 —— 歌德',
					'书到用时方恨少，事非经过不知难',
					'阅读一切好书如同和过去最杰出的人谈话 —— 笛卡尔',
					'生活里没有书籍，就好像没有阳光 —— 莎士比亚',
					'好的书籍是最贵重的珍宝 —— 别林斯基',
				],
			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendshujixinxi',css:'animate__'},
					{id:'animate_listshujixinxi',css:'animate__'},
					{id:'animate_newsnews',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getNewsList() {
				let data = {
					page: 1,
					limit: 5,
					sort: 'addtime',
					order: 'desc'
				}
				this.$http.get('news/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.newsList = res.data.data.list;
					
					}
				});
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
				autoSortUrl = "shujixinxi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "shujixinxi/autoSort2";
				}
				data = {
							page: 1,
							limit: 5,
						}
				data['sfsh'] = '是'
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.shujixinxiRecommend = res.data.data.list;
					}
				});
			
				data = {
					page: 1,
					limit: 8,
				}
				data['sort'] = 'clicknum'
				data['order']= 'desc'
				data['sfsh']= '是'

				this.$http.get('shujixinxi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.shujixinxiList = res.data.data.list;
					}
				});
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			},
			handleSearch() {
				if (this.searchKeyword.trim()) {
					this.$router.push({path: '/index/shujixinxi', query: {keyword: this.searchKeyword.trim()}});
				}
			},
			getScoreClass(score) {
				score = Number(score) || 0;
				if (score >= 4.5) return 'score-excellent';
				if (score >= 4.0) return 'score-good';
				if (score >= 3.0) return 'score-medium';
				return 'score-low';
			},
			getRankClass(index) {
				if (index === 0) return 'rank-gold';
				if (index === 1) return 'rank-silver';
				if (index === 2) return 'rank-bronze';
				return '';
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	/* 滚动文案动画 */
	@keyframes scrollQuotes {
		0% { transform: translateX(0); }
		100% { transform: translateX(-50%); }
	}
	/* 渐变背景动画 */
	@keyframes gradientShift {
		0% { background-position: 0% 50%; }
		50% { background-position: 100% 50%; }
		100% { background-position: 0% 50%; }
	}
	.home-preview {
		margin: 0 auto;
		overflow: hidden;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		/* 欢迎区域 */
		.welcome-section {
			width: 100%;
			position: relative;
			height: 320px;
			overflow: hidden;
			order: 0;
			.welcome-bg {
				position: absolute;
				top: 0;
				left: 0;
				width: 100%;
				height: 100%;
				background: linear-gradient(135deg, #6a9bd8 0%, #8bb8e8 50%, #7baed8 100%);
				background-size: 200% 200%;
				animation: gradientShift 8s ease infinite;
			}
			.welcome-content {
				position: relative;
				z-index: 1;
				padding: 60px 10%;
				text-align: center;
				.welcome-title {
					margin: 0 0 16px;
					color: #fff;
					font-size: 36px;
					font-weight: 700;
					text-shadow: 0 2px 10px rgba(0,0,0,0.15);
				}
				.welcome-subtitle {
					margin: 0 0 30px;
					color: rgba(255,255,255,0.9);
					font-size: 18px;
				}
				.search-box {
					display: flex;
					max-width: 600px;
					margin: 0 auto;
					.el-input {
						flex: 1;
						border-radius: 30px 0 0 30px;
						border: none;
						box-shadow: 0 4px 20px rgba(0,0,0,0.15);
						input {
							padding: 14px 24px;
							font-size: 16px;
						}
					}
					.el-button {
						border-radius: 0 30px 30px 0;
						padding: 0 32px;
						font-size: 16px;
						box-shadow: 0 4px 20px rgba(0,0,0,0.15);
					}
				}
			}
		}
		/* 滚动书籍文案 */
		.book-quotes-bar {
			width: 100%;
			overflow: hidden;
			background: linear-gradient(135deg, #f8fafc 0%, #f0f4ff 100%);
			padding: 12px 0;
			order: 1;
			border-bottom: 1px solid #e8edf3;
			.quotes-track {
				display: flex;
				white-space: nowrap;
				animation: scrollQuotes 35s linear infinite;
				.quote-item {
					padding: 0 50px;
					color: #5a7a9e;
					font-size: 14px;
					letter-spacing: 1px;
					flex-shrink: 0;
					.quote-icon {
						margin-right: 6px;
					}
				}
			}
		}
		.news {
			padding: 0 11% 40px;
			margin: 40px auto;
			background: #fff;
			border-radius: 16px;
			box-shadow: 0 2px 16px rgba(100,130,180,0.07);
			width: 100%;
			position: relative;
			order: 12;
			.news_title_box {
				margin: 20px auto;
				display: flex;
				width: 100%;
				flex-wrap: wrap;
				.news_title {
					padding: 0;
					color: #2c3e6b;
					background: none;
					font-weight: 700;
					display: block;
					width: 100%;
					font-size: 26px;
					line-height: 1.5;
					text-align: center;
					order: 2;
				}
				.news_subhead {
					margin: 0;
					color: #8899b0;
					font-weight: 400;
					display: block;
					width: 100%;
					font-size: 14px;
					line-height: 2;
					text-align: center;
					order: 2;
					text-transform: uppercase;
					letter-spacing: 3px;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: translateY(-3px);
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: scale(1.03);
				transition: 0.3s;
			}
			.list30 {
				padding: 20px 0;
				overflow: hidden;
				clear: both;
				width: 100%;
				.list30-div {
					padding: 0;
					margin: 0 auto;
					overflow: hidden;
					width: 100%;
					clear: both;
					.list-body-left {
						margin: -15px 0 0 10px;
						overflow: hidden;
						width: calc(50% - 10px);
						float: right;
						.list-item1 {
							margin: 15px 2% 0 0;
							background: #f5f8fc;
							border-radius: 12px;
							display: block;
							width: 49%;
							float: left;
							transition: all 0.3s;
							overflow: hidden;
							.img {
								padding: 0;
								overflow: hidden;
								background: #eef3f9;
								width: 100%;
								height: auto;
								img {
									object-fit: cover;
									width: 100%;
									transition: 0.3s;
									height: 200px;
								}
							}
							.infoBox {
								padding: 16px 14px;
								.name {
									margin: 0;
									overflow: hidden;
									white-space: nowrap;
									font-weight: 500;
									font-size: 15px;
									color: #2c3e6b;
									text-overflow: ellipsis;
								}
								.time-item {
									margin: 8px 0 0;
									color: #8899b0;
									font-size: 12px;
								}
							}
						}
						.list-item1:hover {
							cursor: pointer;
							box-shadow: 0 4px 16px rgba(100,130,180,0.12);
							transform: translateY(-2px);
						}
						.list-item2 {
							margin: 15px 0 0;
							background: #f5f8fc;
							border-radius: 12px;
							display: block;
							width: 49%;
							float: left;
							transition: all 0.3s;
							overflow: hidden;
							.img {
								padding: 0;
								overflow: hidden;
								background: #eef3f9;
								width: 100%;
								height: auto;
								img {
									object-fit: cover;
									width: 100%;
									transition: 0.3s;
									height: 200px;
								}
							}
							.infoBox {
								padding: 16px 14px;
								.name {
									margin: 0;
									overflow: hidden;
									white-space: nowrap;
									font-weight: 500;
									font-size: 15px;
									color: #2c3e6b;
									text-overflow: ellipsis;
								}
								.time-item {
									margin: 8px 0 0;
									color: #8899b0;
									font-size: 12px;
								}
							}
						}
						.list-item2:hover {
							cursor: pointer;
							box-shadow: 0 4px 16px rgba(100,130,180,0.12);
							transform: translateY(-2px);
						}
					}
					.list-body-right {
						margin: -10px 0 0;
						flex-direction: column;
						display: flex;
						width: calc(50% - 10px);
						float: right;
						.list-item {
							margin: 10px 0;
							overflow: hidden;
							color: #2c3e6b;
							background: #f5f8fc;
							border-radius: 12px;
							flex: 1;
							display: block;
							transition: all 0.3s;
							.date-box {
								padding: 20px 14px;
								color: #fff;
								background: #6a9bd8;
								width: 110px;
								font-size: 13px;
								float: left;
								text-align: center;
								border-radius: 12px 0 0 12px;
								.text {
									text-transform: uppercase;
									display: block;
									font-size: 16px;
									font-weight: 600;
								}
								.day {
									font-size: 11px;
									opacity: 0.85;
								}
							}
							.infoBox {
								padding: 14px;
								margin: 0 0 0 110px;
								.name {
									margin: 0;
									overflow: hidden;
									white-space: nowrap;
									font-weight: 500;
									font-size: 15px;
									text-overflow: ellipsis;
								}
								.desc {
									margin: 6px 0 0;
									overflow: hidden;
									color: #8899b0;
									font-size: 13px;
									height: 38px;
								}
							}
						}
						.list-item:hover {
							cursor: pointer;
							box-shadow: 0 4px 16px rgba(100,130,180,0.12);
							transform: translateY(-2px);
						}
					}
				}
			}
			.moreBtn {
				border: 1px solid #c0d0e4;
				cursor: pointer;
				border-radius: 20px;
				margin: 15px auto 0;
				background: none;
				display: none;
				width: 120px;
				line-height: 36px;
				text-align: center;
				.text {
					margin: 0;
					color: #6a9bd8;
					font-size: 14px;
					order: 2;
				}
				.icon {
					color: #6a9bd8;
					background: none;
					display: none;
					width: 23px;
					font-size: 14px;
					height: 7px;
				}
			}
		}
		.recommend {
			padding: 50px 10%;
			margin: 40px auto;
			background: #fff;
			width: 100%;
			position: relative;
			order: 4;
			border-radius: 20px;
			box-shadow: 0 4px 24px rgba(100,130,180,0.06);
			.section-header {
				text-align: center;
				margin-bottom: 40px;
				.section-title {
					display: flex;
					align-items: center;
					justify-content: center;
					margin-bottom: 8px;
					.icon {
						font-size: 28px;
						margin-right: 10px;
					}
					.text {
						color: #2c3e6b;
						font-size: 28px;
						font-weight: 700;
					}
				}
				.section-subtitle {
					color: #8899b0;
					font-size: 14px;
				}
			}
			.book-grid {
				display: grid;
				grid-template-columns: repeat(5, 1fr);
				gap: 24px;
			}
			.book-card {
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
					height: 320px;
					overflow: hidden;
					img {
						object-fit: cover;
						width: 100%;
						height: 100%;
						transition: transform 0.35s ease;
					}
					&:hover img {
						transform: scale(1.05);
					}
					/* 评分徽章 */
					.score-badge {
						position: absolute;
						top: 12px;
						right: 12px;
						display: flex;
						align-items: center;
						padding: 6px 10px;
						border-radius: 20px;
						font-size: 14px;
						font-weight: 600;
						color: #fff;
						box-shadow: 0 2px 8px rgba(0,0,0,0.15);
						.score-icon {
							margin-right: 4px;
						}
					}
					.score-badge.score-excellent {
						background: linear-gradient(135deg, #4CAF50, #66BB6A);
					}
					.score-badge.score-good {
						background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
					}
					.score-badge.score-medium {
						background: linear-gradient(135deg, #FFB74D, #FFCA28);
					}
					.score-badge.score-low {
						background: linear-gradient(135deg, #EF5350, #E53935);
					}
					/* 分类标签 */
					.category-tag {
						position: absolute;
						top: 12px;
						left: 12px;
						padding: 4px 12px;
						background: rgba(255,255,255,0.9);
						border-radius: 12px;
						font-size: 12px;
						color: #5a7a9e;
						font-weight: 500;
					}
				}
				.book-info {
					padding: 16px;
					.book-title {
						margin: 0 0 8px;
						font-size: 17px;
						font-weight: 600;
						color: #2c3e6b;
						overflow: hidden;
						white-space: nowrap;
						text-overflow: ellipsis;
					}
					.book-author {
						margin: 0 0 12px;
						font-size: 14px;
						color: #8899b0;
					}
					.book-stats {
						display: flex;
						justify-content: space-around;
						.stat-item {
							display: flex;
							align-items: center;
							font-size: 13px;
							color: #8899b0;
							.icon {
								margin-right: 4px;
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0;
				cursor: pointer;
				border-radius: 25px;
				margin: 30px auto 0;
				background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
				display: block;
				width: 180px;
				line-height: 44px;
				text-align: center;
				transition: all 0.3s;
				&:hover {
					transform: translateY(-2px);
					box-shadow: 0 6px 20px rgba(106,155,216,0.3);
				}
				.text {
					margin: 0;
					color: #fff;
					font-size: 15px;
					font-weight: 500;
				}
				.icon {
					color: #fff;
					display: inline-block;
					margin-left: 6px;
				}
			}
		}
		.lists {
			padding: 50px 10%;
			margin: 40px auto;
			background: linear-gradient(135deg, #f5f8fc 0%, #f0f4ff 100%);
			width: 100%;
			position: relative;
			order: 5;
			.section-header {
				text-align: center;
				margin-bottom: 40px;
				.section-title {
					display: flex;
					align-items: center;
					justify-content: center;
					margin-bottom: 8px;
					.icon {
						font-size: 28px;
						margin-right: 10px;
					}
					.text {
						color: #2c3e6b;
						font-size: 28px;
						font-weight: 700;
					}
				}
				.section-subtitle {
					color: #8899b0;
					font-size: 14px;
				}
			}
			.ranking-container {
				display: flex;
				flex-direction: column;
				gap: 16px;
			}
			.ranking-card {
				display: flex;
				align-items: center;
				background: #fff;
				border-radius: 16px;
				padding: 16px;
				cursor: pointer;
				transition: all 0.3s ease;
				border: 1px solid #e8edf3;
				&:hover {
					transform: translateX(8px);
					box-shadow: 0 4px 20px rgba(106,155,216,0.12);
					border-color: #c0d8ef;
				}
				/* 排名徽章 */
				.rank-badge {
					width: 36px;
					height: 36px;
					border-radius: 50%;
					display: flex;
					align-items: center;
					justify-content: center;
					font-size: 16px;
					font-weight: 700;
					color: #8899b0;
					background: #f0f4ff;
					margin-right: 16px;
				}
				.rank-badge.rank-gold {
					background: linear-gradient(135deg, #FFD700, #FFA500);
					color: #fff;
				}
				.rank-badge.rank-silver {
					background: linear-gradient(135deg, #C0C0C0, #A8A8A8);
					color: #fff;
				}
				.rank-badge.rank-bronze {
					background: linear-gradient(135deg, #CD7F32, #B87333);
					color: #fff;
				}
				.ranking-cover {
					position: relative;
					width: 80px;
					height: 100px;
					overflow: hidden;
					border-radius: 10px;
					margin-right: 20px;
					img {
						object-fit: cover;
						width: 100%;
						height: 100%;
					}
					.score-badge-small {
						position: absolute;
						top: 4px;
						right: 4px;
						display: flex;
						align-items: center;
						padding: 3px 6px;
						border-radius: 12px;
						font-size: 11px;
						font-weight: 600;
						color: #fff;
					}
					.score-badge-small.score-excellent {
						background: linear-gradient(135deg, #4CAF50, #66BB6A);
					}
					.score-badge-small.score-good {
						background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
					}
					.score-badge-small.score-medium {
						background: linear-gradient(135deg, #FFB74D, #FFCA28);
					}
					.score-badge-small.score-low {
						background: linear-gradient(135deg, #EF5350, #E53935);
					}
				}
				.ranking-info {
					flex: 1;
					.ranking-title {
						margin: 0 0 6px;
						font-size: 17px;
						font-weight: 600;
						color: #2c3e6b;
					}
					.ranking-author {
						margin: 0 0 10px;
						font-size: 14px;
						color: #8899b0;
					}
					.ranking-stats {
						display: flex;
						gap: 24px;
						.stat-item {
							display: flex;
							align-items: center;
							font-size: 13px;
							color: #8899b0;
							.icon {
								margin-right: 4px;
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0;
				cursor: pointer;
				margin: 30px auto 0;
				background: linear-gradient(135deg, #6a9bd8, #8bb8e8);
				bottom: 50px;
				display: block;
				line-height: 44px;
				border-radius: 25px;
				width: 180px;
				text-align: center;
				transition: all 0.3s;
				&:hover {
					transform: translateY(-2px);
					box-shadow: 0 6px 20px rgba(106,155,216,0.3);
				}
				.text {
					margin: 0;
					color: #fff;
					font-size: 15px;
					font-weight: 500;
				}
				.icon {
					color: #fff;
					display: inline-block;
					margin-left: 6px;
				}
			}
		}
	}
</style>