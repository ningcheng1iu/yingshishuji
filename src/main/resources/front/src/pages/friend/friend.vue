<template>
  <div class="friend-page">
    <!-- 搜索添加好友区域 -->
    <div class="search-area">
      <el-input
          v-model="searchKey"
          placeholder="搜索账号或手机号添加好友"
          class="search-input"
          @keyup.enter.native="searchUser"
      >
        <el-button slot="append" icon="el-icon-search" @click="searchUser"></el-button>
      </el-input>
      <el-button
          class="delete-friend-btn"
          icon="el-icon-delete"
          size="small"
          type="danger"
          :disabled="!currentFriend"
          @click="deleteFriend(currentFriend.friendid)"
      >
        删除好友
      </el-button>
      <div v-if="searchResult.length > 0" class="search-result">
        <div class="search-result-header">
          <span class="result-count">找到 {{ searchResult.length }} 个结果</span>
          <el-button size="mini" icon="el-icon-close" @click="clearSearchResult">收起</el-button>
        </div>
        <div
            v-for="user in searchResult"
            :key="user.id"
            class="search-item"
        >
          <img
              :src="user.touxiang ? baseUrl + user.touxiang : require('@/assets/avator.png')"
              class="avatar"
          >
          <div class="user-info">
            <div class="username">{{ user.yonghuxingming }}</div>
            <div class="account">账号：{{ user.yonghuzhanghao }}</div>
          </div>
          <el-button
              v-if="!isFriend(user.id)"
              type="primary"
              size="small"
              @click="addFriendRequest(user.id)"
          >
            添加好友
          </el-button>
          <span v-else class="friend-tag">已添加</span>
        </div>
      </div>
    </div>

    <div class="main-content">
      <!-- 好友列表 -->
      <div class="friend-list">
        <div class="list-header">
          <span class="title">好友列表</span>
          <span class="count">{{ friendList.length }}位好友</span>
        </div>
        <el-scrollbar class="scrollbar">
          <div
              v-for="friend in friendList"
              :key="friend.id"
              class="friend-item"
              :class="{ active: currentFriend && currentFriend.id == friend.id }"
              @click="selectFriend(friend)"
          >
            <div class="avatar-wrapper">
            <img
                :src="friend.touxiang ? baseUrl + friend.touxiang : require('@/assets/avator.png')"
                class="friend-avatar"
                @click.stop="showUserCard(friend.friendid)"
            >
            <div v-if="friend.unreadCount > 0" class="unread-dot"></div>
            <div v-if="friend.dengji" class="level-badge">Lv.{{ friend.dengji }}</div>
            <div class="online-status" :class="{ online: isFriendOnline(friend.friendid) }"></div>
            <div v-if="friend.unreadCount > 0 && isFriendOnline(friend.friendid)" class="unread-dot-overlay"></div>
          </div>
          <div class="friend-info">
            <div class="friend-name">{{ friend.yonghuxingming }}</div>
            <div class="last-message">{{ truncateText(friend.lastMessage) || '暂无消息' }}</div>
          </div>
          <div v-if="friend.unreadCount > 0" class="unread-badge">{{ friend.unreadCount }}</div>
          </div>
        </el-scrollbar>
      </div>

      <!-- 聊天框 -->
      <div class="chat-area">
        <div v-if="currentFriend" class="chat-content">
          <!-- 聊天头部 -->
          <div class="chat-header">
            <img
                :src="currentFriend.touxiang ? baseUrl + currentFriend.touxiang : require('@/assets/avator.png')"
                class="chat-avatar"
            >
            <div class="chat-title">{{ currentFriend.yonghuxingming }}</div>
            <el-button class="close-btn" icon="el-icon-close" @click="currentFriend = null"></el-button>
          </div>

          <!-- 消息列表 -->
          <el-scrollbar class="message-scroll" ref="messageScroll">
            <div class="message-list">
              <div
                  v-for="(msg, index) in chatMessages"
                  :key="index"
                  class="message-item"
                  :class="{ 'self': msg.senduserid == currentUserId }"
              >
                <img
                    :src="msg.senduserid == currentUserId ? (currentUserAvatar ? baseUrl + currentUserAvatar : require('@/assets/avator.png')) : (currentFriend.touxiang ? baseUrl + currentFriend.touxiang : require('@/assets/avator.png'))"
                    class="message-avatar"
                >
                <div class="message-content" v-html="formatMessageContent(msg.content)" @click="handleMessageClick">
                </div>
                <div class="message-meta">
                  <span class="message-time">{{ formatTime(msg.addtime) }}</span>
                  <span v-if="msg.senduserid == currentUserId" class="message-status" :class="{ 'read': msg.isread == 1 }">
                    {{ msg.isread == 1 ? '已读' : '未读' }}
                  </span>
                </div>
              </div>
            </div>
          </el-scrollbar>

          <!-- 消息输入框 -->
          <div class="message-input-area">
            <el-input
                v-model="messageContent"
                placeholder="输入消息..."
                class="message-input"
                @keyup.enter.native="sendMessage"
            ></el-input>
            <el-button type="info" @click="showBookSelector = true">选择书籍</el-button>
            <el-button type="primary" @click="sendMessage">发送</el-button>
          </div>
        </div>
        <div v-else class="empty-chat">
          <el-icon class="empty-icon" size="48" type="el-icon-user"></el-icon>
          <p>选择一个好友开始聊天</p>
        </div>
      </div>
    </div>

    <!-- 好友请求提示 -->
    <div v-if="friendRequests.length > 0" class="request-notification">
      <span>您有 {{ friendRequests.length }} 条好友请求</span>
      <el-button size="small" @click="showRequests = true">查看</el-button>
    </div>

    <!-- 好友请求弹窗 -->
    <el-dialog title="好友请求" :visible.sync="showRequests" width="400px">
      <div v-for="request in friendRequests" :key="request.id" class="request-item">
        <img
            :src="request.touxiang ? baseUrl + request.touxiang : require('@/assets/avator.png')"
            class="request-avatar"
        >
        <div class="request-info">
          <div class="request-name">{{ request.yonghuxingming }}</div>
          <div class="request-time">{{ formatTime(request.addtime) }}</div>
        </div>
        <div class="request-actions">
          <el-button size="mini" type="success" @click="handleRequest(request.id, 1)">通过</el-button>
          <el-button size="mini" type="danger" @click="handleRequest(request.id, 2)">拒绝</el-button>
        </div>
      </div>
    </el-dialog>

    <!-- 用户浮动卡片 -->
    <div v-if="userCardVisible" class="user-card-mask" @click="hideUserCard"></div>
    <div v-if="userCardVisible" class="user-card-popup show">
      <div class="user-card-inner" @click.stop>
        <button class="card-close-btn" @click="hideUserCard">
          <span>×</span>
        </button>
        <div class="card-avatar-section">
          <img
              :src="currentUserInfo && currentUserInfo.touxiang ? baseUrl + currentUserInfo.touxiang : require('@/assets/avator.png')"
              class="card-avatar"
          />
          <div class="card-online-dot" :class="{ online: isUserOnline }"></div>
        </div>
        <div class="card-info-section">
          <div class="card-username">{{ currentUserInfo && currentUserInfo.yonghuxingming || '未知用户' }}</div>
          <div class="card-account">账号：{{ currentUserInfo && currentUserInfo.yonghuzhanghao || '未知账号' }}</div>
          <div v-if="currentUserInfo && currentUserInfo.gexingqianming" class="card-signature">{{ currentUserInfo.gexingqianming }}</div>
          <div v-else class="card-signature-empty">暂无个性签名</div>
          <div class="card-level-section">
            <span class="card-level-badge">Lv.{{ currentUserInfo && currentUserInfo.dengji || 1 }}</span>
            <span class="card-exp-info">经验值 {{ currentUserInfo && currentUserInfo.jingyan || 0 }}</span>
          </div>
          <div class="card-exp-bar">
            <div class="card-exp-progress" :style="{ width: getUserExpPercent() + '%' }"></div>
          </div>
        </div>
        <div class="card-actions">
          <button class="action-btn send-message-btn" @click="handleSendMessage">
            <span>发消息</span>
          </button>
          <button class="action-btn already-friend-btn">
            <span>已添加</span>
          </button>
        </div>
      </div>
    </div>

    <!-- 书籍选择弹窗 -->
    <el-dialog title="选择书籍" :visible.sync="showBookSelector" width="600px" @open="showBookSelectorChange(true)">
      <!-- 标签切换 -->
      <div class="book-tabs">
        <el-button
            :class="{ active: bookTab === 'all' }"
            @click="switchBookTab('all')"
        >全部书籍</el-button>
        <el-button
            :class="{ active: bookTab === 'favorites' }"
            @click="switchBookTab('favorites')"
        >我的收藏</el-button>
      </div>
      <div class="book-search">
        <el-input
            v-model="bookSearchKey"
            placeholder="搜索书籍名称或作者..."
            class="book-search-input"
            @keyup.enter.native="searchBooks"
        >
          <el-button slot="append" icon="el-icon-search" @click="searchBooks"></el-button>
        </el-input>
      </div>
      <el-scrollbar class="book-list-scroll">
        <div class="book-list">
          <div
              v-for="book in (bookTab === 'all' ? bookList : favoriteBooks)"
              :key="book.id"
              class="book-item"
              @click="selectBook(book)"
          >
            <img
                :src="book.tushutupian ? (book.tushutupian.startsWith('http') ? book.tushutupian.split(',')[0] : baseUrl + book.tushutupian.split(',')[0]) : require('@/assets/avator.png')"
                class="book-cover"
            />
            <div class="book-info">
              <div class="book-title">{{ book.shujimingcheng }}</div>
              <div class="book-author">作者：{{ book.zuozhe || '-' }}</div>
              <div class="book-category">分类：{{ book.shujifenlei || '-' }}</div>
            </div>
          </div>
          <div v-if="(bookTab === 'all' ? bookList : favoriteBooks).length === 0" class="empty-book-list">
            <el-icon class="empty-icon" size="48" type="el-icon-book-open"></el-icon>
            <p>{{ bookTab === 'all' ? '暂无书籍' : '暂无收藏' }}</p>
          </div>
        </div>
      </el-scrollbar>
    </el-dialog>
  </div>
