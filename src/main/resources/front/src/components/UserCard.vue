<!-- 用户信息卡片组件 -->
<template>
  <el-dialog
      :visible.sync="visible"
      :title="''"
      :width="'360px'"
      :show-header="false"
      :close-on-click-modal="true"
      class="user-card-modal"
  >
    <div class="user-card" v-if="userInfo">
      <!-- 头像区域 -->
      <div class="avatar-section">
        <img
            :src="userInfo.touxiang ? baseUrl + userInfo.touxiang : require('@/assets/touxiang.png')"
            class="avatar"
        />
        <div class="online-dot" :class="{ online: isOnline }"></div>
      </div>

      <!-- 用户信息 -->
      <div class="info-section">
        <div class="username">{{ userInfo.yonghuxingming }}</div>
        <div class="account">@{{ userInfo.yonghuzhanghao }}</div>
        <div class="signature" v-if="userInfo.bianhao">{{ userInfo.bianhao }}</div>

        <!-- 等级和经验 -->
        <div class="level-section">
          <span class="level-badge">Lv.{{ userInfo.dengji || 1 }}</span>
          <span class="exp-info">{{ userInfo.jingyan || 0 }}/{{ getNextLevelExp(userInfo.dengji || 1) }}</span>
        </div>

        <!-- 经验进度条 -->
        <div class="exp-bar">
          <div class="exp-progress" :style="{ width: getExpPercent() + '%' }"></div>
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script>
export default {
  name: 'UserCard',
  props: {
    visible: {
      type: Boolean,
      default: false
    },
    userId: {
      type: [Number, String],
      default: null
    }
  },
  data() {
    return {
      baseUrl: '',
      userInfo: null,
      isOnline: false
    }
  },
  watch: {
    visible(val) {
      if (val && this.userId) {
        this.loadUserInfo();
        this.checkOnlineStatus();
      }
    },
    userId(val) {
      if (val && this.visible) {
        this.loadUserInfo();
        this.checkOnlineStatus();
      }
    }
  },
  mounted() {
    this.baseUrl = this.$config.baseUrl;
  },
  methods: {
    loadUserInfo() {
      if (!this.userId) return;
      this.$http.get('yonghu/detail/' + this.userId).then(res => {
        if (res.data.code == 0) {
          this.userInfo = res.data.data;
        }
      }).catch(() => {
        this.userInfo = null;
      });
    },
    checkOnlineStatus() {
      this.$http.get('friend/online').then(res => {
        if (res.data.code == 0) {
          const onlineIds = res.data.data;
          this.isOnline = onlineIds.includes(String(this.userId));
        }
      });
    },
    getNextLevelExp(level) {
      // 简单的经验公式：每级需要 120 经验
      return level * 120;
    },
    getExpPercent() {
      if (!this.userInfo) return 0;
      const currentExp = this.userInfo.jingyan || 0;
      const nextExp = this.getNextLevelExp(this.userInfo.dengji || 1);
      return Math.min(100, (currentExp / nextExp) * 100);
    }
  }
}
</script>

<style scoped>
.user-card-modal {
  .el-dialog__body {
    padding: 0;
    background: transparent;
  }
}

.user-card {
  background: linear-gradient(135deg, #ffffff 0%, #f8fafc 100%);
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.12);
}

.avatar-section {
  position: relative;
  display: flex;
  justify-content: center;
  margin-bottom: 20px;

  .avatar {
    width: 100px;
    height: 100px;
    border-radius: 50%;
    object-fit: cover;
    border: 4px solid #fff;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  }

  .online-dot {
    position: absolute;
    bottom: 4px;
    right: 50%;
    transform: translateX(38px);
    width: 14px;
    height: 14px;
    background: #ccc;
    border-radius: 50%;
    border: 3px solid #fff;

    &.online {
      background: #67c23a;
    }
  }
}

.info-section {
  text-align: center;

  .username {
    font-size: 22px;
    font-weight: 600;
    color: #333;
    margin-bottom: 6px;
  }

  .account {
    font-size: 14px;
    color: #999;
    margin-bottom: 10px;
  }

  .signature {
    font-size: 14px;
    color: #666;
    line-height: 1.6;
    margin-bottom: 16px;
    padding: 0 10px;
  }
}

.level-section {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  margin-bottom: 12px;

  .level-badge {
    padding: 4px 12px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: #fff;
    font-size: 13px;
    font-weight: 600;
    border-radius: 12px;
  }

  .exp-info {
    font-size: 13px;
    color: #999;
  }
}

.exp-bar {
  height: 6px;
  background: #e8edf3;
  border-radius: 3px;
  overflow: hidden;

  .exp-progress {
    height: 100%;
    background: linear-gradient(90deg, #667eea 0%, #764ba2 100%);
    border-radius: 3px;
    transition: width 0.3s ease;
  }
}
</style>