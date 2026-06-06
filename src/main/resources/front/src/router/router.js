import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import shujifenleiList from '../pages/shujifenlei/list'
import shujifenleiDetail from '../pages/shujifenlei/detail'
import shujifenleiAdd from '../pages/shujifenlei/add'
import shujixinxiList from '../pages/shujixinxi/list'
import shujixinxiDetail from '../pages/shujixinxi/detail'
import shujixinxiAdd from '../pages/shujixinxi/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import forumtypeList from '../pages/forumtype/list'
import forumtypeDetail from '../pages/forumtype/detail'
import forumtypeAdd from '../pages/forumtype/add'
import forumreportList from '../pages/forumreport/list'
import forumreportDetail from '../pages/forumreport/detail'
import forumreportAdd from '../pages/forumreport/add'
import sensitivewordsList from '../pages/sensitivewords/list'
import sensitivewordsDetail from '../pages/sensitivewords/detail'
import sensitivewordsAdd from '../pages/sensitivewords/add'
import discussshujixinxiList from '../pages/discussshujixinxi/list'
import discussshujixinxiDetail from '../pages/discussshujixinxi/detail'
import discussshujixinxiAdd from '../pages/discussshujixinxi/add'
import Friend from '../pages/friend/friend'
const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[

				// 在children中添加
				{
					path: 'friend',
					component: Friend
				},

				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'shujifenlei',
					component: shujifenleiList
				},
				{
					path: 'shujifenleiDetail',
					component: shujifenleiDetail
				},
				{
					path: 'shujifenleiAdd',
					component: shujifenleiAdd
				},
				{
					path: 'shujixinxi',
					component: shujixinxiList
				},
				{
					path: 'shujixinxiDetail',
					component: shujixinxiDetail
				},
				{
					path: 'shujixinxiAdd',
					component: shujixinxiAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'forumtype',
					component: forumtypeList
				},
				{
					path: 'forumtypeDetail',
					component: forumtypeDetail
				},
				{
					path: 'forumtypeAdd',
					component: forumtypeAdd
				},
				{
					path: 'forumreport',
					component: forumreportList
				},
				{
					path: 'forumreportDetail',
					component: forumreportDetail
				},
				{
					path: 'forumreportAdd',
					component: forumreportAdd
				},
				{
					path: 'sensitivewords',
					component: sensitivewordsList
				},
				{
					path: 'sensitivewordsDetail',
					component: sensitivewordsDetail
				},
				{
					path: 'sensitivewordsAdd',
					component: sensitivewordsAdd
				},
				{
					path: 'discussshujixinxi',
					component: discussshujixinxiList
				},
				{
					path: 'discussshujixinxiDetail',
					component: discussshujixinxiDetail
				},
				{
					path: 'discussshujixinxiAdd',
					component: discussshujixinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