</template>

<script>
export default {
  data() {
    return {
      baseUrl: '',
      searchKey: '',
      searchResult: [],
      friendList: [],
      friendRequests: [],
      currentFriend: null,
      chatMessages: [],
      messageContent: '',
      currentUserId: null,
      currentUserAvatar: '',
      showRequests: false,
      websock: null,
      onlineUserIds: [],  // 在线用户ID列表
      showBookSelector: false,
      bookSearchKey: '',
      bookList: [],
      bookTab: 'all',  // 'all' 或 'favorites'
      favoriteBooks: [],
      // 用户卡片相关
      userCardVisible: false,
      selectedUserId: null,
      currentUserInfo: null,
      isUserFriend: false,
      isUserOnline: false
    }
  },
  created() {
    this.baseUrl = this.$config.baseUrl;
    this.currentUserId = Number(localStorage.getItem('frontUserid'));
    this.currentUserAvatar = localStorage.getItem('frontHeadportrait');
    this.loadFriendList();
    this.loadFriendRequests();
    this.loadOnlineUsers();
    this.initWebSocket();
    // 定期刷新在线状态
    setInterval(() => {
      this.loadOnlineUsers();
    }, 10000);
  },
  destroyed() {
    this.websocketOnclose();
  },
  methods: {
    clearSearchResult() {
      this.searchResult = [];
      this.searchKey = '';
    },
    searchUser() {
      if (!this.searchKey) return;
      this.$http.get('yonghu/list', {
        params: {
          keyword: this.searchKey,
          limit: 10
        }
      }).then(res => {
        if (res.data.code == 0) {
          this.searchResult = res.data.data.list;
        }
      });
    },
    addFriendRequest(friendid) {
      this.$http.post('friend/add', {
        friendid: friendid
      }).then(res => {
        if (res.data.code == 0) {
          this.$message.success('发送好友请求成功');
          this.searchResult = [];
          this.searchKey = '';
        } else {
          this.$message.error(res.data.msg);
        }
      });
    },
    isFriend(userId) {
      return this.friendList.some(f => f.id == userId);
    },
    loadFriendList() {
      this.$http.get('friend/list').then(res => {
        if (res.data.code == 0) {
          this.friendList = res.data.data;
          this.loadUnreadCount();
          // 为每个好友加载最新消息
          this.friendList.forEach(friend => {
            this.loadFriendLastMessage(friend.friendid, friend.id);
          });
          // 如果当前有选中的好友，刷新其聊天记录
          if (this.currentFriend) {
            this.loadChatHistory(this.currentFriend.friendid);
          }
        }
      });
    },
    loadFriendLastMessage(friendid, userId) {
      this.$http.get('friend/chat/history', {
        params: {
          friendid: friendid,
          limit: 1
        }
      }).then(res => {
        if (res.data.code == 0 && res.data.data.length > 0) {
          const friendIndex = this.friendList.findIndex(f => f.id == userId);
          if (friendIndex >= 0) {
            // 使用 Vue.set 确保响应式更新
            this.$set(this.friendList[friendIndex], 'lastMessage', res.data.data[0].content);
            this.$set(this.friendList[friendIndex], 'lastMessageTime', res.data.data[0].addtime);
          }
          // 更新好友列表排序
          this.sortFriendList();
        }
      });
    },
    loadFriendRequests() {
      this.$http.get('friend/requests').then(res => {
        if (res.data.code == 0) {
          this.friendRequests = res.data.data;
        }
      });
    },
    loadOnlineUsers() {
      this.$http.get('friend/online').then(res => {
        if (res.data.code == 0) {
          this.onlineUserIds = res.data.data;
        }
      });
    },
    isFriendOnline(friendId) {
      // 确保类型完全匹配，将 friendId 转为字符串进行比较
      return this.onlineUserIds.includes(String(friendId));
    },
    loadUnreadCount() {
      this.$http.get('friend/chat/unread').then(res => {
        if (res.data.code == 0) {
          const unreadMap = {};
          res.data.data.forEach(item => {
            unreadMap[item.senduserid] = item.count;
          });
          this.friendList.forEach(friend => {
            friend.unreadCount = unreadMap[friend.friendid] || 0;
          });
        }
      });
    },
    selectFriend(friend) {
			this.currentFriend = friend;
			friend.unreadCount = 0;
			this.loadChatHistory(friend.friendid);
		},
    loadChatHistory(friendid) {
      this.$http.get('friend/chat/history', {
        params: {
          friendid: friendid
        }
      }).then(res => {
        if (res.data.code == 0) {
          // 后端按时间降序返回，反转数组以保持正确的聊天顺序
          this.chatMessages = res.data.data.reverse();
          // 更新好友列表中的最后一条消息（数组最后一个元素是最新消息）
          if (this.chatMessages.length > 0) {
            const lastMsg = this.chatMessages[this.chatMessages.length - 1];
            const friendIndex = this.friendList.findIndex(f => f.friendid == friendid);
            if (friendIndex >= 0) {
              this.friendList[friendIndex].lastMessage = lastMsg.content;
            }
          }
          this.$nextTick(() => {
            this.scrollToBottom();
          });
        }
      });
    },
    scrollToBottom() {
      const scroll = this.$refs.messageScroll;
      if (scroll) {
        // el-scrollbar 的真实滚动容器是其内部的 wrap 元素
        const scrollWrap = scroll.$el.querySelector('.el-scrollbar__wrap');
        if (scrollWrap) {
          setTimeout(() => {
            scrollWrap.scrollTop = scrollWrap.scrollHeight;
          }, 100);
        } else {
          // 备用方案：直接设置组件的 scrollTop
          setTimeout(() => {
            scroll.scrollTop = scroll.scrollHeight;
          }, 100);
        }
      }
    },
    // 好友列表排序：按最后消息时间降序，有未读消息的优先
    sortFriendList() {
      this.friendList.sort((a, b) => {
        // 有未读消息的优先
        if (a.unreadCount > 0 && b.unreadCount === 0) return -1;
        if (a.unreadCount === 0 && b.unreadCount > 0) return 1;
        // 按最后消息时间降序
        const timeA = a.lastMessageTime || 0;
        const timeB = b.lastMessageTime || 0;
        return new Date(timeB) - new Date(timeA);
      });
    },
    sendMessage() {
      if (!this.messageContent || !this.currentFriend) return;

      this.$http.post('friend/chat/send', {
        friendid: this.currentFriend.friendid,
        content: this.messageContent,
        type: 1
      }).then(res => {
        if (res.data.code == 0) {
          const newMsg = {
            senduserid: this.currentUserId,
            receiveuserid: this.currentFriend.friendid,
            content: this.messageContent,
            type: 1
          };
          this.chatMessages.push(newMsg);
          // 更新好友列表中的最后一条消息
          const friendIndex = this.friendList.findIndex(f => f.friendid == this.currentFriend.friendid);
          if (friendIndex >= 0) {
              this.friendList[friendIndex].lastMessage = this.messageContent;
              this.friendList[friendIndex].lastMessageTime = new Date().toISOString();
            }
            this.messageContent = '';
          this.$nextTick(() => {
            this.scrollToBottom();
          });
          // 更新好友列表排序
          this.sortFriendList();
        } else {
          this.$message.error(res.data.msg);
        }
      });
    },
    handleRequest(id, status) {
      this.$http.post('friend/handle', {
        id: id,
        status: status
      }).then(res => {
        if (res.data.code == 0) {
          this.$message.success(status == 1 ? '通过好友请求成功' : '拒绝好友请求成功');
          this.friendRequests = this.friendRequests.filter(r => r.id != id);
          if (status == 1) {
            this.loadFriendList();
          }
        } else {
          this.$message.error(res.data.msg);
        }
      });
    },
    truncateText(text, maxLength = 8) {
      if (!text) return '';
      return text.length > maxLength ? text.slice(0, maxLength) + '...' : text;
    },
    deleteFriend(friendid) {
      this.$confirm('确定要删除这位好友吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http.post('friend/delete', {
          friendid: friendid
        }).then(res => {
          if (res.data.code == 0) {
            this.$message.success('删除好友成功');
            this.friendList = this.friendList.filter(f => f.friendid != friendid);
            if (this.currentFriend && this.currentFriend.friendid == friendid) {
              this.currentFriend = null;
              this.chatMessages = [];
            }
          } else {
            this.$message.error(res.data.msg);
          }
        });
      }).catch(() => {
        this.$message.info('已取消删除');
      });
    },
    formatTime(time) {
      if (!time) return '';
      const date = new Date(time);
      return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`;
    },
    initWebSocket() {
      const userId = this.currentUserId;
      if (!userId) return;

      const wsUrl = `ws://127.0.0.1:8080/yingshisj59p6mwas/ws?user_id=${userId}`;
      console.log('正在连接WebSocket:', wsUrl);
      this.websock = new WebSocket(wsUrl);

      this.websock.onopen = this.websocketOnopen;
      this.websock.onerror = this.websocketOnerror;
      this.websock.onmessage = this.websocketOnmessage;
      this.websock.onclose = this.websocketOnclose;

      this.websock.onclose = (e) => {
        console.log('WebSocket连接关闭, 用户ID:', this.currentUserId, '原因:', e.reason, '代码:', e.code);
      };
    },
    websocketOnopen() {
      console.log('WebSocket连接成功, 用户ID:', this.currentUserId);
      if (this.currentFriend) {
        this.loadChatHistory(this.currentFriend.friendid);
      }
    },
    websocketOnerror() {
      console.log('WebSocket连接错误, 用户ID:', this.currentUserId);
    },
    websocketOnmessage(e) {
      try {
        const message = JSON.parse(e.data);

        if (message.type === 'friend_message') {
          const shouldDisplay = this.currentFriend && (message.senduserid == this.currentFriend.friendid || message.receiveuserid == this.currentFriend.friendid);

          if (shouldDisplay) {
            this.chatMessages.push({
            senduserid: message.senduserid,
            receiveuserid: message.receiveuserid,
            content: message.content,
            type: message.msgType,
            addtime: message.addtime
          });
          this.$nextTick(() => {
            this.scrollToBottom();
          });
          // 更新好友列表中的最后一条消息和排序
          const friendIndex = this.friendList.findIndex(f => f.friendid == message.senduserid);
          if (friendIndex >= 0) {
            this.friendList[friendIndex].lastMessage = message.content;
            this.friendList[friendIndex].lastMessageTime = message.addtime;
          }
          this.sortFriendList();
          } else {
            this.loadUnreadCount();
          }
        }
      } catch (error) {
        console.error('解析WebSocket消息失败:', error);
      }
    },
    websocketOnclose() {
      if (this.websock) {
        this.websock.close();
        this.websock = null;
      }
    },
    websocketSend(text) {
      if (this.websock && this.websock.readyState === WebSocket.OPEN) {
        this.websock.send(text);
      }
    },
    showBookSelectorChange(val) {
      if (val) {
        // 弹窗打开时加载默认数据
        if (this.bookTab === 'all') {
          this.searchBooks();
        } else {
          this.loadFavoriteBooks();
        }
      }
    },
    switchBookTab(tab) {
      this.bookTab = tab;
      this.bookSearchKey = '';
      if (tab === 'all') {
        this.searchBooks();
      } else {
        this.loadFavoriteBooks();
      }
    },
    searchBooks() {
      let params = {
        limit: 20,
        sfsh: '是'  // 只显示已审核通过的书籍
      };
      // 添加搜索条件
      if (this.bookSearchKey && this.bookSearchKey.trim()) {
        params.orShujimingcheng = '%' + this.bookSearchKey + '%';
        params.orZuozhe = '%' + this.bookSearchKey + '%';
      }
      this.$http.get('shujixinxi/list', {
        params: params
      }).then(res => {
        if (res.data.code == 0) {
          this.bookList = res.data.data.list;
        }
      });
    },
    loadFavoriteBooks() {
      this.$http.get('storeup/list', {
        params: {
          page: 1,
          limit: 20,
          type: '1',  // 收藏类型
          tablename: 'shujixinxi',
          userid: this.currentUserId
        }
      }).then(res => {
        if (res.data.code == 0) {
          // 将收藏记录转换为书籍信息
          this.favoriteBooks = res.data.data.list.map(item => {
            return {
              id: item.refid,
              shujimingcheng: item.name,
              zuozhe: item.zuozhe || '-',
              shujifenlei: item.shujifenlei || '-',
              tushutupian: item.picture
            };
          });
        }
      });
    },
    selectBook(book) {
      // 生成书籍链接格式：[书籍名称](book://{id})
      const bookLink = `[${book.shujimingcheng}](book://${book.id})`;
      this.messageContent += (this.messageContent ? ' ' : '') + bookLink;
      this.showBookSelector = false;
    },
    handleBookLinkClick(bookId) {
      // 跳转到书籍详情页面
      this.$router.push({ path: '/index/shujixinxiDetail', query: { id: bookId } });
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

      // 先从好友列表中查找用户信息（快速显示）
      const friendInfo = this.friendList.find(f => f.friendid == userId);
      if (friendInfo) {
        this.currentUserInfo = {
          id: friendInfo.friendid,
          yonghuxingming: friendInfo.yonghuxingming || '未知用户',
          yonghuzhanghao: friendInfo.yonghuzhanghao || '未知账号',
          touxiang: friendInfo.touxiang,
          dengji: friendInfo.dengji || 1,
          jingyan: friendInfo.jingyan || 0,
          gexingqianming: friendInfo.gexingqianming || friendInfo.bianhao || null
        };
      }

      // 然后调用完整接口获取详细信息
      this.loadUserInfo(userId);
      // 检查是否为好友（这里已经是好友，所以直接设为true）
      this.isUserFriend = true;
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
        }
      }).catch(() => {
        // 如果接口失败，保持现有信息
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
    // 发消息操作
    handleSendMessage() {
      if (!this.currentUserInfo) return;
      this.hideUserCard();
      // 查找该用户在好友列表中的信息
      const friend = this.friendList.find(f => f.friendid == this.currentUserInfo.id);
      if (friend) {
        this.selectFriend(friend);
      }
    },
    formatMessageContent(content) {
      // 将书籍链接格式转换为可点击的链接
      if (!content) return '';
      // 匹配 [书籍名称](book://{id}) 格式
      const regex = /\[([^\]]+)\]\(book:\/\/(\d+)\)/g;
      return content.replace(regex, '<a href="javascript:void(0)" class="book-link" data-book-id="$2">$1</a>');
    },
    handleMessageClick(event) {
      const target = event.target;
      if (target.classList.contains('book-link')) {
        const bookId = target.getAttribute('data-book-id');
        if (bookId) {
          this.handleBookLinkClick(bookId);
        }
      }
    }
  }
}
</script>

