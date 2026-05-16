<template>
  <div class="navbar-wrapper">
    <div class="navbar glass-panel">
      <div class="nav-container">
        <div class="logo" @click="$router.push('/')">
          <i class="el-icon-chat-dot-round logo-icon"></i>
          <span class="logo-text">言说</span>
        </div>
        


        <div class="nav-actions">
          <el-button type="primary" icon="el-icon-edit-outline" @click="goToPublish" class="write-btn">写文章</el-button>
          
          <div v-if="user" class="user-menu">
            <el-dropdown @command="handleCommand" trigger="click">
              <div class="user-trigger">
                <img :src="user.avatar" class="avatar-small">
                <i class="el-icon-arrow-down el-icon--right"></i>
              </div>
              <el-dropdown-menu slot="dropdown" class="custom-dropdown">
                <el-dropdown-item command="profile"><i class="el-icon-user"></i> 我的主页</el-dropdown-item>
               
                <el-dropdown-item divided command="logout"><i class="el-icon-switch-button"></i> 退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </el-dropdown>
          </div>
          <div v-else class="auth-btns">
            <el-button type="text" @click="$router.push('/login')">登录</el-button>
            <el-button type="primary" round plain size="medium" @click="$router.push({ path: '/login', query: { action: 'register' } })">注册</el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      user: JSON.parse(localStorage.getItem('user'))
    }
  },
  methods: {
    goToPublish() {
      if (!this.user) {
        if (this.$route.path !== '/login') {
            this.$router.push('/login')
        }
        return
      }
      if (this.$route.path !== '/publish') {
          this.$router.push('/publish')
      }
    },
    handleCommand(command) {
      if (command === 'logout') {
        localStorage.removeItem('user')
        window.location.reload()
      } else if (command === 'profile') {
        const targetPath = `/user/${this.user.id}`
        if (this.$route.path !== targetPath) {
            this.$router.push(targetPath)
        }
      }
    }
  }
}
</script>

<style scoped>
.navbar-wrapper {
  position: sticky;
  top: 0;
  left: 0;
  width: 100%;
  padding: 10px 20px;
  z-index: 1000;
  display: flex;
  justify-content: center;
  box-sizing: border-box;
  pointer-events: none; /* Let clicks pass through emptiness */
}

.navbar {
  width: 100%;
  max-width: 1200px;
  height: 64px;
  display: flex;
  align-items: center;
  padding: 0 24px;
  pointer-events: auto;
  border-radius: 16px; /* Floating pill look */
  margin-top: 10px;
}

.nav-container {
  width: 100%;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo {
  display: flex;
  align-items: center;
  cursor: pointer;
  font-size: 22px;
  font-weight: 800;
  color: #6c5ce7;
  letter-spacing: -0.5px;
}

.logo-icon {
  font-size: 26px;
  margin-right: 8px;
  background: linear-gradient(135deg, #6c5ce7, #a29bfe);
  -webkit-background-clip: text;
  background-clip: text;
  -webkit-text-fill-color: transparent;
}

.nav-links {
  display: flex;
  gap: 30px;
}

.nav-link {
  text-decoration: none;
  color: #636e72;
  font-size: 16px;
  font-weight: 500;
  display: flex;
  align-items: center;
  gap: 6px;
  transition: all 0.3s;
}

.nav-link:hover, .nav-link.active {
  color: #6c5ce7;
  transform: translateY(-2px);
}

.nav-actions {
  display: flex;
  align-items: center;
  gap: 20px;
}

.write-btn {
  border-radius: 20px;
}

.user-trigger {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 4px;
  border-radius: 20px;
  transition: background 0.3s;
}

.user-trigger:hover {
  background: rgba(0,0,0,0.05);
}

.avatar-small {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  border: 2px solid #fff;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.auth-btns {
  display: flex;
  gap: 10px;
}
</style>
