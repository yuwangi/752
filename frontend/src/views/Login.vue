<template>
  <div class="login-wrapper">
    <!-- Left Side: Visual Brilliance -->
    <div class="login-visual">
       <div class="visual-text">
         <h1>言说</h1>
         <p>探索思想的边界，<br>记录灵感的火花。</p>
       </div>
    </div>
    
    <!-- Right Side: Clean Form -->
    <div class="login-panel">
      <div class="form-container">
        <div class="brand-mobile">言说</div>
        <div class="headers">
          <h2>{{ activeTab === 'login' ? '欢迎回来' : '创建账号' }}</h2>
          <p>{{ activeTab === 'login' ? '登录以继续您的创作之旅' : '加入我们，开始分享您的故事' }}</p>
        </div>

        <el-form :model="activeTab === 'login' ? loginForm : registerForm" class="auth-form" @submit.native.prevent>
           <template v-if="activeTab === 'login'">
            <div class="input-group">
              <label>账号 / 用户名</label>
              <el-input v-model="loginForm.username" placeholder="请输入用户名" class="clean-input"></el-input>
            </div>
            <div class="input-group">
              <label>密码</label>
              <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" show-password class="clean-input"></el-input>
            </div>
            
          

            <el-button type="primary" class="submit-btn" :loading="loading" @click="handleLogin">登录</el-button>
          </template>

          <template v-else>
            <div class="input-group">
              <label>用户名</label>
              <el-input v-model="registerForm.username" placeholder="设置唯一的用户名" class="clean-input"></el-input>
            </div>
            <div class="input-group">
              <label>昵称</label>
              <el-input v-model="registerForm.nickname" placeholder="大家怎么称呼您" class="clean-input"></el-input>
            </div>
            <div class="input-group">
              <label>设置密码</label>
              <el-input v-model="registerForm.password" type="password" placeholder="6位以上字符" show-password class="clean-input"></el-input>
            </div>
            
            <el-button type="primary" class="submit-btn" :loading="loading" @click="handleRegister">立即注册</el-button>
          </template>
        </el-form>

        <div class="switch-mode">
          {{ activeTab === 'login' ? '还没有账号？' : '已有账号？' }}
          <span @click="toggleTab">{{ activeTab === 'login' ? '免费注册' : '直接登录' }}</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  data() {
    return {
      activeTab: 'login',
      loading: false,
      loginForm: {
        username: '',
        password: ''
      },
      registerForm: {
        username: '',
        nickname: '',
        password: ''
      }
    }
  },
  created() {
    this.handleRouteAction()
  },
  watch: {
    '$route.query.action'(val) {
      this.handleRouteAction()
    }
  },
  methods: {
    handleRouteAction() {
      if (this.$route.query.action === 'register') {
        this.activeTab = 'register'
      } else {
        this.activeTab = 'login'
      }
    },
    toggleTab() {
      this.activeTab = this.activeTab === 'login' ? 'register' : 'login'
      this.loginForm = { username: '', password: '' }
      this.registerForm = { username: '', nickname: '', password: '' }
    },
    async handleLogin() {
      if (!this.loginForm.username || !this.loginForm.password) {
        this.$message.warning('请输入用户名和密码')
        return
      }
      this.loading = true
      try {
        const res = await axios.post('/api/auth/login', this.loginForm)
        if (res.data.code === 200) {
          localStorage.setItem('user', JSON.stringify(res.data.data))
          this.$message.success('登录成功，欢迎回来')
          // Slight delay for UX
          setTimeout(() => {
             window.location.href = '/'
          }, 500)
        } else {
          this.$message.error(res.data.message || '登录失败')
        }
      } catch (e) {
        console.error(e)
        // Check if response exists to show better error
        const msg = e.response?.data?.message || '服务器连接异常，请稍后重试'
        this.$message.error(msg)
      } finally {
        this.loading = false
      }
    },
    async handleRegister() {
      if (!this.registerForm.username || !this.registerForm.password) {
        this.$message.warning('请填写完整注册信息')
        return
      }
      this.loading = true
      try {
        const res = await axios.post('/api/auth/register', this.registerForm)
        if (res.data.code === 200) {
          this.$message.success('注册成功，请登录')
          this.activeTab = 'login'
          this.loginForm.username = this.registerForm.username
        } else {
          this.$message.error(res.data.message || '注册失败')
        }
      } catch (e) {
        this.$message.error('注册失败，请稍后重试')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.login-wrapper {
  display: flex;
  height: 100vh;
  width: 100vw;
  background: #fff;
  box-sizing: border-box;
}

.login-visual {
  flex: 1;
  background: url('https://images.unsplash.com/photo-1614850523459-c2f4c699c52e?q=80&w=2070&auto=format&fit=crop') center/cover no-repeat;
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
}

.login-visual::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0,0,0,0.3); /* Subtle overlay */
  backdrop-filter: blur(2px);
}

.visual-text {
  position: relative;
  z-index: 2;
  text-align: center;
  border: 1px solid rgba(255,255,255,0.3);
  padding: 40px 60px;
  background: rgba(255,255,255,0.1);
  backdrop-filter: blur(10px);
  border-radius: 20px;
}

.visual-text h1 {
  font-size: 64px;
  font-weight: 700;
  letter-spacing: 10px;
  margin: 0 0 20px 0;
}

.visual-text p {
  font-size: 24px;
  font-weight: 300;
  line-height: 1.5;
  margin: 0;
  letter-spacing: 2px;
}

.login-panel {
  width: 500px; /* Fixed width for form area */
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fff;
  padding: 40px;
  box-shadow: -10px 0 30px rgba(0,0,0,0.05); /* Slight shadow to separate */
  z-index: 10;
}

.form-container {
  width: 100%;
  max-width: 360px;
}

.brand-mobile {
  display: none;
  font-size: 32px;
  font-weight: bold;
  color: #6c5ce7;
  margin-bottom: 40px;
}

.headers {
  margin-bottom: 40px;
}

.headers h2 {
  font-size: 32px;
  font-weight: 700;
  color: #2d3436;
  margin: 0 0 10px 0;
}

.headers p {
  color: #636e72;
  font-size: 16px;
}

.input-group {
  margin-bottom: 24px;
}

.input-group label {
  display: block;
  font-size: 14px;
  font-weight: 600;
  color: #2d3436;
  margin-bottom: 8px;
}

.clean-input >>> .el-input__inner {
  height: 48px;
  border-radius: 8px;
  background: #f7f9fc;
  border: 1px solid #eef2f5;
  font-size: 16px;
  color: #333;
  transition: all 0.3s;
  padding: 0 15px;
}

.clean-input >>> .el-input__inner:focus {
  background: #fff;
  border-color: #6c5ce7;
  box-shadow: 0 0 0 3px rgba(108, 92, 231, 0.1);
}

.actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  font-size: 14px;
}

.forgot-link {
  color: #6c5ce7;
  cursor: pointer;
}

.submit-btn {
  width: 100%;
  height: 50px;
  font-size: 18px;
  border-radius: 12px;
  background: #6c5ce7;
  border: none;
  box-shadow: 0 6px 20px rgba(108, 92, 231, 0.3);
  transition: all 0.3s;
}

.submit-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(108, 92, 231, 0.4);
}

.switch-mode {
  text-align: center;
  margin-top: 30px;
  color: #636e72;
  font-size: 14px;
}

.switch-mode span {
  color: #6c5ce7;
  font-weight: 600;
  cursor: pointer;
  margin-left: 5px;
}

@media (max-width: 900px) {
  .login-visual {
    display: none;
  }
  .login-panel {
    width: 100%;
  }
  .brand-mobile {
    display: block;
  }
}
</style>