<style scoped>
.friend-page {
  height: calc(100vh - 102px);
  display: flex;
  flex-direction: column;
  background: #f5f8fc;
}

/* 用户卡片遮罩层 */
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

/* 浮动用户卡片样式 */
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

  /* 关闭按钮 */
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
        font-size: 12px;
        color: #999;
      }
    }

    .card-exp-bar {
      height: 6px;
      background: #f0f0f0;
      border-radius: 3px;
      overflow: hidden;

      .card-exp-progress {
        height: 100%;
        background: linear-gradient(90deg, #667eea 0%, #764ba2 100%);
        border-radius: 3px;
        transition: width 0.3s ease;
      }
    }
  }

  .card-actions {
    display: flex;
    gap: 12px;
    margin-top: 16px;

    .action-btn {
      flex: 1;
      padding: 10px;
      border: none;
      border-radius: 8px;
      font-size: 14px;
      font-weight: 500;
      cursor: pointer;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 6px;
      transition: all 0.2s ease;

      &.add-friend-btn {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: #fff;

        &:hover {
          transform: translateY(-2px);
          box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);
        }
      }

      &.already-friend-btn {
        background: #f0f0f0;
        color: #999;
        cursor: not-allowed;
      }

      &.send-message-btn {
        background: linear-gradient(135deg, #52c41a 0%, #389e0d 100%);
        color: #fff;

        &:hover {
          transform: translateY(-2px);
          box-shadow: 0 4px 12px rgba(82, 196, 26, 0.4);
        }
      }
    }
  }
}

