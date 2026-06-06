	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import yonghu from '@/views/modules/yonghu/list'
	import shujifenlei from '@/views/modules/shujifenlei/list'
	import shujixinxi from '@/views/modules/shujixinxi/list'
	import news from '@/views/modules/news/list'
	import forum from '@/views/modules/forum/list'
	import forumtype from '@/views/modules/forumtype/list'
	import forumreport from '@/views/modules/forumreport/list'
	import chat from '@/views/modules/chat/list'
	import sensitivewords from '@/views/modules/sensitivewords/list'
	import users from '@/views/modules/users/list'
	import discussshujixinxi from '@/views/modules/discussshujixinxi/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/yonghustat',
		name: '用户统计',
		component: yonghu
	}
	,{
		path: '/shujifenlei',
		name: '书籍分类',
		component: shujifenlei
	}
	,{
		path: '/shujixinxi',
		name: '书籍信息',
		component: shujixinxi
	}
	,{
		path: '/shujixinxistat',
		name: '书籍信息统计',
		component: shujixinxi
	}
	,{
		path: '/news',
		name: '系统公告',
		component: news
	}
	,{
		path: '/forum',
		name: '论坛',
		component: forum
	}
	,{
		path: '/forumtype',
		name: '论坛类型',
		component: forumtype
	}
	,{
		path: '/forumreport',
		name: '论坛举报',
		component: forumreport
	}
	,{
		path: '/chat',
		name: 'AI客服',
		component: chat
	}
	,{
		path: '/sensitivewords',
		name: '敏感词',
		component: sensitivewords
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discussshujixinxi',
		name: '书籍信息评论',
		component: discussshujixinxi
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
