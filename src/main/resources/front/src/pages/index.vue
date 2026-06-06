<template>
	<div class="main-containers">
		<div class="body-containers">
			<div class="top-container">
				<!-- info -->
				<div class="top_title">
					<span @click="goMenu('/index/home')">基于协同推荐的影视书籍分享平台的设计与实现</span>
				</div>
				<div class="top_tel"></div>
			

				<!-- 消息通知铃铛 -->
			<div class="notification-bell" v-show="Token" @click="checkUnreadMessages">
				<span class="icon iconfont icon-bell"></span>
				<span v-if="hasUnread" class="unread-dot"></span>
			</div>
				<el-dropdown class="dropdown-box" @command="handleCommand" trigger="click">
				<div class="el-dropdown-link" v-show="Token">
					<img class="top_avatar2" v-show="headportrait&&Token" :src="headportrait?baseUrl + headportrait:require('@/assets/avator.png')">
					<span class="top_label2">欢迎</span>
					<span class="top_nickname2">{{username}}</span>
					<span class="icon iconfont icon-xiala"></span>
				</div>
					<div class="el-dropdown-link" v-show="!Token">
						<div class="login-item" @click="toLogin">
							<span class="icon iconfont icon-touxiang03"></span>
							登录
						</div>
					</div>
					<el-dropdown-menu class="top-el-dropdown-menu" slot="dropdown" v-show="Token">
						<el-dropdown-item v-show="notAdmin" class="user-item" :command="'user'">
							<span class="icon iconfont icon-touxiang09"></span>
							个人中心
						</el-dropdown-item>
						<el-dropdown-item class="register-item" :command="'register'">
							<span class="icon iconfont icon-shanchu16"></span>
							退出
						</el-dropdown-item>
					</el-dropdown-menu>
				</el-dropdown>
			</div>


			<div class="menu-preview">
				<el-scrollbar wrap-class="scrollbar-wrapper-horizontal">
					<el-menu class="el-menu-horizontal-demo" :default-active="activeMenu" :unique-opened="true" mode="horizontal" :router="true" @select="handleSelect">
						<div class="userinfo">
						  <el-image v-if="headportrait&&Token" :src="headportrait?baseUrl + headportrait:require('@/assets/avator.png')" fit="cover"></el-image>
						  <div class="nickname">{{username}}</div>
						</div>
						<el-menu-item class="home" index="/index/home" @click.native="goMenu('/index/home')">
							<span class="icon iconfont icon-shouye-zhihui"></span>
							<span>系统首页</span>
						</el-menu-item>
						<el-menu-item  class="item" v-for="(menu, index) in menuList" :index="menu.url" :key="index" @click.native="goMenu(menu.url)">
							<i class="icons" :class="iconArr[index]"></i>
							<span>{{menu.name}}</span>
						</el-menu-item>
						<el-menu-item class="item" v-if="Token" @click.native="goChat" index="chat" disabled>
							<span class="icon iconfont icon-touxiang09"></span>
							<span>
								AI客服
							</span>
						</el-menu-item>
            <!-- 在AI客服按钮旁边添加好友按钮 -->
            <el-menu-item class="item" v-if="Token" @click.native="goFriend" index="friend" disabled>
              <span class="icon iconfont icon-touxiang09"></span>
              <span>好友</span>
            </el-menu-item>
					</el-menu>
				</el-scrollbar>
			</div>

			<div class="banner-preview" v-if="carouselChange()">
				<div class="swiper-container mySwiper3">
					<div class="swiper-wrapper">
						<div class="swiper-slide" v-for="item in carouselList" :key="item.id">
							<div class="swiper-item">
								<el-image v-if="preHttp(item.value)" @click="carouselClick(item.url)" :src="item.value" fit="cover"></el-image>
								<el-image v-else @click="carouselClick(item.url)" :src="baseUrl + item.value" fit="cover"></el-image>
							</div>
						</div>
					</div>
					<div class="banner-hidden">
					</div>
					<!-- Add Pagination -->
					<div class="swiper-pagination"></div>
					<!-- Add Arrows -->
					<div class="swiper-button-next">
						<span class="icon iconfont icon-jiantou18"></span>
					</div>
					<div class="swiper-button-prev">
						<span class="icon iconfont icon-jiantou39"></span>
					</div>
				</div>
			</div>
			<router-view id="scrollView"></router-view>
			
			<div class="bottom-preview">
				<div class="footer"><div v-html="bottomContent"></div></div>
			</div>
		</div>
		
		<el-dialog title="AI客服" :visible.sync="chatFormVisible" width="60%" :before-close="chatClose">
			<div class="chat-content" id="chat-content">
				<div v-bind:key="item.id" v-for="item in chatList">
					<div v-if="item.addtime" style="width: 100%;text-align: center;font-size: 10px;color: #666;">{{timeFormat(item.addtime)}}</div>
					<div v-if="item.ask" class="right-content">
						<div style="display: flex;align-items: flex-start;">
							<el-alert v-if="item.type==1" class="text-content" :title="item.ask" :closable="false"
								type="warning" style="white-space:pre-line;"></el-alert>
							<el-image v-else-if="item.type==2" :src="baseUrl + item.ask" style="width: 150px;height: 150px;" fit="cover" :preview-src-list="[baseUrl + item.ask]"></el-image>
							<video v-else-if="item.type==3" :src="baseUrl + item.ask" style="width: 280px;" controls></video>
							<el-button v-else-if="item.type==4" type="primary" size="mini" @click="download(item.ask)">文件预览</el-button>
							<img :src="item.uimage?(baseUrl + item.uimage.split(',')[0]):require('@/assets/service.png')" style="width: 30px;height: 30px;border-radius: 50%;margin: 0 0 0 5px;" alt="">
						</div>
					</div>
					<div v-else class="left-content">
						<div style="display: flex;align-items: flex-start;">
							<img :src="item.uimage?(baseUrl + item.uimage.split(',')[0]):require('@/assets/AI.png')" style="width: 30px;height: 30px;border-radius: 50%;margin: 0 5px 0 0;" alt="">
							<el-alert v-if="item.type==1" class="text-content" :title="item.reply" :closable="false"
								type="success" style="white-space:pre-line;"></el-alert>
							<el-image v-else-if="item.type==2" :src="baseUrl + item.reply" style="width: 150px;height: 150px;" fit="cover" :preview-src-list="[baseUrl + item.reply]"></el-image>
							<video v-else-if="item.type==3" :src="baseUrl + item.reply" style="width: 280px;" controls></video>
							<el-button v-else-if="item.type==4" type="primary" size="mini" @click="download(item.reply)">文件预览</el-button>
						</div>
					</div>
					<div class="clear-float"></div>
				</div>
			</div>
			<div v-if="aiLoading" v-loading="true" element-loading-background="rgba(255, 255, 255, 0.2)" style="text-align: center">
				AI正在解答您的问题，请稍后...
			</div>
			<div slot="footer" class="dialog-footer">
				<div v-if="askShow"
					style="padding-bottom: 10px;display: flex;align-items: center;justify-content: center;">
					<el-upload class="upload-demo" :action="uploadUrl" :on-success="uploadSuccess" accept="image/*"
						:show-file-list="false">
						<el-button size="mini" type="success">上传图片</el-button>
					</el-upload>
					<el-upload class="upload-demo" :action="uploadUrl" :on-success="uploadSuccess2" accept="video/*"
						:show-file-list="false">
						<el-button size="mini" type="success" style="margin: 0 0 0 10px;">上传视频</el-button>
					</el-upload>
					<el-upload class="upload-demo" :action="uploadUrl" :on-success="uploadSuccess3"
						:show-file-list="false">
						<el-button size="mini" type="success" style="margin: 0 0 0 10px;">上传文件</el-button>
					</el-upload>
					<el-button size="mini" type="primary" style="margin: 0 0 0 10px;" @click="askChange">
						转{{askType==1?'人工服务':'智能回复'}}</el-button>
				</div>
				<div style="width: 100%;display: flex;align-items: center;justify-content: space-between;">
					<img style="width: 30px;cursor: pointer;" @click="askShow = !askShow" src="../assets/jiahao.png">
					<el-input @keydown.enter.native="addChat(null)" v-model="form.ask" placeholder="请输入内容" style="width: calc(100% - 110px);">
					</el-input>
					<el-button type="primary" @click="addChat(null)">发送</el-button>
					<div style="position: relative;" v-if="askType==2">
						<span @click="showEmoji=!showEmoji" class="icon iconfont icon-gerenzhongxin-zhihui" style="font-size: 30px;color: #666;cursor: pointer;"></span>
						<picker
							:include="['people', 'Smileys']"
							:showSearch="false"
							:showPreview="false"
							:showCategories="false"
							@select="addEmoji"
							v-if="showEmoji"
							:backgroundImageFn="((set,sheetSize)=>{
								return require('@/assets/32.png')
							})"
							style="position: absolute;bottom: 40px;left: -100px;"
						/>
					</div>
				</div>
			</div>
		</el-dialog>
		<div class="audioAnimation-box" :class="showType?'audioAnimation-box1':''" v-if="audio.length"
			:style="{'transform':audio[audioIndex].lrc&&audio[audioIndex].lrc!=''?'rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 98px, 0px)':'rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 68px, 0px)'}"
			style="width: 100%;position: fixed;bottom: 0;left: 0;z-index: 99999;" @mouseover="showmouseover">
			<div @click="suoClick"
				style="position: absolute;top: -20px;right: 40%;background: #fff;border-radius: 50% 50% 0 0;font-size: 0;width: 30px;height: 30px;display: flex;justify-content: center;align-items: center;cursor: pointer;">
				<img v-if="suoType" style="width: 20px;height: 20px;" src="../assets/suo.png">
				<img v-else style="width: 20px;height: 20px;" src="../assets/jiesuo.png">
			</div>
			<aplayer :float="true" :volume="1" repeat="repeat-all" ref="aplayer" id="aplayer" :music="audio[audioIndex]" @timeupdate="timeChange" @play="playing"
				:list="audio" :showLrc="audio[audioIndex].lrc&&audio[audioIndex].lrc!=''?true:false" :listFolded="true" :autoplay="true" listMaxHeight="180px" :lrcType="1"></aplayer>
		</div>
	</div>