@keyframes fadeIn {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}

.search-area {
  padding: 15px 20px;
  background: #fff;
  border-bottom: 1px solid #e8edf3;
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
  gap: 10px;
}

.search-input {
  width: 400px;
  margin-right: 10px;
}

.delete-friend-btn {
  margin-left: 10px;
}

.search-result {
  width: 100%;
  margin-top: 5px;
  background: #fff;
  border: 1px solid #e8edf3;
  border-radius: 4px;
  .search-result-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 10px 15px;
    border-bottom: 1px solid #f5f8fc;
    .result-count {
      font-size: 12px;
      color: #999;
    }
  }
}

.search-item {
  display: flex;
  align-items: center;
  padding: 10px 15px;
  border-bottom: 1px solid #f5f8fc;
  &:last-child {
    border-bottom: none;
  }
  .avatar {
    width: 40px;
    height: 40px;
    border-radius: 50%;
  }
  .user-info {
    flex: 1;
    margin-left: 12px;
    .username {
      font-weight: 500;
    }
    .account {
      font-size: 12px;
      color: #999;
    }
  }
  .friend-tag {
    color: #67c23a;
    font-size: 12px;
  }
}

.main-content {
  flex: 1;
  display: flex;
  overflow: hidden;
}

.friend-list {
  width: 300px;
  background: #fff;
  border-right: 1px solid #e8edf3;
  display: flex;
  flex-direction: column;
  .list-header {
    padding: 15px 20px;
    border-bottom: 1px solid #e8edf3;
    display: flex;
    justify-content: space-between;
    align-items: center;
    .title {
      font-weight: 600;
    }
    .count {
      font-size: 12px;
      color: #999;
    }
  }
  .scrollbar {
    flex: 1;
    height: 0;
  }
}

