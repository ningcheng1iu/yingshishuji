<template>
  <div>
    <div class="breadcrumb-preview">
      <el-breadcrumb :separator="'-'">
        <el-breadcrumb-item class="item1" to="/"><a>首页</a></el-breadcrumb-item>
        <el-breadcrumb-item class="item2" v-for="(item, index) in breadcrumbItem" :key="index" :to="'/index/shujixinxi?centerType=' + (centerType?'1':'0')"><a>{{item.name}}</a></el-breadcrumb-item>
        <el-breadcrumb-item class="item3"><a href="javascript:void(0);">详情</a></el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="back_box">
      <el-button class="backBtn" size="mini" @click="backClick">
        <span class="icon iconfont icon-fanhui12"></span>
        <span class="text">返回</span>
      </el-button>
    </div>
    <div class="detail-preview">
      <div class="attr">
        <div class="info">
          <div class="title-item">
            <div class="detail-title">
              {{detail.shujimingcheng}}
            </div>
            <div class="colectBtn" @click="storeup(1)" v-show="!isStoreup">
              <i class="icon iconfont icon-shoucang10"></i>
              <span class="text">收藏({{detail.storeupnum}})</span>
            </div>
            <div class="colectBtnActive" @click="storeup(-1)" v-show="isStoreup">
              <i class="icon iconfont icon-shoucang12"></i>
              <span class="text">已收藏({{detail.storeupnum}})</span>
            </div>
          </div>

          <!-- 评分区域 -->
          <div class="score-section">
            <span class="score-label">综合评分</span>
            <span class="score-value">{{detail.totalscore || '0'}}</span>
            <div class="stars">
              <span v-for="i in 5" :key="i" class="star" :class="{active: i <= Math.round(detail.totalscore || 0)}">★</span>
            </div>
          </div>

          <!-- 两列信息网格 -->
          <div class="info-grid">
            <div class="info-card">
              <div class="info-label">书籍分类</div>
              <div class="info-value">{{detail.shujifenlei || '-'}}</div>
            </div>
            <div class="info-card">
              <div class="info-label">作者</div>
              <div class="info-value">{{detail.zuozhe || '-'}}</div>
            </div>
            <div class="info-card">
              <div class="info-label">国家</div>
              <div class="info-value">{{detail.guojia || '-'}}</div>
            </div>
            <div class="info-card">
              <div class="info-label">书籍特色</div>
              <div class="info-value">{{detail.shujitese || '-'}}</div>
            </div>
            <div class="info-card">
              <div class="info-label">页数</div>
              <div class="info-value">{{detail.yeshu || '-'}}页</div>
            </div>
            <div class="info-card">
              <div class="info-label">发布时间</div>
              <div class="info-value">{{detail.fabushijian || '-'}}</div>
            </div>
            <div class="info-card">
              <div class="info-label">点击次数</div>
              <div class="info-value">{{detail.clicknum || '0'}}次</div>
            </div>
            <div class="info-card">
              <div class="info-label">上传者</div>
              <div class="info-value">{{detail.yonghuxingming || '-'}}</div>
            </div>
          </div>

          <!-- 书籍文件操作 -->
          <div class="file-section">
            <span class="file-label">书籍文件</span>
            <div class="file-actions">
              <el-button class="downloadBtn" @click="download(detail.shujiwenjian)">下载</el-button>
              <el-button class="readBtn" @click="openReader">在线阅读</el-button>
            </div>
          </div>
          <div class="item" v-if="centerType">
            <div class="lable">审核状态</div>
            <div class="text">{{detail.sfsh=='是'?'通过':(detail.sfsh=='否'?'不通过':'待审核')}}</div>
          </div>
          <div class="item" v-if="centerType">
            <div class="lable">审核回复</div>
            <div class="text">{{detail.shhf}}</div>
          </div>
          <div class="btn_box">
            <el-button class="editBtn" v-if="btnAuth('shujixinxi','修改')&&detail.sfsh!='是'&&detail.sfsh!='否' " @click="editClick">修改</el-button>
            <el-button class="delBtn" v-if="btnAuth('shujixinxi','删除')" @click="delClick">删除</el-button>
            <el-button class="auditBtn" v-if="btnAuth('shujixinxi','审核') && (detail.sfsh=='待审核'||!detail.sfsh)" @click="onSH" type="warning">审核</el-button>
            <el-button class="editBtn" @click="allchapterClick()" type="warning" v-if="btnAuth('shujixinxi','章节管理')">章节管理</el-button>
            <el-button class="editBtn" @click="discussClick()" type="warning" v-if="btnAuth('shujixinxi','查看评论')">查看评论</el-button>
          </div>
        </div>
      </div>

      <div class="detail-swpier2" v-if="detailBanner.length">
        <div class="swiper21">
          <div class="swiper-container mySwiper21">
            <div class="swiper-wrapper">
              <div class="swiper-slide" v-for="item in detailBanner" :key="item.id">
                <div class="swiper-item">
                  <img v-if="item.substr(0,4)=='http'" :src="item" class="image">
                  <img v-else :src="baseUrl + item" class="image">
                </div>
              </div>
            </div>
            <div class="swiper-button-prev">
              <span class="icon iconfont icon-jiantou39"></span>
            </div>
            <div class="swiper-button-next">
              <span class="icon iconfont icon-jiantou18"></span>
            </div>
          </div>
        </div>
        <div class="swiper22">
          <div class="swiper-container mySwiper22">
            <div class="swiper-wrapper">
              <div class="swiper-slide" v-for="item in detailBanner" :key="item.id">
                <div class="swiper-item">
                  <img v-if="item.substr(0,4)=='http'" :src="item" class="image">
                  <img v-else :src="baseUrl + item" class="image">
                </div>
              </div>
            </div>
            <div class="swiper-button-prev">
              <span class="icon iconfont icon-jiantou39"></span>
            </div>
            <div class="swiper-button-next">
              <span class="icon iconfont icon-jiantou18"></span>
            </div>
          </div>
        </div>
      </div>

      <div class="zancai">
        <div v-if="!isThumbsupnum && !isCrazilynum" class="zan" @click="thumbsupOrCrazily(21)">
          <i class="icon iconfont icon-zan07"></i>
          <span class="text">赞一下({{detail.thumbsupnum}})</span>
        </div>
        <div v-if="!isThumbsupnum && !isCrazilynum" class="cai" @click="thumbsupOrCrazily(22)">
          <i class="icon iconfont icon-cai01"></i>
          <span class="text">踩一下({{detail.crazilynum}})</span>
        </div>
        <div v-if="isThumbsupnum" class="zanActive" @click="cancelThumbsupOrCrazily(21)">
          <i class="icon iconfont icon-zan11"></i>
          <span class="text">已赞({{detail.thumbsupnum}})</span>
        </div>
        <div v-if="isCrazilynum" class="caiActive" @click="cancelThumbsupOrCrazily(22)">
          <i  class="icon iconfont icon-cai16"></i>
          <span class="text">已踩({{detail.crazilynum}})</span>
        </div>
      </div>

      <!-- 热门信息 -->
      <div class="hot">
        <div class="hot-title">热门信息</div>
        <div class="list-body">
          <div class="list-item" v-for="item in hotList" :key="item.id" @click="toDetail(item)">
            <img v-if="item.tushutupian && item.tushutupian.substr(0,4)=='http'" :src="item.tushutupian" alt="">
            <img v-else :src="baseUrl + (item.tushutupian?item.tushutupian.split(',')[0]:'')" alt="">
            <div class="name">{{item.shujimingcheng}}</div>
            <div class="time">{{item.addtime.split(' ')[0]}}</div>
          </div>
        </div>
      </div>

      <!-- 猜你喜欢 -->
      <div class="recommend">
        <div class="recommend-title">猜你喜欢</div>
        <div class="list-body">
          <div class="list-item" v-for="item in recommendList" :key="item.id" @click="toDetail(item)">
            <img v-if="item.tushutupian && item.tushutupian.substr(0,4)=='http'" :src="item.tushutupian" alt="">
            <img v-else :src="baseUrl + (item.tushutupian?item.tushutupian.split(',')[0]:'')" alt="">
            <div class="name">{{item.shujimingcheng}}</div>
            <div class="author">作者：{{item.zuozhe || '-'}}</div>
          </div>
        </div>
      </div>

      <!-- 视频和右侧内容容器 -->
      <div class="video-content-wrapper">
        <!-- 视频区域 -->
        <div class="video-section">
          <video v-if="detail.shipin" ref="shipin" :src="baseUrl + detail.shipin" controls="controls">
            您的浏览器不支持视频播放
          </video>
        </div>

        <!-- 右侧内容区域 -->
        <div class="right-content">
          <el-tabs id="tabsBox" class="detail-tabs" v-model="activeName" type="border-card" v-if="tabsNum>0">
            <el-tab-pane label="书籍详情" name="1">
              <div class="detail-content">
                <div class="ql-snow ql-editor" v-html="detail.shujixiangqing"></div>
              </div>
            </el-tab-pane>
            <el-tab-pane label="评论" name="2">
              <!-- 立即评论按钮 -->
              <div class="comment-toggle" v-if="!showCommentForm">
                <el-button class="commentBtn" type="primary" @click="toggleCommentForm">
                  <i class="icon iconfont icon-tianjia14"></i>
                  立即评论
                </el-button>
              </div>

              <!-- 评论输入表单 -->
              <el-form class="add commentForm" :model="form" :rules="rules" ref="form" v-show="showCommentForm">
                <el-form-item class="item" label="评论" prop="content">
                  <editor
                      myQuillEditor="content"
                      v-model="form.content"
                      class="editor"
                      action="file/upload">
                  </editor>
                </el-form-item>
                <el-form-item class="item" label="评分" prop="score">
                  <el-rate
                      v-model="form.score"
                      :max='Number(5)'
                      :allow-half='false'
                      :low-threshold='Number(2)'
                      :high-threshold='Number(4)'
                      :show-text='false'
                      :texts='["极差", "失望", "一般", "满意", "惊喜"]'
                      text-color='#1F2D3D'
                      :colors='["#6a9bd8", "#6a9bd8", "#6a9bd8"]'
                      void-color='#C6D1DE'
                      disabled-void-color='#EFF2F7'
                      :icon-classes='["el-icon-star-on", "el-icon-star-on","el-icon-star-on"]'
                      void-icon-class='el-icon-star-off'
                      disabled-void-icon-class='el-icon-star-on'
                      :show-score='false'
                  >
                  </el-rate>
                </el-form-item>
                <el-form-item class="commentBtn">
                  <el-button class="submitBtn" type="primary" @click="submitForm('form')">立即提交</el-button>
                  <el-button class="resetBtn" @click="resetForm('form')">重置</el-button>
                  <el-button class="cancelBtn" @click="showCommentForm = false">取消</el-button>
                </el-form-item>
              </el-form>

              <div v-if="infoList.length" class="comment-list">
                <div class="comment-item" v-for="(item, index) in displayComments" :key="item.id" @mouseenter="discussEnter(item.id)" :id="'discuss' + item.id"
                     @mouseleave="discussLeave">
                  <!-- 用户自己的评论标识 -->
                  <div class="is-self" v-if="item.userid === userid">
                    <span class="icon iconfont icon-user"></span>
                    <span>我的评论</span>
                  </div>
                  <div class="istop" v-if="item.istop && item.userid !== userid">
                    <span class="icon iconfont icon-jiantou24"></span>
                  </div>
                  <div class="user" @click="showUserCard(item.userid)">
                    <el-image v-if="item.avatarurl" :size="50" :src="baseUrl + item.avatarurl" style="cursor: pointer;"></el-image>
                    <el-image v-if="!item.avatarurl" :size="50" :src="require('@/assets/touxiang.png')" style="cursor: pointer;"></el-image>
                    <div class="user-info">
                      <span class="level-badge" :class="getLevelClass(item.dengji)">Lv.{{item.dengji || 1}}</span>
                      <div class="name">{{item.nickname}}</div>
                    </div>
                  </div>
                  <div class="comment-content-box">
                    <div class="ql-snow ql-editor" v-html="item.content"></div>
                    <el-rate
                        v-model="item.score"
                        disabled
                        :max='Number(5)'
                        :allow-half='false'
                        :low-threshold='Number(2)'
                        :high-threshold='Number(4)'
                        :show-text='false'
                        :texts='["极差", "失望", "一般", "满意", "惊喜"]'
                        text-color='#1F2D3D'
                        :colors='["#6a9bd8", "#6a9bd8", "#6a9bd8"]'
                        void-color='#C6D1DE'
                        disabled-void-color='#EFF2F7'
                        :icon-classes='["el-icon-star-on", "el-icon-star-on","el-icon-star-on"]'
                        void-icon-class='el-icon-star-off'
                        disabled-void-icon-class='el-icon-star-on'
                        :show-score='false'
                    >
                    </el-rate>
                    <div class="comment-time">{{item.addtime}}</div>
                    <div class="zancai-box">
                      <div v-if="!comcaiChange(item)" class="zan-item" :class="comzanChange(item)?'active':''" @click="comzanClick(item)">
                        <span class="icon iconfont" :class="comzanChange(item)?'icon-zan11':'icon-zan07'"></span>
                        <span class="label">{{comzanChange(item)?'已赞':'赞'}}</span>
                        <span class="num">({{item.thumbsupnum}})</span>
                      </div>
                      <div v-if="!comzanChange(item)" class="cai-item" :class="comcaiChange(item)?'active':''" @click="comcaiClick(item)">
                        <span class="icon iconfont" :class="comcaiChange(item)?'icon-cai16':'icon-cai01'"></span>
                        <span class="label">{{comcaiChange(item)?'已踩':'踩'}}</span>
                        <span class="num">({{item.crazilynum}})</span>
                      </div>
                    </div>
                    <div class="comment-btn">
                      <!-- <el-button :style='{"border":"0","cursor":"pointer","padding":"0 20px","margin":"0 10px","outline":"none","color":"#fff","borderRadius":"4px","background":"url(http://codegen.caihongy.cn/20251216/b70e9adb7da84b729d1b4a49ef25eef9.png) no-repeat center /100% 100%","width":"auto","lineHeight":"34px","fontSize":"14px","height":"34px"}'>回复</el-button> -->
                      <el-button class="delBtn" v-if="showIndex==item.id&&userid==item.userid" @click="discussDel(item.id)">删除</el-button>
                    </div>
                  </div>
                  <div class="comment-content-box" v-if="item.reply">
                    回复：<span class="ql-snow ql-editor" v-html="item.reply"></span>
                  </div>
                </div>
              </div>

              <!-- 展开/收起按钮 -->
              <div v-if="infoList.length > 2" class="expand-btn-box">
                <el-button class="expandBtn" @click="toggleExpand">
                  {{ showAllComments ? '收起评论' : `查看全部(${infoList.length})条评论` }}
                </el-button>
              </div>

              <el-pagination
                  background
                  id="pagination" class="pagination"
                  :page-size="pageSize"
                  prev-text="<"
                  next-text=">"
                  :hide-on-single-page="true"
                  :layout='["total","prev","pager","next","sizes","jumper"].join()'
                  :total="total"
                  @current-change="curChange"
                  @prev-click="prevClick"
                  @next-click="nextClick"
                  @size-change="sizeChange"
              ></el-pagination>
            </el-tab-pane>
          </el-tabs>
        </div>
      </div>
      <el-dialog title="审核" :visible.sync="sfshVisiable" width="50%">
        <el-form ref="shForm" :model="shForm" label-width="80px">
          <el-form-item label="审核状态">
            <el-select v-model="shForm.sfsh" placeholder="审核状态">
              <el-option label="通过" value="是"></el-option>
              <el-option label="不通过" value="否"></el-option>
              <el-option label="待审核" value="待审核"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="内容">
            <el-input type="textarea" :rows="8" v-model="shForm.shhf"></el-input>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="sfshVisiable = false">取 消</el-button>
          <el-button type="primary" @click="shHandler">确 定</el-button>
        </div>
      </el-dialog>



      <!-- 在线阅读弹窗 -->
      <el-dialog title="在线阅读" :visible.sync="readerVisible" width="80%" top="3vh" :close-on-click-modal="false" @opened="initReader">
        <div class="reader-toolbar">
          <span class="reader-page-info">第 {{currentPage}} / {{totalPages}} 页</span>
          <el-button-group class="reader-font-btns">
            <el-button size="mini" icon="el-icon-minus" @click="changeFontSize(-2)"></el-button>
            <el-button size="mini" disabled class="font-size-label">{{fontSize}}px</el-button>
            <el-button size="mini" icon="el-icon-plus" @click="changeFontSize(2)"></el-button>
          </el-button-group>
        </div>
        <div class="reader-content" ref="readerContent" :style="{fontSize: fontSize + 'px'}">
          <div v-if="readerLoading" class="reader-loading">加载中...</div>
          <div v-else-if="!readerText" class="reader-empty">暂无内容</div>
          <div v-else class="reader-page" v-html="pageContent"></div>
        </div>
        <div class="reader-footer">
          <el-button size="small" :disabled="currentPage <= 1" @click="prevPage">上一页</el-button>
          <el-button size="small" :disabled="currentPage >= totalPages" @click="nextPage">下一页</el-button>
        </div>
      </el-dialog>

    </div>
    <div class="share_view">
      <div class="share share-weibo" @click="shareToMicroblog">
        <img src="@/assets/weibo.png" alt="">
      </div>
      <div class="share share-qq" @click="shareToQQRom">
        <img src="@/assets/qq.png" alt="">
      </div>
    </div>

    <!-- 用户卡片弹窗遮罩层 -->
    <div class="user-card-mask" v-if="userCardVisible" @click="hideUserCard"></div>
    
    <!-- 浮动用户卡片 - 放在最外层避免被遮挡 -->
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
            <div class="card-signature" v-if="currentUserInfo && currentUserInfo.gexingqianming && currentUserInfo.gexingqianming.trim()">
              {{ currentUserInfo.gexingqianming }}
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
import axios from 'axios'
import Swiper from "swiper";
export default {
  components: {},
  //数据集合
  data() {
    return {
      tablename: 'shujixinxi',
      baseUrl: '',
      breadcrumbItem: [
        {
          name: '书籍信息'
        }
      ],
      title: '',
      detailBanner: [],
      userid: Number(localStorage.getItem('frontUserid')),
      hotList: [],
      recommendList: [],
      id: 0,
      detail: {},
      tabsNum: 2,
      activeName: '1',
      form: {
        content: '',
        userid: Number(localStorage.getItem('frontUserid')),
        nickname: localStorage.getItem('username'),
        avatarurl: '',
        score: 0,
      },
      showIndex: -1,
      infoList: [],
      colors: ['#99A9BF', '#F7BA2A', '#FF9900'],
      rules: {
        content: [
          { required: true, message: '请输入内容', trigger: 'blur' }
        ],
        score: [
          { required: true, message: '请选择评分', trigger: 'blur' }
        ],
      },
      total: 1,
      pageSize: 10,
      totalPage: 1,
      storeupParams: {
        name: '',
        picture: '',
        refid: 0,
        tablename: 'shujixinxi',
        userid: Number(localStorage.getItem('frontUserid'))
      },
      isStoreup: false,
      storeupInfo: {},
      isCrazilynum: false,
      isThumbsupnum: false,
      thumbsupOrCrazilyInfo: {},
      buynumber: 1,
      sfshVisiable: false,
      shForm: {
        sfsh: '是',
        shhf: ''
      },
      centerType: false,
      storeupType: false,
      shareUrl: location.href,
      sensitiveWordsArr: [],
      showAllComments: false,
      showCommentForm: false,
      userCardVisible: false,
      selectedUserId: null,
      currentUserInfo: null,
      isUserOnline: false,
      isFriend: false,
      // 在线阅读相关
      readerVisible: false,
      readerLoading: false,
      readerText: '',
      fontSize: 18,
      currentPage: 1,
      totalPages: 1,
      pageContent: '',
      pageCache: {},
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
    if(this.$route.query.centerType&&this.$route.query.centerType!=0) {
      this.centerType = true
    }
    if(this.$route.query.storeupType&&this.$route.query.storeupType!=0) {
      this.storeupType = true
    }
    this.init();
  },
  mounted() {
    setTimeout(()=>{
      let mySwiper22 = new Swiper(".mySwiper22", {"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"freeMode":true,"watchSlidesVisibility":true,"watchSlidesProgress":true,"loopedSlides":6,"slidesPerView":3,"spaceBetween":10})
      let option21 = {...{"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"loopedSlides":5,"spaceBetween":10}}
      option21.thumbs = {
        swiper: mySwiper22
      }
      new Swiper(".mySwiper21", option21)
    },100)
  },
  computed: {
    username() {
      return localStorage.getItem('username')
    },
    displayComments() {
      // 将用户自己的评论置顶
      let sortedList = [...this.infoList].sort((a, b) => {
        // 用户自己的评论优先
        const isUserA = a.userid === this.userid
        const isUserB = b.userid === this.userid
        if (isUserA && !isUserB) return -1
        if (!isUserA && isUserB) return 1
        // 然后按置顶排序
        if (a.istop && !b.istop) return -1
        if (!a.istop && b.istop) return 1
        return 0
      })

      if (this.showAllComments) {
        return sortedList
      }
      return sortedList.slice(0, 2)
    }
  },
  //方法集合
  methods: {
    // 分享微博
    shareToMicroblog() {
      //跳转地址
      window.open(
          "https://service.weibo.com/share/share.php?url=" +
          encodeURIComponent(this.shareUrl) +
          "&title=" + this.title
      );
    },
    // 分享qq空间
    shareToQQRom() {
      //跳转地址
      window.open(
          "https://sns.qzone.qq.com/cgi-bin/qzshare/cgi_qzshare_onekey?url=" +
          encodeURIComponent(this.shareUrl) +
          "&title=" +
          this.title +
          "&summary=" +
          this.title
      );
    },
    init() {
      this.id = this.$route.query.id
      this.baseUrl = this.$config.baseUrl;
      this.$http.get(this.tablename + '/detail/'  + this.id, {}).then(async res => {
        if (res.data.code == 0) {
          this.detail = res.data.data;
          // 获取数据库敏感词
          this.getSensitiveWords()
          this.title = this.detail.shujimingcheng;
          if(this.detail.tushutupian) {
            this.detailBanner = this.detail.tushutupian.split(",w").length>1?[this.detail.tushutupian]:this.detail.tushutupian.split(',');
          }
          this.$forceUpdate();
          this.getDiscussList(1);
          if(localStorage.getItem('frontToken')){
            this.getStoreupStatus();
            this.getThumbsupOrCrazilyStatus();
            // 浏览历史
            this.addBrowseHistory()
          }
          this.getHotList();
            this.getRecommendList();

        }
      });
    },
    getSensitiveWords(){
      this.$http.get('sensitivewords/detail/1').then(rs=>{
        this.sensitiveWordsArr = rs.data.data.content.split(',')
      })
    },
    addBrowseHistory(){
      this.$http.get('storeup/page',{params:{page: 1,limit: 1,type: 51,userid: Number(localStorage.getItem('frontUserid')),refid: this.detail.id,tablename: 'shujixinxi'}}).then(res=>{
        if(res.data&&res.data.code==0){
          if(res.data.data.list.length){
            this.$http.post('storeup/delete',[res.data.data.list[0].id])
          }
          let storeupParams = {
            tablename: 'shujixinxi',
          }
          storeupParams.name = this.title;
          storeupParams.userid = Number(localStorage.getItem('frontUserid'));
          storeupParams.picture = this.detailBanner[0];
          storeupParams.refid = this.detail.id;
          storeupParams.type = '51';
          this.$http.post('storeup/add', storeupParams).then(res => {});
        }
      })
    },
    toDetail(item) {
      let params = {
        id: item.id
      }
      if(this.centerType){
        params.centerType = 1
      }
      this.$router.push({path: '/index/shujixinxiDetail', query: params});
      this.init();
      document.body.scrollTop = 0
      document.documentElement.scrollTop = 0
    },
    getHotList() {
      let autoSortUrl = "shujixinxi/autoSort";
      this.$http.get(autoSortUrl, {params: {
          sfsh: '是',
          page: 1,
          limit: Number(4),
          sort: 'clicknum',
          order: 'desc'
        }}).then(res => {
        if (res.data.code == 0) {
          this.hotList = res.data.data.list;
        }
      })
    },
    getRecommendList() {
      this.$http.get('shujixinxi/recommendSimilar', {params: {
          bookId: this.id,
          limit: 4
        }}).then(res => {
        if (res.data.code == 0) {
          this.recommendList = res.data.data;
        }
      })
    },
    onSH() {
      this.sfshVisiable = true;
    },
    shHandler(){
      this.$confirm(`确定操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(async () => {
        this.detail.sfsh = this.shForm.sfsh;
        this.detail.shhf = this.shForm.shhf;
        await this.$http.post(`${this.tablename}/update`, this.detail).then(async res => {
          if (res.data.code == 0) {
            this.sfshVisiable = false;
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
            });
          }
        });
      });
    },
    storeup(type) {
      if (type == 1 && !this.isStoreup) {
        this.storeupParams.name = this.title;
        this.storeupParams.picture = this.detailBanner[0];
        this.storeupParams.refid = this.detail.id;
        this.storeupParams.type = String(type);
        this.$http.post('storeup/add', this.storeupParams).then(res => {
          if (res.data.code == 0) {
            this.isStoreup = true;
            this.detail.storeupnum++
            this.$http.post('shujixinxi/update', this.detail).then(res => {});
            this.$message({
              type: 'success',
              message: '收藏成功!',
              duration: 1500,
            });
          }
        });
      }
      if (type == -1 && this.isStoreup) {
        this.$http.get('storeup/list', {params: {page: 1, limit: 1, type: '1', refid: this.detail.id, tablename: 'shujixinxi', userid: Number(localStorage.getItem('frontUserid'))}}).then(res => {
          if (res.data.code == 0 && res.data.data.list.length > 0) {
            this.isStoreup = true;
            this.storeupInfo = res.data.data.list[0];
            let delIds = new Array();
            delIds.push(this.storeupInfo.id);
            this.$http.post('storeup/delete', delIds).then(res => {
              if (res.data.code == 0) {
                this.isStoreup = false;
                this.detail.storeupnum--
                this.$http.post('shujixinxi/update', this.detail).then(res => {});
                this.$message({
                  type: 'success',
                  message: '取消成功!',
                  duration: 1500,
                });
              }
            });
          }
        });
      }
    },
    getStoreupStatus(){
      if(localStorage.getItem("frontToken")) {
        this.$http.get('storeup/list', {params: {page: 1, limit: 1, type: '1', refid: this.detail.id, tablename: 'shujixinxi', userid: Number(localStorage.getItem('frontUserid'))}}).then(res => {
          if (res.data.code == 0 && res.data.data.list.length > 0) {
            this.isStoreup = true;
            this.storeupInfo = res.data.data.list[0];
          }
        });
      }
    },
    async thumbsupOrCrazily(type) {
      this.storeupParams.name = this.title;
      this.storeupParams.picture = this.detailBanner[0];
      this.storeupParams.refid = this.detail.id;
      this.storeupParams.type = String(type);
      await this.$http.post('storeup/add', this.storeupParams).then(res => {
        if (res.data.code == 0) {
          let detail = JSON.parse(JSON.stringify(this.detail))
          if (type == 21) detail.thumbsupnum = Number(detail.thumbsupnum) + 1;
          if (type == 22) detail.crazilynum = Number(detail.crazilynum) + 1;
          this.$http.post('shujixinxi/update', detail).then(res => {
            this.detail = detail
          });
          this.getThumbsupOrCrazilyStatus();
          this.$message({
            type: 'success',
            message: '操作成功!',
            duration: 1500,
          });

        }
      });

    },
    async cancelThumbsupOrCrazily(type) {
      let delIds = new Array();
      delIds.push(this.thumbsupOrCrazilyInfo.id);
      await this.$http.post('storeup/delete', delIds).then(res => {
        if (res.data.code == 0) {
          let detail = JSON.parse(JSON.stringify(this.detail))
          if (type == 21) detail.thumbsupnum -= 1;
          if (type == 22) detail.crazilynum -= 1;
          this.$http.post('shujixinxi/update', detail).then(res => {
            this.detail = detail
          });
          this.isThumbsupnum = false;
          this.isCrazilynum = false;
          this.$message({
            type: 'success',
            message: '取消成功!',
            duration: 1500,
          });
        }
      });

    },
    getThumbsupOrCrazilyStatus() {
      if(localStorage.getItem("frontToken")) {
        this.$http.get('storeup/list', {params: {page: 1, limit: 1, type: '21', refid: this.detail.id, tablename: 'shujixinxi', userid: Number(localStorage.getItem('frontUserid'))}}).then(res => {
          if (res.data.code == 0 && res.data.data.list.length > 0) {
            this.isThumbsupnum = true;
            this.thumbsupOrCrazilyInfo = res.data.data.list[0];
          }
        });
        this.$http.get('storeup/list', {params: {page: 1, limit: 1, type: '22', refid: this.detail.id, tablename: 'shujixinxi', userid: Number(localStorage.getItem('frontUserid'))}}).then(res => {
          if (res.data.code == 0 && res.data.data.list.length > 0) {
            this.isCrazilynum = true;
            this.thumbsupOrCrazilyInfo = res.data.data.list[0];
          }
        });
      }
    },
    curChange(page) {
      this.getDiscussList(page);
    },
    prevClick(page) {
      this.getDiscussList(page);
    },
    nextClick(page) {
      this.getDiscussList(page);
    },
    sizeChange(size){
      this.pageSize = size
      this.getDiscussList(1);
    },
    // 切换评论表单显示
    toggleCommentForm() {
      this.showCommentForm = !this.showCommentForm;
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
    // 返回按钮
    backClick(){
      if(this.storeupType){
        history.back()
      }else{
        let params = {}
        if(this.centerType){
          params.centerType = 1
        }
        this.$router.push({path: '/index/shujixinxi', query: params});
      }
    },
    // 下载
    download(file ){
      if(!file) {
        this.$message({
          type: 'error',
          message: '文件不存在',
          duration: 1500,
        });
        return;
      }
      let arr = file.replace(new RegExp('upload/', "g"), "")
      axios.get(this.baseUrl + 'file/download?fileName=' + arr, {
        headers: {
          token: localStorage.getItem("frontToken")
        },
        responseType: "blob"
      }).then(({
                 data
               }) => {
        const binaryData = [];
        binaryData.push(data);
        const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
          type: 'application/pdf;chartset=UTF-8'
        }))
        const a = document.createElement('a')
        a.href = objectUrl
        a.download = arr
        // a.click()
        // 下面这个写法兼容火狐
        a.dispatchEvent(new MouseEvent('click', {
          bubbles: true,
          cancelable: true,
          view: window
        }))
        window.URL.revokeObjectURL(data)
      },err=>{
        axios.get((location.href.split(this.$config.name).length>1 ? location.href.split(this.$config.name)[0] :'') + this.$config.name + 'file/download?fileName=' + arr, {
          headers: {
            token: localStorage.getItem("frontToken")
          },
          responseType: "blob"
        }).then(({
                   data
                 }) => {
          const binaryData = [];
          binaryData.push(data);
          const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
            type: 'application/pdf;chartset=UTF-8'
          }))
          const a = document.createElement('a')
          a.href = objectUrl
          a.download = arr
          // a.click()
          // 下面这个写法兼容火狐
          a.dispatchEvent(new MouseEvent('click', {
            bubbles: true,
            cancelable: true,
            view: window
          }))
          window.URL.revokeObjectURL(data)
        })
      })
    },
    // 打开在线阅读弹窗
    openReader() {
      if (!this.detail.shujiwenjian) {
        this.$message({ type: 'error', message: '文件不存在', duration: 1500 });
        return;
      }
      this.readerVisible = true;
      this.currentPage = 1;
      this.fontSize = 18;
      this.pageCache = {};
    },
    // 初始化阅读器
    initReader() {
      if (this.readerText) {
        this.$nextTick(() => this.paginate());
        return;
      }
      this.readerLoading = true;
      let file = this.detail.shujiwenjian;
      let arr = file.replace(new RegExp('upload/', "g"), "");
      axios.get(this.baseUrl + 'file/download?fileName=' + arr, {
        headers: { token: localStorage.getItem("frontToken") },
        responseType: "text"
      }).then(({ data }) => {
        this.readerText = data || '';
        this.readerLoading = false;
        this.$nextTick(() => this.paginate());
      }).catch(() => {
        let fallbackUrl = (location.href.split(this.$config.name).length > 1 ? location.href.split(this.$config.name)[0] : '') + this.$config.name + 'file/download?fileName=' + arr;
        axios.get(fallbackUrl, {
          headers: { token: localStorage.getItem("frontToken") },
          responseType: "text"
        }).then(({ data }) => {
          this.readerText = data || '';
          this.readerLoading = false;
          this.$nextTick(() => this.paginate());
        }).catch(() => {
          this.readerLoading = false;
          this.$message({ type: 'error', message: '文件加载失败', duration: 1500 });
        });
      });
    },
    // 分页计算
    paginate() {
      const container = this.$refs.readerContent;
      if (!container || !this.readerText) {
        this.totalPages = 1;
        this.pageContent = this.readerText.replace(/\n/g, '<br>');
        return;
      }
      const lineHeight = this.fontSize * 1.8;
      const containerHeight = container.clientHeight - 20;
      const linesPerPage = Math.floor(containerHeight / lineHeight);
      if (linesPerPage <= 0) {
        this.totalPages = 1;
        this.pageContent = this.readerText.replace(/\n/g, '<br>');
        return;
      }
      const paragraphs = this.readerText.split('\n');
      const lines = [];
      const charWidth = this.fontSize;
      const charsPerLine = Math.floor((container.clientWidth - 20) / charWidth) || 40;
      for (let p of paragraphs) {
        if (p === '') { lines.push(''); continue; }
        let remaining = p;
        while (remaining.length > 0) {
          lines.push(remaining.substring(0, charsPerLine));
          remaining = remaining.substring(charsPerLine);
        }
      }
      this.totalPages = Math.ceil(lines.length / linesPerPage) || 1;
      const start = (this.currentPage - 1) * linesPerPage;
      const end = start + linesPerPage;
      const pageLines = lines.slice(start, end);
      this.pageContent = pageLines.map(l => l === '' ? '<br>' : l.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;')).join('<br>');
    },
    // 调整字体大小
    changeFontSize(delta) {
      this.fontSize = Math.max(12, Math.min(32, this.fontSize + delta));
      this.pageCache = {};
      this.currentPage = 1;
      this.$nextTick(() => this.paginate());
    },
    // 上一页
      prevPage() {
        if (this.currentPage > 1) {
          this.currentPage--;
          this.$nextTick(() => this.paginate());
        }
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
        
        // 首先从评论列表中查找用户信息（快速显示）
        const commentUser = this.infoList.find(item => item.userid === userId);
        if (commentUser) {
          this.currentUserInfo = {
            id: commentUser.userid,
            yonghuxingming: commentUser.nickname || '未知用户',
            touxiang: commentUser.avatarurl,
            dengji: commentUser.dengji || 1,
            jingyan: commentUser.jingyan || 0,
            yonghuzhanghao: commentUser.nickname || '未知账号',
            gexingqianming: commentUser.gexingqianming || commentUser.signature || null
          };
        }
        
        // 然后调用完整接口获取详细信息
        this.loadUserInfo(userId);
        // 检查是否为好友
        this.checkFriendStatus(userId);
        // 检查在线状态
        this.checkOnlineStatus(userId);
      },
      // 隐藏用户浮动卡片
      hideUserCard() {
        this.userCardVisible = false;
        this.selectedUserId = null;
        this.currentUserInfo = null;
        document.body.style.overflow = '';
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
            // 确保 isFriend 是布尔值
            const friendStatus = res.data.data.isFriend;
            this.isFriend = friendStatus === true || friendStatus === 'true' || friendStatus === 1;
          } else {
            this.isFriend = false;
          }
        }).catch(() => {
          this.isFriend = false;
        });
      },
      // 加载用户信息
      loadUserInfo(userId) {
        if (!userId) return;
        this.$http.get('yonghu/detail/' + userId).then(res => {
          if (res.data.code == 0 && res.data.data) {
            const data = res.data.data;
            // 兼容多种字段名
            this.currentUserInfo = {
              id: data.id || data.userid,
              yonghuxingming: data.yonghuxingming || data.nickname || data.username || '未知用户',
              yonghuzhanghao: data.yonghuzhanghao || data.nickname || data.username || '未知账号',
              touxiang: data.touxiang || data.avatarurl || data.avatar,
              gexingqianming: data.gerenqianming || data.gexingqianming || data.signature || data.qianming || null,
              dengji: data.dengji || data.level || 1,
              jingyan: data.jingyan || data.exp || 0
            };
          } else {
            // 如果接口失败，保持现有信息（从评论列表获取的）
          }
        }).catch(() => {
          // 如果接口失败，保持现有信息（从评论列表获取的）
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
    // 下一页
    nextPage() {
      if (this.currentPage < this.totalPages) {
        this.currentPage++;
        this.$nextTick(() => this.paginate());
      }
    },
    getDiscussList(page,type=1) {
      this.$http.get('discussshujixinxi/list', {
        params: {
          page,
          limit: this.pageSize,
          refid: this.detail.id,
          sort: 'istop',
          order: 'desc',
          sfsh: '是'
        }
      }).then(res => {
        if (res.data.code == 0) {
          for(let x in res.data.data.list) {
            res.data.data.list[x].content = res.data.data.list[x].content.replace(/img src/gi,"img style=\"width:30%;\" src");
          }
          this.infoList = res.data.data.list;
          this.total = res.data.data.total;
          this.pageSize = Number(res.data.data.pageSize);
          this.totalPage = res.data.data.totalPage;
          if(type==1) {
            if(this.$route.query.discussId&&this.$route.query.discussId!=0) {
              this.$nextTick(()=>{
                document.getElementById('discuss' + this.$route.query.discussId).scrollIntoView({
                  behavior: 'smooth'
                });
              })
            }
          }
        }
      });
    },
    comzanChange(row){
      if(row.tuserids){
        let arr = row.tuserids.split(',')
        for(let x in arr){
          if(arr[x] == this.userid){
            return true
          }
        }
      }
      return false
    },
    comzanClick(row){
      if(!this.userid){
        return false
      }
      if(!this.comzanChange(row)){
        row.thumbsupnum++
        if(row.tuserids){
          row.tuserids = row.tuserids + ',' + this.userid
        }else {
          row.tuserids = String(this.userid)
        }
        this.$http.post('discussshujixinxi/update',row).then(rs=>{
          this.$message.success('点赞成功')
        })
      }else {
        row.thumbsupnum--
        let arr = row.tuserids.split(',')
        for(let x in arr){
          if(arr[x] == this.userid){
            arr.splice(x,1)
          }
        }
        row.tuserids = arr.join(',')
        this.$http.post('discussshujixinxi/update',row).then(rs=>{
          this.$message.success('取消成功')
        })
      }
    },
    comcaiChange(row){
      if(row.cuserids){
        let arr = row.cuserids.split(',')
        for(let x in arr){
          if(arr[x] == this.userid){
            return true
          }
        }
      }
      return false
    },
    comcaiClick(row){
      if(!this.userid){
        return false
      }
      if(!this.comcaiChange(row)){
        row.crazilynum++
        if(row.cuserids){
          row.cuserids = row.cuserids + ',' + this.userid
        }else {
          row.cuserids = String(this.userid)
        }
        this.$http.post('discussshujixinxi/update',row).then(rs=>{
          this.$message.success('点踩成功')
        })
      }else {
        row.crazilynum--
        let arr = row.cuserids.split(',')
        for(let x in arr){
          if(arr[x] == this.userid){
            arr.splice(x,1)
          }
        }
        row.cuserids = arr.join(',')
        this.$http.post('discussshujixinxi/update',row).then(rs=>{
          this.$message.success('取消成功')
        })
      }
    },
    discussEnter(index){
      this.showIndex = index
    },
    discussLeave(){
      this.showIndex = -1
    },
    toggleExpand() {
      this.showAllComments = !this.showAllComments
    },
    discussDel(id){
      this.$confirm('是否删除此评论？').then(_ => {
        this.$http.post('discussshujixinxi/delete',[id]).then(res=>{
          if(res.data&&res.data.code==0){
            this.addDiscussNum(1)
            this.$message({
              type: 'success',
              message: '删除成功!',
              duration: 1500,
              onClose: () => {
                this.getDiscussList(1);
              }
            });
          }
        })
      }).catch(_ => {});
    },
    submitForm(formName) {
      let hasSensitiveWord = false;
      let sensitiveWordList = [];
      for(var i=0; i<this.sensitiveWordsArr.length; i++){
        //判断内容中是否包括敏感词
        if (this.form.content.indexOf(this.sensitiveWordsArr[i]) > -1) {
          hasSensitiveWord = true;
          sensitiveWordList.push(this.sensitiveWordsArr[i]);
          // 将敏感词替换为 **
          var reg = new RegExp(this.sensitiveWordsArr[i],"g");
          this.form.content = this.form.content.replace(reg,"**");
        }
      }

      // 如果包含敏感词，显示提示弹窗
      if (hasSensitiveWord) {
        this.$confirm(
          `您的评论中包含敏感词（${sensitiveWordList.join('、')}），已自动替换为**。是否继续提交？`,
          '提示',
          {
            confirmButtonText: '继续提交',
            cancelButtonText: '重新编辑',
            type: 'warning'
          }
        ).then(() => {
          this.doSubmitForm(formName);
        }).catch(() => {
          // 用户取消，不提交
        });
        return;
      }

      this.doSubmitForm(formName);
    },
    doSubmitForm(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          this.$http.get('discussshujixinxi/page',{params: {
              page: 1,
              limit: 1,
              refid: this.detail.id,
              userid: Number(localStorage.getItem('frontUserid'))
            }}).then(rs=>{
            if(rs.data.data.list.length){
              this.$message({
                type: 'error',
                message: '每个用户只能评论一次!',
                duration: 1500
              });
              return false
            }
            this.addComments()
          })
        } else {
          return false;
        }
      });
    },
    addComments(content=null,type=1) {
      let data = JSON.parse(JSON.stringify(this.form))
      data.refid = this.detail.id;
      data.avatarurl = localStorage.getItem('frontHeadportrait')?localStorage.getItem('frontHeadportrait'):'';
      if(type==2) {
        data.content = content
      }
      this.$http.post('discussshujixinxi/add', data).then(rs2 => {
        if (rs2.data.code == 0) {
          if(type==1) {
            this.form.content = '';
            this.form.score = 0
          }
          this.addDiscussNum(2)
          this.getDiscussList(1,type);
          let msg = '评论成功!';
          if (rs2.data.expReward) {
            msg = '评论成功！获得' + rs2.data.expReward + '点经验';
          }
          this.$message({
            type: 'success',
            message: msg,
            duration: 2000,
          });
        }
      });
    },
    resetForm(formName) {
      this.$refs[formName].resetFields();
    },
    addDiscussNum(type){
      if(type==2){
        this.detail.discussnum++
      }else if(type==1){
        if(this.detail.discussnum!=0){
          this.detail.discussnum--
        }else{
          this.detail.discussnum = 0
        }
      }
      this.$http.get('discussshujixinxi/list',{params: {
          page: 1,
          limit: 10000,
          refid: this.detail.id,
          sfsh: '是',
        }}).then(rs=>{
        let score = 0
        for(let x in rs.data.data.list){
          score += Number(rs.data.data.list[x].score)
        }
        this.detail.totalscore = rs.data.data.list.length?Number((score / Number(rs.data.data.list.length)).toFixed(2)):0
        this.$http.post('shujixinxi/update',this.detail).then(res=>{})
      })
    },


    // 权限判断
    btnAuth(tableName,key){
      if(this.centerType){
        return this.isBackAuth(tableName,key)
      }else{
        return this.isAuth(tableName,key)
      }
    },
    // 修改
    editClick(){
      this.$router.push(`/index/shujixinxiAdd?type=edit&&id=${this.detail.id}`);
    },
    // 删除
    async delClick(){
      await this.$confirm('是否删除此书籍信息？') .then(_ => {
        this.$http.post('shujixinxi/delete', [this.detail.id]).then(async res => {
          if (res.data.code == 0) {
            this.$http.get('storeup/list',{params:{
                page: 1,
                limit: 100,
                refid: this.detail.id,
                tablename: 'shujixinxi',
              }}).then(async obj=>{
              if(obj.data&&obj.data.code==0){
                let arr = []
                for(let x in obj.data.data.list){
                  arr.push(obj.data.data.list[x].id)
                }
                if(arr.length){
                  await this.$http.post('storeup/delete',arr).then(()=>{})
                }
                this.$message({
                  type: 'success',
                  message: '删除成功!',
                  duration: 1500,
                  onClose: () => {
                    history.back()
                  }
                });
              }
            })
          }
        });
      }).catch(_ => {});
    },
    allchapterClick (){
      let params = {
        refid: this.detail.id
      }
      if(this.centerType){
        params.centerType = 1
      }
      this.$router.push({path: '/index/chaptershujixinxi', query: params});
    },
    discussClick (){
      let params = {
        refid: this.detail.id
      }
      if(this.centerType){
        params.centerType = 1
      }
      this.$router.push({path: '/index/discussshujixinxi', query: params});
    },
    // 获取uuid
    getUUID() {
      return new Date().getTime();
    },
  },
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.detail-preview {
  padding: 0 10%;
  margin: 10px auto;
  background: #f5f8fc;
  display: flex;
  width: 100%;
  position: relative;
  flex-wrap: wrap;
  .attr {
    padding: 0px;
    margin: 0 0 20px;
    flex: 1;
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 2px 12px rgba(100,140,200,0.07);
    display: flex;
    min-height: 700px;
    position: relative;
    order: 2;
    .info {
      border-radius: 8px;
      padding: 10px;
      margin: 0;
      background: none;
      flex: 1;
      .title-item {
        border-radius: 8px;
        padding: 20px 24px;
        margin: 20px;
        background: none;
        display: flex;
        border-color: transparent;
        border-width: 0;
        justify-content: space-between;
        align-items: center;
        border-style: solid;
        border-bottom: 1px solid #eee;
        .detail-title {
          padding: 0;
          color: #1a365d;
          font-weight: 700;
          font-size: 28px;
          border-color: transparent;
          border-width: 0;
          line-height: 1.2;
          border-style: solid;
        }
        .colectBtn {
          cursor: pointer;
          border: none;
          border-radius: 25px;
          padding: 8px 24px;
          background: linear-gradient(135deg, #6a9bd8 0%, #4a7ab0 100%);
          display: flex;
          align-items: center;
          gap: 8px;
          box-shadow: 0 2px 8px rgba(106, 155, 216, 0.3);
          transition: all 0.3s ease;
          .icon {
            color: #fff;
            font-size: 18px;
          }
          .text {
            color: #fff;
            font-size: 16px;
            font-weight: 500;
          }
        }
        .colectBtn:hover {
          transform: translateY(-2px);
          box-shadow: 0 4px 12px rgba(106, 155, 216, 0.4);
        }
        .colectBtnActive {
          background: linear-gradient(135deg, #4a7ab0 0%, #3a6a90 100%);
          border: none;
          border-radius: 25px;
          padding: 8px 24px;
          display: flex;
          align-items: center;
          gap: 8px;
          box-shadow: 0 2px 8px rgba(74, 122, 176, 0.3);
          .icon {
            color: #fff;
            font-size: 18px;
          }
          .text {
            color: #fff;
            font-size: 16px;
            font-weight: 500;
          }
        }
        .colectBtnActive:hover {
          transform: translateY(-2px);
          box-shadow: 0 4px 12px rgba(74, 122, 176, 0.4);
        }
      }

      /* 评分区域 */
      .score-section {
        display: flex;
        align-items: center;
        gap: 12px;
        padding: 16px 24px;
        margin: 0 20px 16px;
        background: #e8f4fd;
        border-radius: 12px;
        .score-label {
          color: #6b7c93;
          font-size: 14px;
          font-weight: 500;
        }
        .score-value {
          color: #6a9bd8;
          font-size: 28px;
          font-weight: 700;
        }
        .stars {
          display: flex;
          gap: 4px;
          .star {
            font-size: 20px;
            color: #ddd;
            transition: color 0.2s;
            &.active {
              color: #6a9bd8;
            }
          }
        }
      }

      /* 两列信息网格 */
      .info-grid {
        display: grid;
        grid-template-columns: repeat(2, 1fr);
        gap: 12px;
        padding: 0 20px;
        margin-bottom: 16px;
        .info-card {
          background: #f8fafc;
          border-radius: 12px;
          padding: 16px;
          transition: all 0.3s ease;
          &:hover {
            background: #fff;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
          }
          .info-label {
            color: #8899b0;
            font-size: 13px;
            margin-bottom: 6px;
          }
          .info-value {
            color: #1a365d;
            font-size: 15px;
            font-weight: 600;
          }
        }
      }

      /* 文件操作区域 */
      .file-section {
        display: flex;
        align-items: center;
        justify-content: space-between;
        padding: 16px 24px;
        margin: 0 20px 20px;
        background: #f8fafc;
        border-radius: 12px;
        .file-label {
          color: #8899b0;
          font-size: 14px;
          font-weight: 500;
        }
        .file-actions {
          display: flex;
          gap: 12px;
        }
        .downloadBtn {
          border: 2px solid #6a9bd8;
          border-radius: 25px;
          padding: 8px 24px;
          color: #6a9bd8;
          background: #fff;
          font-size: 14px;
          font-weight: 500;
          transition: all 0.3s ease;
          &:hover {
            background: #6a9bd8;
            color: #fff;
          }
        }
        .readBtn {
          border: none;
          border-radius: 25px;
          padding: 10px 28px;
          color: #fff;
          background: linear-gradient(135deg, #6a9bd8 0%, #4a7ab0 100%);
          font-size: 14px;
          font-weight: 500;
          box-shadow: 0 2px 8px rgba(106, 155, 216, 0.3);
          transition: all 0.3s ease;
          &:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 12px rgba(106, 155, 216, 0.4);
          }
        }
      }

      .item {
        display: none;
      }
      .item-price {
        .lable {
        }
        .text {
        }
      }
      .btn_box {
        padding: 10px 0;
        display: flex;
        flex-wrap: wrap;
      }
      .editBtn {
        border: 1px solid #6a9bd8;
        cursor: pointer;
        padding: 0 10px;
        margin: 0 0 0 10px;
        color: #6a9bd8;
        font-size: 14px;
        line-height: 40px;
        border-radius: 20px;
        outline: none;
        background: none;
        width: auto;
        min-width: 80px;
        height: 40px;
      }
      .editBtn:hover {
        opacity: 0.7;
      }
      .delBtn {
        border: 1px solid #6a9bd8;
        cursor: pointer;
        padding: 0 10px;
        margin: 0 0 0 10px;
        color: #6a9bd8;
        font-size: 14px;
        line-height: 40px;
        border-radius: 20px;
        outline: none;
        background: none;
        width: auto;
        min-width: 80px;
        height: 40px;
      }
      .delBtn:hover {
        opacity: 0.7;
      }
      .auditBtn {
        border: 0;
        cursor: pointer;
        border-radius: 20px;
        padding: 0 10px;
        margin: 0 0 0 10px;
        outline: none;
        color: #FFFFFF;
        background: #6a9bd8;
        width: auto;
        font-size: 14px;
        line-height: 40px;
        height: 40px;
      }
      .auditBtn:hover {
        opacity: 0.7;
      }
    }
  }
  .detail-swpier2 {
    padding: 20px;
    margin: 0 0px 0px 0;
    overflow: hidden;
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 2px 12px rgba(100,140,200,0.07);
    width: 650px;
    height: 700px;
    order: 1;
    .swiper21 {
      width: 100%;
      height: auto;
      .swiper-button-prev:after {
        display:none;
      }
      .swiper-button-next:after {
        display:none;
      }
      .swiper-item {
        width: 100%;
        height: auto;
        img {
          object-fit: cover;
          width: 100%;
          height: 500px;
        }
      }
      .swiper-button-prev {
        margin: -12px 0 0;
        top: 50%;
        width: 24px;
        height: 24px;
        .icon {
          color: #fff;
          width: 24px;
          font-size: 24px;
          height: 24px;
        }
      }
      .swiper-button-next {
        margin: -12px 0 0;
        top: 50%;
        width: 24px;
        height: 24px;
        .icon {
          color: #fff;
          width: 24px;
          font-size: 24px;
          height: 24px;
        }
      }
    }
    .swiper22 {
      margin: 10px 0 0 0;
      width: 100%;
      height: 212px;

      .swiper-button-prev:after {
        display:none;
      }
      .swiper-button-next:after {
        display:none;
      }

      .swiper-item {
        width: 100%;
        opacity: 0.4;
        height: auto;
        img {
          object-fit: cover;
          width: 100%;
          height: 150px;
        }
      }
      .swiper-slide.swiper-slide-thumb-active div {
        opacity: 1;
      }
      .swiper-button-prev {
        margin: -7px 0 0;
        top: 50%;
        width: 14px;
        height: 14px;
        .icon {
          color: #fff;
          width: 14px;
          font-size: 14px;
          height: 14px;
        }
      }
      .swiper-button-next {
        margin: -7px 0 0;
        top: 50%;
        width: 14px;
        height: 14px;
        .icon {
          color: #fff;
          width: 14px;
          font-size: 14px;
          height: 14px;
        }
      }
    }
  }
  .zancai {
    padding: 0;
    margin: 0px auto 20px;
    background: none;
    display: flex;
    width: 100%;
    justify-content: center;
    order: 3;
    .zan {
      cursor: pointer;
      border-radius: 8px;
      padding: 10px 20px;
      margin: 0 100px 0 0;
      background: #6a9bd8;
      transition: all 0.3s;
      display: flex;
      width: auto;
      justify-content: center;
      align-items: center;
      .icon {
        margin: 0 3px;
        color: #ffffff;
        font-size: 14px;
      }
      .text {
        margin: 0 3px;
        color: #ffffff;
        font-size: 16px;
      }
    }
    .zan:hover {
      background: #5889c4;
      .icon {
        color: #fff;
      }
      .text {
        color: #fff;
      }
    }
    .zanActive {
      cursor: pointer;
      border-radius: 8px;
      padding: 10px 20px;
      margin: 0 20px 0 0;
      background: #5889c4;
      display: flex;
      width: auto;
      justify-content: center;
      align-items: center;
      .icon {
        color: #fff;
      }
      .text {
        color: #fff;
      }
    }
    .zanActive:hover {
      background: #4a7ab0;
      .icon {
        color: #fff;
      }
      .text {
        color: #fff;
      }
    }

    .cai {
      cursor: pointer;
      border-radius: 8px;
      padding: 10px 20px;
      margin: 0;
      background: #8899b0;
      transition: all 0.3s;
      display: flex;
      width: auto;
      justify-content: center;
      align-items: center;
      .icon {
        margin: 0 3px;
        color: #ffffff;
        font-size: 14px;
      }
      .text {
        margin: 0 3px;
        color: #ffffff;
        font-size: 16px;
      }
    }
    .cai:hover {
      background: #78899e;
      .icon {
        color: #fff;
      }
      .text {
        color: #fff;
      }
    }
    .caiActive {
      background: #78899e;
      .icon {
        color: #fff;
      }
      .text {
        color: #fff;
      }
    }
    .caiActive:hover {
      background: #6a7a8e;
      .icon {
        color: #fff;
      }
      .text {
        color: #fff;
      }
    }
  }
  .hot {
    margin: 20px auto;
    background: none;
    width: 100%;
    height: auto;
    order: 80;
    .hot-title {
      padding: 20px 0 50px 50px;
      color: #2c3e6b;
      background: #e8f0fa;
      border-radius: 12px 12px 0 0;
      display: block;
      width: 100%;
      font-size: 30px;
      border: none;
      line-height: 50px;
      text-align: left;
    }
    .list-body {
      padding: 0;
      margin: -30px auto 0 ;
      background: none;
      display: flex;
      width: calc(99%);
      justify-content: center;
      height: auto;
      .list-item {
        cursor: pointer;
        border: 0px solid #eee;
        border-radius: 14px;
        padding: 0px 0 10px 0;
        margin: 0 10px 20px;
        background: #fff;
        width: calc(25% - 20px);
        height: auto;
        img {
          padding: 20px;
          object-fit: cover;
          display: block;
          width: 100%;
          height: 250px;
        }
        .name {
          padding: 20px 0 0 20px;
          overflow: hidden;
          color: #333;
          white-space: nowrap;
          width: 100%;
          font-size: 16px;
          line-height: 32px;
          text-overflow: ellipsis;
          text-align: center;
        }
        .time {
          padding: 0 0 0 30px;
          margin: 20px;
          color: #999;
          background: none;
          font-size: 14px;
          line-height: 24px;
          text-align: left;
        }
      }
    }
  }
  .recommend {
    margin: 20px auto;
    background: none;
    width: 100%;
    height: auto;
    order: 81;
    .recommend-title {
      padding: 20px 0 50px 50px;
      color: #2c3e6b;
      background: linear-gradient(135deg, #6a9bd8 0%, #4a7ab0 100%);
      border-radius: 12px 12px 0 0;
      display: block;
      width: 100%;
      font-size: 30px;
      border: none;
      line-height: 50px;
      text-align: left;
      color: #fff;
      font-weight: 600;
    }
    .list-body {
      padding: 0;
      margin: -30px auto 0 ;
      background: none;
      display: flex;
      width: calc(99%);
      justify-content: center;
      height: auto;
      .list-item {
        cursor: pointer;
        border: 0px solid #eee;
        border-radius: 14px;
        padding: 0px 0 10px 0;
        margin: 0 10px 20px;
        background: #fff;
        width: calc(25% - 20px);
        height: auto;
        box-shadow: 0 4px 12px rgba(106, 155, 216, 0.15);
        transition: all 0.3s ease;
        &:hover {
          transform: translateY(-4px);
          box-shadow: 0 8px 20px rgba(106, 155, 216, 0.25);
        }
        img {
          padding: 20px;
          object-fit: cover;
          display: block;
          width: 100%;
          height: 250px;
          border-radius: 14px 14px 0 0;
        }
        .name {
          padding: 15px 20px 5px;
          overflow: hidden;
          color: #1a365d;
          white-space: nowrap;
          width: 100%;
          font-size: 16px;
          line-height: 28px;
          text-overflow: ellipsis;
          text-align: center;
          font-weight: 500;
        }
        .author {
          padding: 0 20px 15px;
          color: #6a9bd8;
          font-size: 14px;
          text-align: center;
        }
      }
    }
  }
  /* 视频和右侧内容容器 */
  .video-content-wrapper {
    display: flex;
    gap: 20px;
    margin: 20px 0;
    width: 100%;
    order: 4;

    .video-section {
      flex: 0 0 400px;
      background: #fff;
      border-radius: 12px;
      box-shadow: 0 2px 12px rgba(100,140,200,0.07);
      overflow: hidden;

      video {
        border: 0;
        border-radius: 0;
        outline: none;
        display: block;
        width: 100%;
        height: 250px;
        object-fit: cover;
      }
    }

    .right-content {
      flex: 1;
      min-width: 0;
    }
  }

  /* 视频单独显示时的样式 */
  video.standalone {
    border: 0;
    border-radius: 12px;
    margin: 10px auto;
    outline: none;
    display: block;
    width: 100%;
    max-height: 400px;
    object-fit: contain;
  }
  .detail-tabs {
    border: 0px solid #DCDFE6;
    box-shadow: 0 2px 12px rgba(100,140,200,0.07);
    padding: 0;
    margin: 0;
    background: #fff;
    width: 100%;
    border-radius: 12px;
    overflow: hidden;

    ::v-deep .el-tabs__header .el-tabs__nav-wrap {
      margin-bottom: 0;
    }
    ::v-deep .el-tabs__header {
      padding: 8px 20px;
      background: linear-gradient(135deg, #6a9bd8 0%, #4a7ab0 100%);
      display: flex;
      width: 100%;
      border-color: transparent;
      border-width: 0;
      line-height: 1.5;
      justify-content: flex-start;
      border-style: solid;
      text-align: center;
    }

    ::v-deep .el-tabs__header .el-tabs__item {
      border: 0;
      padding: 0 24px;
      margin: 0 15px 0 0;
      color: #fff;
      font-weight: 500;
      display: inline-block;
      font-size: 15px;
      line-height: 36px;
      border-radius: 20px;
      background: rgba(255, 255, 255, 0.2);
      position: relative;
      list-style: none;
      height: 36px;
      transition: all 0.3s;
    }

    ::v-deep .el-tabs__header .el-tabs__item:hover {
      color: #fff;
      background: rgba(255, 255, 255, 0.3);
    }

    ::v-deep .el-tabs__header .el-tabs__item.is-active {
      border-radius: 20px;
      padding: 0 24px;
      margin: 0 15px 0 0;
      color: #6a9bd8;
      background: #fff;
      font-size: 15px;
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    }

    ::v-deep .el-tabs__content {
      padding: 20px;
      color: #333;
      background: #fff;
      width: 100%;
      font-size: 15px;
      min-height: 300px;
    }

    /* 书籍详情内容 */
    .detail-content {
      background: #fafbfc;
      border-radius: 8px;
      padding: 20px;
      line-height: 1.8;
      color: #4a5568;

      .ql-snow {
        background: transparent;
      }

      .ql-editor {
        padding: 0;
        min-height: 200px;
        font-size: 15px;
        color: #4a5568;
      }
    }
    .commentForm {
      box-shadow: none;
      padding: 0px;
      margin: 20px 0 20px;
      width: 100%;
      .item {
        display: block;
        width: 100%;
        justify-content: center;
        align-items: center;
        height: auto;
        ::v-deep .el-form-item__label {
          padding: 0 10px 0 0;
          color: #666;
          white-space: nowrap;
          width: 100%;
          font-size: 16px;
          line-height: 1;
          text-align: left;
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
          ::v-deep .avatar-uploader {
            height: 0;
            line-height: 0;
          }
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
      }
      .commentBtn {
        padding: 0;
        margin: 10px 0 0;
        width: 100%;
        text-align: center;
        height: auto;
        .submitBtn {
          border: 0;
          cursor: pointer;
          border-radius: 40px;
          padding: 0 20px;
          margin: 0 20px 0 0;
          outline: none;
          color: #fff;
          background: #6a9bd8;
          width: 206px;
          font-size: 20px;
          line-height: 60px;
          height: 60px;
        }
        .submitBtn:hover {
          opacity: 0.7;
        }
        .resetBtn {
          border: 0;
          cursor: pointer;
          border-radius: 40px;
          padding: 0 20px;
          margin: 0 20px 0 0;
          outline: none;
          color: #fff;
          background: #6a9bd8;
          width: 206px;
          font-size: 20px;
          line-height: 60px;
          height: 60px;
        }
        .resetBtn:hover {
          opacity: 0.7;
        }
      }
    }
    .comment-list {
      padding: 0;
      margin: 20px 0 0;
      display: flex;
      flex-direction: column;
      gap: 16px;
      width: 100%;

      .comment-item {
        padding: 16px;
        background: #fff;
        border-radius: 12px;
        box-shadow: 0 2px 8px rgba(100, 140, 200, 0.06);
        border: 1px solid #f0f2f5;
        position: relative;
        transition: all 0.3s ease;

        &:hover {
          box-shadow: 0 4px 16px rgba(100, 140, 200, 0.1);
          transform: translateY(-2px);
        }

        .is-self {
          position: absolute;
          top: 16px;
          right: 16px;
          background: linear-gradient(135deg, #6a9bd8 0%, #4a7ab0 100%);
          padding: 4px 12px;
          border-radius: 12px;
          font-size: 12px;
          color: #fff;
          font-weight: 500;
          display: flex;
          align-items: center;
          gap: 4px;

          .icon {
            font-size: 12px;
          }
        }

        .istop {
          position: absolute;
          top: 16px;
          right: 16px;
          background: linear-gradient(135deg, #ffd700 0%, #ffb700 100%);
          padding: 4px 12px;
          border-radius: 12px;
          font-size: 12px;
          color: #8b4513;
          font-weight: 500;
        }

        .user {
          display: flex;
          align-items: center;
          gap: 12px;
          margin-bottom: 12px;

          .el-image {
            width: 44px;
            height: 44px;
            border-radius: 50%;
            object-fit: cover;
            border: 2px solid #f0f2f5;
          }

          .user-info {
            display: flex;
            align-items: center;
            gap: 6px;
          }

          .name {
            font-size: 15px;
            font-weight: 600;
            color: #1a365d;
          }

          .level-badge {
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

        .comment-content-box {
          display: flex;
          flex-direction: column;
          gap: 8px;

          .ql-snow {
            background: transparent;
          }

          .ql-editor {
            padding: 0;
            margin: 0;
            font-size: 15px;
            color: #4a5568;
            line-height: 1.6;
            min-height: 40px;
          }

          .comment-time {
            font-size: 13px;
            color: #9ca3af;
          }

          .zancai-box {
            display: flex;
            gap: 20px;
            margin-top: 12px;
            padding-top: 12px;
            border-top: 1px solid #f0f2f5;

            .zan-item, .cai-item {
              display: flex;
              align-items: center;
              gap: 6px;
              cursor: pointer;
              padding: 6px 12px;
              border-radius: 20px;
              transition: all 0.2s ease;

              &:hover {
                background: #f8fafc;
              }

              .icon {
                font-size: 16px;
                color: #9ca3af;
              }

              .label {
                font-size: 14px;
                color: #6b7280;
              }

              .num {
                font-size: 14px;
                color: #6b7280;
              }

              &.active {
                background: rgba(248, 113, 113, 0.1);

                .icon {
                  color: #f87171;
                }

                .label {
                  color: #f87171;
                }

                .num {
                  color: #f87171;
                }
              }
            }
          }

          .comment-btn {
            display: flex;
            justify-content: flex-end;
            margin-top: 8px;

            .delBtn {
              border: none;
              cursor: pointer;
              border-radius: 6px;
              padding: 6px 16px;
              color: #fff;
              background: #ef4444;
              font-size: 13px;
              transition: all 0.2s ease;

              &:hover {
                background: #dc2626;
              }
            }
          }
        }
      }
    }

    /* 展开按钮 */
    .expand-btn-box {
      display: flex;
      justify-content: center;
      margin-top: 20px;
      padding-top: 20px;
      border-top: 1px solid #f0f2f5;

      .expandBtn {
        border: 1px solid #6a9bd8;
        border-radius: 25px;
        padding: 10px 30px;
        color: #6a9bd8;
        background: #fff;
        font-size: 14px;
        font-weight: 500;
        transition: all 0.3s ease;

        &:hover {
          background: #6a9bd8;
          color: #fff;
        }
      }
    }
    .el-rate {
      padding: 0;
      width: 100%;
      line-height: 24px;
      height: auto;
      ::v-deep .el-rate__item {
        cursor: pointer;
        display: inline-block;
        vertical-align: middle;
        position: relative;
      }

      ::v-deep .el-rate__item .el-rate__icon {
        margin: 0 3px;
        display: block;
        font-size: 18px;
        position: relative;
        transition: .3s;
      }
    }
  }
}
.share_view{
  box-shadow: 0 1px 6px rgba(0,0,0,.3);
  z-index: 11;
  bottom: 20%;
  background: #fff;
  position: fixed;
  right: 0;
  .share-weibo {
    padding: 5px;
    display: flex;
    width: 40px;
    height: 40px;
    img {
      object-fit: cover;
      display: block;
      width: 100%;
      height: 100%;
    }
  }
  .share-qq {
    padding: 5px;
    display: flex;
    width: 40px;
    height: 40px;
    img {
    }
  }
  .share:last-of-type{
    border:none;
  }
}
// 在线阅读弹窗样式
.reader-toolbar {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 20px;
  padding: 10px 0;
  border-bottom: 1px solid #e8eef5;
  margin-bottom: 10px;
  .reader-page-info {
    color: #666;
    font-size: 14px;
  }
  .reader-font-btns {
    .font-size-label {
      color: #333;
      font-weight: 500;
      min-width: 50px;
    }
  }
}
.reader-content {
  min-height: 55vh;
  max-height: 60vh;
  overflow-y: auto;
  padding: 20px;
  background: #fafbfc;
  border-radius: 8px;
  line-height: 1.8;
  color: #333;
  .reader-loading, .reader-empty {
    text-align: center;
    color: #999;
    padding: 80px 0;
    font-size: 16px;
  }
  .reader-page {
    white-space: pre-wrap;
    word-break: break-all;
  }
}
.reader-footer {
  display: flex;
  justify-content: center;
  gap: 20px;
  padding: 15px 0 5px;
  border-top: 1px solid #e8eef5;
  margin-top: 10px;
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