<template>
  <div class="home-container">
    <el-row :gutter="30">
      <el-col :span="24">
        <!-- Feed Wrapper -->
        <div class="feed-wrapper">
          
          <!-- Feed Header with Tabs -->
          <div class="feed-header glass-card">
            <div class="feed-tabs">
              <div class="tab-item" :class="{ active: activeTab === 'discovery' }" @click="activeTab = 'discovery'">发现</div>
              <div class="tab-item" :class="{ active: activeTab === 'following' }" @click="activeTab = 'following'">关注</div>
            </div>
          </div>

          <!-- Article List -->
          <div class="article-list glass-card">
            <template v-if="activeTab === 'discovery'">
              <transition-group name="list" tag="div">
                <div v-for="article in articles" :key="article.id" class="article-item" @click="goToDetail(article.id)">
                  <div class="item-main">
                    <h3 class="item-title">{{ article.title }}</h3>
                    <p class="item-abstract" v-if="article.summary || article.content">
                      {{ article.summary || getTextSummary(article.content) }}
                    </p>
                    
                    <div class="item-meta">
                       <span class="meta-block author">
                         <img :src="article.authorAvatar || 'https://ui-avatars.com/api/?name=User'" class="avatar-xxs">
                         {{ article.authorName || '匿名' }}
                       </span>
                       <span class="divider">·</span>
                       <span class="meta-block">{{ article.views }} 阅读</span>
                       <span class="divider">·</span>
                       <span class="meta-block">{{ article.likes || 0 }} 赞</span>
                       <span class="divider">·</span>
                       <span class="meta-block">{{ formatTime(article.createdAt) }}</span>
                    </div>
                  </div>
                </div>
              </transition-group>
              
              <div v-if="articles && articles.length === 0" class="empty-state">
                <div class="empty-content">
                  <i class="el-icon-sunset"></i>
                  <p>这里空空如也，去写第一篇文章吧</p>
                  <el-button type="primary" round @click="$router.push('/publish')">立即创作</el-button>
                </div>
              </div>
            </template>

            <template v-else>
               <div class="empty-state">
                  <div class="empty-content">
                    <i class="el-icon-coffee-cup"></i>
                    <p>关注功能开发中...</p>
                    <p class="sub-text">去发现更多精彩内容吧</p>
                    <el-button type="text" @click="activeTab = 'discovery'">返回发现</el-button>
                  </div>
               </div>
            </template>
          </div>
        </div>
      </el-col>
      
    </el-row>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  data() {
    return {
      articles: [],
      activeTab: 'discovery',
      user: JSON.parse(localStorage.getItem('user'))
    }
  },
  async created() {
    try {
      const res = await axios.get('/api/articles')
      if (res.data.code === 200) {
        this.articles = res.data.data
      }
    } catch (e) {
      console.error(e)
    }
  },
  methods: {
    goToDetail(id) {
      this.$router.push('/article/' + id)
    },
    getTextSummary(html) {
      if (!html) return ''
      const tmp = document.createElement('DIV')
      tmp.innerHTML = html
      let text = tmp.textContent || tmp.innerText || ''
      return text.substring(0, 90) + '...'
    },
    formatTime(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return `${date.getMonth() + 1}月${date.getDate()}日`
    }
  }
}
</script>

<style scoped>
.home-container {
  max-width: 1080px;
  margin: 0 auto;
  padding-top: 10px;
}

.article-list {
  padding: 0 20px;
}

/* Feed Header */
.feed-header {
  padding: 15px 20px;
  margin-bottom: 15px;
  display: flex;
  align-items: center;
  border-radius: 12px;
}

.feed-tabs {
  display: flex;
  gap: 30px;
}

.tab-item {
  font-size: 16px;
  color: #646464;
  cursor: pointer;
  padding-bottom: 5px;
  transition: all 0.3s;
  font-weight: 500;
  position: relative;
}

.tab-item.active {
  color: #6c5ce7;
  font-weight: 700;
}

.tab-item.active::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 50%;
  transform: translateX(-50%);
  width: 20px;
  height: 3px;
  background: #6c5ce7;
  border-radius: 2px;
}

/* Article List Item - Jianshu/Medium Style */
.article-item {
  position: relative;
  display: flex;
  padding: 24px 0;
  border-bottom: 1px solid rgba(0,0,0,0.05); /* Minimal separator */
  margin-bottom: 0;
  background: transparent; /* Remove card bg for list items for cleaner look */
  transition: all 0.3s;
  cursor: pointer;
}

.article-item:hover .item-title {
  color: #6c5ce7;
  text-decoration: underline;
}

.item-main {
  flex: 1;
  padding-right: 20px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.item-title {
  margin: 0 0 10px 0;
  font-size: 18px;
  font-weight: 700;
  line-height: 1.5;
  color: #2d3436;
}

.item-abstract {
  margin: 0 0 12px 0;
  font-size: 14px;
  line-height: 24px;
  color: #999;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.item-meta {
  font-size: 12px;
  color: #b4b4b4;
  display: flex;
  align-items: center;
}

.meta-block {
  display: flex;
  align-items: center;
}

.meta-block.author {
  color: #333;
  margin-right: 2px;
}

.avatar-xxs {
  width: 20px;
  height: 20px;
  border-radius: 50%;
  margin-right: 5px;
  border: 1px solid #eee;
}

.divider {
  margin: 0 8px;
  color: #e0e0e0;
}

.item-img {
  width: 150px;
  height: 100px;
  border-radius: 8px;
  overflow: hidden;
  flex-shrink: 0;
}

.item-img img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s ease;
}

.item-img:hover img {
  transform: scale(1.05);
}

/* Empty State */
.empty-state {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  color: #999;
}

.empty-state i {
  font-size: 48px;
  margin-bottom: 15px;
  color: #dfe6e9;
}

.empty-state p {
  margin-bottom: 20px;
}

/* Sidebar */
.sidebar-card {
  margin-bottom: 20px;
  padding: 20px;
}

.promotion-card {
  background: linear-gradient(135deg, rgba(255,255,255,0.95), rgba(255,255,255,0.8));
}

.promo-text h3 {
  font-size: 16px;
  margin: 0 0 5px 0;
  color: #333;
}

.promo-text p {
  font-size: 13px;
  color: #777;
  margin: 0 0 15px 0;
}

.block-btn {
  width: 100%;
}

.card-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  font-size: 14px;
  color: #969696;
}

.refresh-link {
  color: #969696;
  font-size: 13px;
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: color 0.3s;
}

.refresh-link:hover {
  color: #333;
}

.author-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.author-row {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.avatar-sm {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  margin-right: 10px;
  border: 1px solid #eee;
}

.author-info {
  flex: 1;
}

.author-info .name {
  font-size: 14px;
  color: #333;
  margin-bottom: 2px;
}

.author-info .desc {
  font-size: 12px;
  color: #969696;
}

.follow-btn {
  font-size: 13px;
  color: #42c02e;
  cursor: pointer;
}

.sidebar-footer {
  font-size: 12px;
  color: #c8c8c8;
  line-height: 1.6;
}

.sidebar-footer a {
  color: #c8c8c8;
}

.sidebar-footer a:hover {
  color: #969696;
}
</style>