.friend-item {
  display: flex;
  align-items: center;
  padding: 12px 15px;
  cursor: pointer;
  &:hover {
    background: #f5f8fc;
    .delete-btn {
      opacity: 1;
    }
  }
  &.active {
    background: #e8f4fc;
  }
  .avatar-wrapper {
    position: relative;
    .friend-avatar {
      width: 45px;
      height: 45px;
      border-radius: 50%;
    }
    .unread-dot {
        position: absolute;
        top: 0;
        right: 0;
        width: 10px;
        height: 10px;
        background: #f56c6c;
        border-radius: 50%;
        border: 2px solid #fff;
        z-index: 2;
      }
      .unread-dot-overlay {
        position: absolute;
        top: -2px;
        right: -2px;
        width: 14px;
        height: 14px;
        background: #f56c6c;
        border-radius: 50%;
        border: 2px solid #fff;
        z-index: 3;
      }
    .level-badge {
      position: absolute;
      bottom: -2px;
      left: 50%;
      transform: translateX(-50%);
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      color: #fff;
      font-size: 10px;
      padding: 1px 6px;
      border-radius: 10px;
      border: 2px solid #fff;
      white-space: nowrap;
    }
    .online-status {
        position: absolute;
        bottom: -2px;
        right: -2px;
        width: 12px;
        height: 12px;
        background: #ccc;
        border-radius: 50%;
        border: 2px solid #fff;
        &.online {
          background: #67c23a;
        }
      }
  }
  .friend-info {
    flex: 1;
    margin-left: 12px;
    .friend-name {
      font-weight: 500;
    }
    .last-message {
      font-size: 12px;
      color: #999;
      margin-top: 4px;
    }
  }
  .unread-badge {
    background: #f56c6c;
    color: #fff;
    font-size: 12px;
    padding: 2px 6px;
    border-radius: 10px;
  }
}