</template>

<script>
	import Vue from 'vue'
	import Swiper from "swiper";
	import axios from 'axios'
	import { Picker } from "emoji-mart-vue";
	import timeMethod from '@/common/timeMethod'
	import {
		WebsocketMixin
	} from '@/mixins/WebsocketMixin'
export default {
	components:{
		Picker
	},
	mixins: [WebsocketMixin],
	data() {
		return {
			activeIndex: '0',
			baseUrl: '',
			carouselList: [],
			carouselForm: {
				inHome: true,
				inOther: true,
			},
			mySwiper3Timer: null,
			menuList: [],
			askType: 1, //1为智能回复 2为人工服务
			chatFormVisible: false,
			chatList: [],
			headers: {
				Token: localStorage.getItem('frontToken')
			},
			uploadUrl: this.$config.baseUrl + 'file/upload',
			askShow: false,
			aiLoading: false,
			showEmoji: false,
			form: {
				ask: '',
			},
			headportrait: localStorage.getItem('frontHeadportrait')?localStorage.getItem('frontHeadportrait'):'',
				Token: localStorage.getItem('frontToken'),
				username: localStorage.getItem('username'),
				hasUnread: false,
				unreadFromFriend: false,
				unreadFriendNames: [],
			notAdmin: localStorage.getItem('frontSessionTable')!='"users"',
			iconArr: [
				'el-icon-star-off',
				'el-icon-goods',
				'el-icon-warning',
				'el-icon-question',
				'el-icon-info',
				'el-icon-help',
				'el-icon-picture-outline-round',
				'el-icon-camera-solid',
				'el-icon-video-camera-solid',
				'el-icon-video-camera',
				'el-icon-bell',
				'el-icon-s-cooperation',
				'el-icon-s-order',
				'el-icon-s-platform',
				'el-icon-s-operation',
				'el-icon-s-promotion',
				'el-icon-s-release',
				'el-icon-s-ticket',
				'el-icon-s-management',
				'el-icon-s-open',
				'el-icon-s-shop',
				'el-icon-s-marketing',
				'el-icon-s-flag',
				'el-icon-s-comment',
				'el-icon-s-finance',
				'el-icon-s-claim',
				'el-icon-s-opportunity',
				'el-icon-s-data',
				'el-icon-s-check'
			],
			bottomContent: '',
			musicType: false,
			showTimer: null,
			showType: false,
			suoType:false,
			indexBgUrl: '',
		}
	},
	async created() {
		this.$http.get('config/info?name=fTopLogo',).then(rs=>{this.indexLogoUrl = rs.data.data?rs.data.data.value:''})
		this.baseUrl = this.$config.baseUrl;
		this.menuList = this.$config.indexNav;
		this.getCarousel();
		if(localStorage.getItem('frontToken') && localStorage.getItem('frontToken')!=null) {
						this.getSession()
						this.loadUnreadCount()
					}
				},
				mounted() {
		this.activeIndex = localStorage.getItem('keyPath') || '0';
		this.musicType = localStorage.getItem('musicType') ? true : false;


		// banner
		setTimeout(()=>{
			this.mySwiper3Timer = new Swiper(".mySwiper3", {"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"pagination":{"el":".swiper-pagination","clickable":true},"slidesPerView":3,"speed":300,"autoplay":{"delay":2500,"disableOnInteraction":false},"effect":"fade"})
		}, 500)

	},
	computed: {
		activeMenu() {
			const route = this.$route
			const {
				meta,
				path
			} = route
			// if st path, the sidebar will highlight the path you sete
			if (meta.activeMenu) {
				return meta.activeMenu
			}
			return path
		},
		audioIndex: {
			get() {
				return this.$store.state.app.audioIndex
			},
			set(val) {
				return this.$store.state.app.audioIndex = val
			}
		},
		audio: {
			get() {
				return this.$store.state.app.audio
			},
			set(val) {
				return this.$store.state.app.audio = val
			}
		},
	},
	watch: {
			$route(newValue) {
				let that = this
				let url = window.location.href
				let arr = url.split('#')
				for (let x in this.menuList) {
					if (newValue.path == this.menuList[x].url) {
						this.activeIndex = x
					}
				}
				this.Token = localStorage.getItem('frontToken')
				// 路由变化时重新加载未读消息数量
				if(this.Token) {
					this.loadUnreadCount()
				}
				if(arr[1]!='/index/home'){
					var element = document.getElementById('scrollView');
					var distance = element.offsetTop;
					window.scrollTo( 0, distance )
				}else{
					setTimeout(()=>{
						window.scrollTo( 0, 0 )
					},100)
				}
			},
		headportrait(){
			this.$forceUpdate()
		},
		audio(newValue) {
			this.audioIndex = this.$store.state.app.audioIndex
		},
		audioIndex() {
			this.showmouseover()
			this.$nextTick(() => {
				this.$refs.aplayer.play()
			})
			this.$forceUpdate()
		},
	},
	methods: {
		preHttp(str) {
			return str && str.substr(0,4)=='http';
		},

    goFriend() {
      if(!localStorage.getItem('frontToken')) {
        this.toLogin();
        return;
      }
      this.$router.push('/index/friend');
    },
    // 加载未读消息状态（只有好友的未读消息才显示红点）
    loadUnreadCount() {
      this.$http.get('friend/chat/unread').then(res => {
        if (res.data.code == 0) {
          let friendUnread = 0;
          res.data.data.forEach(item => {
            // 只有好友发送的消息且有未读数量才计入
            if (item.senduserid && item.count > 0) {
              friendUnread += item.count;
            }
          });
          // 只有好友的未读消息才显示红点
          this.hasUnread = friendUnread > 0;
        }
      });
    },
    // 检查未读消息
    checkUnreadMessages() {
      if (this.hasUnread) {
        this.$message.info('您有未读消息，点击查看');
        this.$router.push('/index/friend');
      } else {
        this.$message.success('暂无未读消息');
      }
    },




		async getSession() {
			await this.$http.get(`${localStorage.getItem('UserTableName')}/session`, {emulateJSON: true}).then(async res => {
				if (res.data.code == 0) {
					localStorage.setItem('sessionForm',JSON.stringify(res.data.data))
					localStorage.setItem('frontUserid', res.data.data.id);
					if(res.data.data.vip) {
						localStorage.setItem('vip', res.data.data.vip);
					}
					if(res.data.data.touxiang) {
						this.headportrait = res.data.data.touxiang
						localStorage.setItem('frontHeadportrait', res.data.data.touxiang);
					} else if(res.data.data.headportrait) {
						this.headportrait = res.data.data.headportrait
						localStorage.setItem('frontHeadportrait', res.data.data.headportrait);
					}
				}
			});
		},
		handleSelect(keyPath) {
			if (keyPath) {
				localStorage.setItem('keyPath', keyPath)
			}
		},
		toLogin() {
		  this.$router.push('/login');
		},
		async logout() {
			await this.$http.post(`${localStorage.getItem('frontSessionTable')}/logout`).then(rs=>{
				localStorage.clear();
				Vue.http.headers.common['Token'] = "";
				this.$router.push('/index/home');
				this.activeIndex = '0'
				localStorage.setItem('keyPath', this.activeIndex)
				this.Token = ''
				this.$forceUpdate()
				this.$message({
					message: '登出成功',
					type: 'success',
					duration: 1000,
				});
			})
		},
		getCarousel() {
			this.$http.get('config/list', {params: {type: 1,limit: 100,type: 1}}).then(res => {
				if (res.data.code == 0) {
					this.carouselList = res.data.data.list;
				}
			});
		},
		// 轮播图跳转
		carouselClick(url) {
			if (url) {
				if (url.indexOf('https') != -1) {
					window.open(url)
				} else {
					this.$router.push(url)
				}
			}
		},
		carouselChange(){
			let url = window.location.href
			let arr = url.split('#')
			return (this.carouselForm.inHome&&arr[1]=='/index/home')||(this.carouselForm.inOther&&arr[1]!='/index/home')
		},
		chatTimeChange() {
			let chatList = JSON.parse(JSON.stringify(this.chatList)).reverse()
			if(!chatList.length) {
				return true
			}
			if(chatList[0].reply&&chatList[0].reply=="您好，有什么可以帮您？") {
				return false
			}
			let lastTime = new Date().getTime();
			const currentTime = new Date(chatList[0].addtime).getTime();
			const timeDiff = (currentTime - lastTime) / 1000 / 60; // 转换为分钟
			if (timeDiff < 3) {
				return false
			}
			return true
		},
		formatMessages(messages) {
			let lastTime = null;
			messages.forEach((message, index) => {
				const currentTime = new Date(message.addtime).getTime();
				if (lastTime !== null) {
					const timeDiff = (currentTime - lastTime) / 1000 / 60; // 转换为分钟
					if (timeDiff < 3) {
						message.addtime = ''; // 如果小于3分钟，不显示时间
					}
				}
				lastTime = currentTime;
			});
			return messages;
		},
		timeFormat(time) {
			const Time = timeMethod.getTime(time).split("T");
			//当前消息日期属于周
			const week = timeMethod.getDateToWeek(time);
			//当前日期0时
			const nti = timeMethod.setTimeZero(timeMethod.getNowTime());
			//消息日期当天0时
			const mnti = timeMethod.setTimeZero(timeMethod.getTime(time));
			//计算日期差值
			const diffDate = timeMethod.calculateTime(nti, mnti);
			//本周一日期0时 （后面+1是去除当天时间）
			const fwnti = timeMethod.setTimeZero(timeMethod.countDateStr(-timeMethod.getDateToWeek(timeMethod
				.getNowTime()).weekID + 1));
			//计算周日期差值
			const diffWeek = timeMethod.calculateTime(mnti, fwnti);
		
			if (diffDate === 0) { //消息发送日期减去当天日期如果等于0则是当天时间
				return Time[1].slice(0, 5);
			} else if (diffDate < 172800000) { //当前日期减去消息发送日期小于2天（172800000ms）则是昨天-  一天最大差值前天凌晨00:00:00到今天晚上23:59:59
				return "昨天 " + Time[1].slice(0, 5);
			} else if (diffWeek >= 0) { //消息日期减去本周一日期大于0则是本周
				return week.weekName;
			} else { //其他时间则是日期
				return Time[0].slice(5, 10);
			}
		},
		addEmoji(e) {
			this.form.ask += e.native;
			this.showEmoji = false
		},
		async getChatList() {
			await this.$http.get('chat/list', {params: { userid: Number(localStorage.getItem('frontUserid')), sort: 'addtime', order: 'asc',limit: 1000 }}).then(res => {
				if (res.data.code == 0) {
					this.chatList = this.formatMessages(res.data.data.list);
					let div = document.getElementsByClassName('chat-content')[0]
					setTimeout(() => {
						if (div){
							div.scrollTop = div.scrollHeight
						}
					}, 0)
				}
			});
		},
		addChat(ask=null,type=1) {
			let params = JSON.parse(JSON.stringify(this.form))
			if(params.ask==''&&ask==null){
				this.$message.error('内容不能为空')
				return false
			}
			if(ask){
				params.ask = ask
			}
			params.type = type
			params.uimage = localStorage.getItem('frontHeadportrait')
			params.uname = localStorage.getItem('username')
			params.userid = Number(localStorage.getItem('frontUserid'))
			this.$http.post('chat/add', params).then(res => {
				if (res.data.code == 0) {
					this.getChatList();
					if (this.askType == 1 && ask == null) {
						let ask2 = JSON.parse(JSON.stringify(this.form.ask))
						this.getChathelper(ask2)
					}
					if(this.askType==2){
						this.websocketSend(ask?ask:params.ask)
					}
					this.form.ask = '';
				}
			});
		},
		chatClose() {
			if(this.askType==2){
				this.websocketOnclose();
			}
			this.chatFormVisible = false;
		},
		websocketOnmessage:function(e) {
			this.getChatList()
		},
		async goChat() {
			if(!localStorage.getItem('frontToken')) {
				this.toLogin();
				return;
			}
			await this.getChatList();
			this.askType = 1
			if(this.chatTimeChange()) {
				this.saveChathelper("您好，有什么可以帮您？");
			}
			this.chatFormVisible = true;
		},
		uploadSuccess(res) {
			if (res.code == 0) {
				this.askShow = !this.askShow;
				this.addChat('upload/' + res.file,2)
			}
		},
		uploadSuccess2(res) {
			if (res.code == 0) {
				this.askShow = !this.askShow;
				this.addChat('upload/' + res.file,3)
			}
		},
		uploadSuccess3(res) {
			if (res.code == 0) {
				this.askShow = !this.askShow;
				this.addChat('upload/' + res.file,4)
			}
		},
		download(url){
			if(!url){
				return false
			}
			window.open((location.href.split(this.$config.name).length>1 ? location.href.split(this.$config.name)[0] + this.$config.name + '/' + url :this.$config.baseUrl + url))
		},
		getChathelper(ask) {
			this.aiLoading = true
			let div = document.getElementsByClassName('chat-content')[0]
			console.log(div)
			setTimeout(() => {
				if (div){
					div.scrollTop = div.scrollHeight
				}
			}, 100)
			this.$http.post('deepseek/askai', {
				ask: `${ask}`,
			}).then(res => {
				if (res.data.code == 0) {
					this.aiLoading = false
					this.saveChathelper(res.data.data);
				}else {
					this.aiLoading = false
					this.saveChathelper(res.data.msg)
				}
			});
		},
		saveChathelper(reply) {
			this.$http.post('chat/save', {
				reply: reply,
				userid: Number(localStorage.getItem('frontUserid')),
				type: 1
			}).then(res => {
				if (res.data.code == 0) {
					this.form.ask = '';
					this.getChatList();
				}
			});
		},
		askChange() {
			this.askShow = !this.askShow;
			this.askType = this.askType == 1 ? 2 : 1
			if(this.askType==1) {
				if(this.chatTimeChange()) {
					this.saveChathelper("您好，有什么可以帮您？");
				}
				
				this.websocketOnclose();
			} else if(this.askType==2){
				if(this.chatTimeChange()) {
					this.saveChathelper('您好，在线客服很高兴为您服务！')
				}
				this.initWebSocket(1)
			}
		},
		goMenu(path) {
			this.$router.push(path);
		},
		handleCommand(name){
			if(name == 'register') {
				this.logout()
			}
			else if (name == 'service') {
				this.goChat()
			}
			else if (name == 'user'){
				this.goMenu('/index/center')
			}
			else if (name == 'login'){
				this.toLogin()
			}
		},
		suoClick(){
			this.suoType = !this.suoType
			if(this.suoType){
				clearTimeout(this.showTimer)
			}else{
				this.showmouseover()
			}
		},
		showmouseover() {
			if(this.suoType){
				return false
			}
			let that = this
			clearTimeout(this.showTimer)
			this.showType = true
			this.showTimer = setTimeout(() => {
				that.$refs.aplayer.showList = false;
				that.showType = false

			}, 6000)
		},
		timeChange(e){
			let user = JSON.parse(localStorage.getItem('sessionForm'))
			if(e.target.currentTime>30&&this.audio[this.audioIndex].isfree==0&&(!user||!user.vip||(user.vip&&user.vip!='是'))){
				this.$refs.aplayer.pause()
				if(this.audioIndex==this.audio.length - 1){
					this.$store.state.app.audioIndex = 0
				}else{
					this.$store.state.app.audioIndex++
				}
			}
		},
		playing(e){
			for(let x in this.audio) {
				if(this.audio[x].id == this.$refs.aplayer.currentMusic.id) {
					this.$store.state.app.audioIndex = Number(x)
					break
				}
			}
		},
	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.top-el-dropdown-menu {
		border: 1px solid #e8edf3;
		border-radius: 8px;
		padding: 8px 0;
		box-shadow: 0 4px 16px rgba(100,130,180,0.10);
		margin: 18px 0;
		background: #FFF;
		.service-item {
			border: 0;
			padding: 0 12px;
			margin: 0 8px;
			color: #444;
			background: none;
			width: auto;
			font-size: 14px;
			line-height: 34px;
			height: 34px;
			border-radius: 6px;
			.icon {
				color: inherit;
				font-size: 14px;
			}
		}
		.service-item:hover {
			color: #6a9bd8;
			background: #f0f6fd;
		}
		.user-item {
			border: 0;
			padding: 0 12px;
			margin: 0 8px;
			color: #444;
			background: none;
			width: auto;
			font-size: 14px;
			line-height: 34px;
			height: 34px;
			border-radius: 6px;
			.icon {
				color: inherit;
				font-size: 14px;
			}
		}
		.user-item:hover {
			color: #6a9bd8;
			background: #f0f6fd;
		}
		.register-item {
			border: 0;
			padding: 0 12px;
			margin: 0 8px;
			color: #444;
			background: none;
			width: auto;
			font-size: 14px;
			line-height: 34px;
			height: 34px;
			border-radius: 6px;
			.icon {
				color: inherit;
				font-size: 14px;
			}
		}
		.register-item:hover {
			color: #6a9bd8;
			background: #f0f6fd;
		}
	}
	.main-containers {
		.body-containers {
			padding: 50px 0 0;
			margin: 0;
			background: #f5f8fc;
			min-height: 100vh;
			position: relative;
			.top-container {
				padding: 0 10% 0 10%;
				z-index: 1002;
				color: #2c3e6b;
				display: flex;
				font-size: 15px;
				box-shadow: 0 1px 8px rgba(100,130,180,0.08);
				top: 0;
				background: #fff;
				width: 100%;
				justify-content: flex-end;
				align-items: center;
				position: fixed;
				height: 54px;
				.top_title {
					padding: 0;
					margin: 0 auto 0 0;
					background: none;
					display: block;
					span {
						padding: 0;
						color: #2c3e6b;
						font-weight: 700;
						font-size: 20px;
						line-height: 54px;
						float: left;
						letter-spacing: 1px;
					}
				}
				.top_tel {
					margin: 0 10px;
					color: inherit;
					font-size: inherit;
				}
				/* 消息通知铃铛 */
			.notification-bell {
				position: relative;
				cursor: pointer;
				padding: 8px;
				margin-right: 10px;
				border-radius: 50%;
				transition: all 0.25s;
				.icon {
					font-size: 22px;
					color: #6a9bd8;
				}
				&:hover {
					background: #f0f6fd;
					.icon {
						color: #4a7fba;
					}
				}
				.unread-dot {
					position: absolute;
					top: 4px;
					right: 4px;
					background: #f56c6c;
					width: 10px;
					height: 10px;
					border-radius: 50%;
					border: 2px solid #fff;
					box-shadow: 0 1px 3px rgba(245, 108, 108, 0.5);
				}
			}
				.dropdown-box {
					color: inherit;
					display: flex;
					font-size: inherit;
					.el-dropdown-link {
						display: flex;
						align-items: center;
						.top_avatar2 {
							border-radius: 100%;
							margin: 0 10px;
							object-fit: cover;
							display: inline-block;
							width: 34px;
							height: 34px;
							border: 2px solid #e0eaf5;
						}
						.top_label2 {
							color: #5a6a8a;
							font-size: 14px;
							line-height: 32px;
						}
						.top_nickname2 {
							color: #2c3e6b;
							font-size: 14px;
							font-weight: 500;
							line-height: 32px;
						}
						.icon {
							margin: 0 0 0 5px;
							color: #8899b0;
							font-size: 12px;
						}
						.login-item {
							border: 0;
							padding: 0 14px;
							margin: 0 10px;
							color: #6a9bd8;
							background: none;
							width: auto;
							font-size: 14px;
							font-weight: 500;
							line-height: 32px;
							height: 32px;
							cursor: pointer;
							.icon {
								margin: 0 4px 0 0;
								color: inherit;
								font-size: 14px;
							}
						}
						.login-item:hover {
							cursor: pointer;
							color: #4a7fba;
						}
					}
				}
			}
			.menu-preview {
				.el-scrollbar {
					height: 100%;
			  
					::v-deep .scrollbar-wrapper-vertical {
						overflow-x: hidden;
					}
			  
					::v-deep .scrollbar-wrapper-horizontal {
						overflow-y: hidden;
			  
						.el-scrollbar__view {
							white-space: nowrap;
						}
					}
				}
				padding: 0 20px;
				background: #6a9bd8;
				width: 100%;
				border-color: transparent;
				border-width: 0;
				border-style: solid;
				height: auto;
				.el-menu-horizontal-demo {
					border: 0;
					padding: 0;
					margin: 0;
					background: #6a9bd8;
					display: flex;
					position: relative;
					list-style: none;
					.userinfo {
						padding: 6px 10px 0;
						display: none;
						width: 84px;
						height: auto;
						.el-image {
							border-radius: 20px;
							object-fit: cover;
							display: block;
							width: 100%;
							height: 32px;
						}
						.nickname {
							color: #fff;
							font-size: 12px;
							line-height: 1.5;
							text-align: center;
						}
					}
					// 首页
					.el-menu-item.home {
						cursor: pointer;
						border: 0;
						padding: 0 22px;
						color: rgba(255,255,255,0.9);
						white-space: nowrap;
						display: flex;
						font-size: 14px;
						line-height: 48px;
						background: none;
						align-items: center;
						position: relative;
						list-style: none;
						height: 48px;
						transition: all 0.25s;
					}
					.el-menu-item.home .icon {
						padding: 0 8px;
						margin: 0 8px 0 0;
						color: inherit;
						width: 14px;
						font-size: 16px;
						line-height: 48px;
						height: 48px;
					}
					
					.el-menu-item.home:hover {
						color: #fff;
						background: rgba(255,255,255,0.15);
					}
					
					.el-menu-item.home.is-active {
						color: #fff;
						background: rgba(255,255,255,0.18);
					}
					// 其他盒子
					.el-menu-item.item {
						cursor: pointer;
						border: 0;
						padding: 0 22px;
						color: rgba(255,255,255,0.9);
						white-space: nowrap;
						display: flex;
						font-size: 14px;
						line-height: 48px;
						background: none;
						align-items: center;
						position: relative;
						list-style: none;
						height: 48px;
						transition: all 0.25s;
					}
					.el-menu-item.item .icons,.el-menu-item.item .iconfont {
						padding: 0 8px;
						margin: 0 8px 0 0;
						color: inherit;
						width: 14px;
						font-size: 16px;
						line-height: 48px;
						height: 48px;
					}
					.el-menu-item.item.is-disabled {
						opacity: 1;
					}
					.el-menu-item.item.is-disabled:hover {
						color: #fff !important;
						background: rgba(255,255,255,0.15) !important;
					}
					.el-menu-item.item:hover {
						color: #fff;
						background: rgba(255,255,255,0.15);
					}
					
					.el-menu-item.item.is-active {
						color: #fff;
						background: rgba(255,255,255,0.18);
					}
				}
			}
			.banner-preview {
				padding: 0;
				margin: 0 auto;
				width: 100%;
				position: relative;
				height: 420px;
				.swiper-button-prev:after {
					display:none;
				}
				.swiper-button-next:after {
					display:none;
				}
				.swiper-slide {
					.swiper-item {
						width: 100%;
						height: 420px;
						.el-image {
							object-fit: cover;
							width: 100%;
							height: 420px;
						}
					}
				}
				@keyframes wave1 {from { left: -236px } to { left: -1233px }}
				@keyframes wave2 {from { left: 0 } to { left: -1009px }}
				.swiper-pagination {
					left: 0;
					bottom: 14px;
					width: 100%;
					::v-deep span.swiper-pagination-bullet {
						border-radius: 100%;
						margin: 0 5px;
						background: #fff;
						display: inline-block;
						width: 10px;
						opacity: .4;
						height: 10px;
						transition: all 0.3s;
					}
					::v-deep span.swiper-pagination-bullet:hover {
						background: #6a9bd8;
						opacity: 1;
					}
					::v-deep span.swiper-pagination-bullet.swiper-pagination-bullet-active {
						background: #6a9bd8;
						opacity: 1;
						width: 24px;
						border-radius: 5px;
					}
				}
				.swiper-button-next {
					margin: -12px 10% 0 0;
					top: 50%;
					.icon {
						border-radius: 50%;
						padding: 0 14px;
						color: #fff;
						background: rgba(106,155,216,0.6);
						display: inline-block;
						width: auto;
						font-size: 18px;
						line-height: 44px;
						height: 44px;
						transition: background 0.3s;
					}
					.icon:hover {
						background: rgba(106,155,216,0.85);
					}
				}
				.swiper-button-prev {
					margin: -12px 0 0 10%;
					top: 50%;
					.icon {
						border-radius: 50%;
						padding: 0 14px;
						color: #fff;
						background: rgba(106,155,216,0.6);
						display: inline-block;
						width: auto;
						font-size: 18px;
						line-height: 44px;
						height: 44px;
						transition: background 0.3s;
					}
					.icon:hover {
						background: rgba(106,155,216,0.85);
					}
				}
			}
			.bottom-preview {
				width: 100%;
				height: auto;
				.footer {
					padding: 30px 10%;
					color: #fff;
					display: flex;
					font-size: 14px;
					min-height: 140px;
					overflow: hidden;
					align-content: center;
					background: linear-gradient(135deg, #5a8ec4 0%, #7baed8 100%);
					width: 100%;
					justify-content: center;
					align-items: center;
					text-align: center;
					height: auto;
				}
			}
		}
	}
	.chat-content {
		padding-bottom: 20px;
		width: 100%;
		margin-bottom: 10px;
		max-height: 600px;
		height: 600px;
		overflow-y: scroll;
		border: 1px solid #e8edf3;
		border-radius: 8px;
		background: #fff;

		.left-content {
			float: left;
			margin-bottom: 10px;
			padding: 10px;
			max-width: 80%;
		}

		.right-content {
			float: right;
			margin-bottom: 10px;
			padding: 10px;
			max-width: 80%;
		}
	}

	.clear-float {
		clear: both;
	}
	.emoji-mart[data-v-7bc71df8] {
		font-family: -apple-system, BlinkMacSystemFont, "Helvetica Neue", sans-serif;
		display: -ms-flexbox;
		display: flex;
		-ms-flex-direction: column;
		flex-direction: column;
		height: 420px;
		color: #ffffff !important;
		border: 1px solid #d9d9d9;
		border-radius: 5px;
		background: #fff;
	}
	.audioAnimation-box {
		transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 68px, 0px);
		-webkit-perspective: 1000px;
		perspective: 1000px;
		transition: 0.3s;
	}

	.audioAnimation-box1 {
		transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0, 0px) !important;
	}
</style>