.chat-area {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: #fff;
}

.chat-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  height: 0;
}

.chat-header {
  display: flex;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #e8edf3;
  background: #f5f8fc;
  .chat-avatar {
    width: 40px;
    height: 40px;
    border-radius: 50%;
  }
  .chat-title {
    flex: 1;
    margin-left: 12px;
    font-weight: 600;
  }
  .close-btn {
    padding: 0;
    width: 32px;
    height: 32px;
  }
}

.message-scroll {
  flex: 1;
  height: 0;
  padding: 15px;
}

.message-list {
  .message-item {
    display: flex;
    margin-bottom: 15px;
    &.self {
      flex-direction: row-reverse;
      .message-content {
        background: #6a9bd8;
        color: #fff;
        border-radius: 12px 0 12px 12px;
      }
      .message-meta {
        justify-content: flex-end;
        margin-right: 10px;
      }
    }
    .message-avatar {
      width: 35px;
      height: 35px;
      border-radius: 50%;
      flex-shrink: 0;
    }
    .message-content {
      max-width: 60%;
      padding: 10px 14px;
      background: #f5f8fc;
      border-radius: 0 12px 12px 12px;
      margin: 0 10px;
      word-break: break-all;
    }
    .message-meta {
      display: flex;
      align-items: center;
      gap: 8px;
      margin-left: 10px;
      font-size: 11px;
      color: #999;
      .message-time {
      }
      .message-status {
        color: #999;
        &.read {
          color: #6a9bd8;
        }
      }
    }
  }
}

.message-input-area {
  display: flex;
  padding: 15px 20px;
  border-top: 1px solid #e8edf3;
  .message-input {
    flex: 1;
    margin-right: 12px;
  }
}

.book-link {
  color: #409eff;
  text-decoration: underline;
  cursor: pointer;
  &:hover {
    color: #66b1ff;
  }
}

.book-tabs {
  display: flex;
  gap: 10px;
  margin-bottom: 15px;
  button {
    padding: 6px 20px;
    border-radius: 4px;
    border: 1px solid #dcdfe6;
    background: #fff;
    &.active {
      background: #409eff;
      color: #fff;
      border-color: #409eff;
    }
  }
}

.book-search {
  margin-bottom: 15px;
  .book-search-input {
    width: 100%;
  }
}

.empty-book-list {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px;
  color: #999;
  .empty-icon {
    margin-bottom: 12px;
  }
}

.book-list-scroll {
  max-height: 400px;
}

.book-list {
  .book-item {
    display: flex;
    align-items: center;
    padding: 12px;
    border-bottom: 1px solid #f5f8fc;
    cursor: pointer;
    &:hover {
      background: #f5f8fc;
    }
    .book-cover {
      width: 50px;
      height: 65px;
      border-radius: 4px;
      object-fit: cover;
    }
    .book-info {
      flex: 1;
      margin-left: 12px;
      .book-title {
        font-weight: 500;
        margin-bottom: 4px;
      }
      .book-author,
      .book-category {
        font-size: 12px;
        color: #999;
        margin-bottom: 2px;
      }
    }
  }
}

.empty-chat {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #999;
  .empty-icon {
    margin-bottom: 12px;
  }
}

.request-notification {
  position: fixed;
  bottom: 20px;
  right: 20px;
  background: #f56c6c;
  color: #fff;
  padding: 12px 20px;
  border-radius: 4px;
  display: flex;
  align-items: center;
  gap: 10px;
  z-index: 1000;
  el-button {
    background: rgba(255,255,255,0.2);
    border: none;
  }
}

.request-item {
  display: flex;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid #f5f8fc;
  &:last-child {
    border-bottom: none;
  }
  .request-avatar {
    width: 45px;
    height: 45px;
    border-radius: 50%;
  }
  .request-info {
    flex: 1;
    margin-left: 12px;
    .request-name {
      font-weight: 500;
    }
    .request-time {
      font-size: 12px;
      color: #999;
      margin-top: 4px;
    }
  }
  .request-actions {
    display: flex;
    gap: 8px;
  }
}
</style>