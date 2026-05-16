<template>
  <div class="user-container glass-card" v-if="user">
    <div class="header">
      <img :src="user.avatar" class="avatar-large">
      <div class="info">
        <h3>{{ user.nickname }}</h3>
        <p>{{ user.bio }}</p>
      </div>
    </div>
    
    <el-divider></el-divider>
    
    <el-tabs value="articles">
      <el-tab-pane label="我的文章" name="articles">
        <div class="article-list-user" v-if="articles.length > 0">
           <div v-for="article in articles" :key="article.id" class="article-item">
              <div @click="goToDetail(article.id)">
                <h4>{{ article.title }}</h4>
                <p class="meta">{{ formatTime(article.createdAt) }} · {{ article.views }} 阅读 · {{ article.likes || 0 }} 赞</p>
              </div>
              <div class="actions" v-if="isOwner">
                <el-button type="text" size="small" @click.stop="editArticle(article)">编辑</el-button>
                <el-button type="text" size="small" class="delete-btn" @click.stop="deleteArticle(article)">删除</el-button>
              </div>
           </div>
        </div>
        <div class="empty-state" v-else>
          <i class="el-icon-document"></i>
          <p>暂无文章</p>
        </div>
      </el-tab-pane>
      
    </el-tabs>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  data() {
    return {
      user: null,
      articles: []
    }
  },
  computed: {
    isOwner() {
      const currentUser = JSON.parse(localStorage.getItem('user'))
      return currentUser && this.user && currentUser.id === this.user.id
    }
  },
  async created() {
    const id = this.$route.params.id
    try {
      const [userRes, articlesRes] = await Promise.all([
        axios.get('/api/users/' + id),
        axios.get('/api/articles/user/' + id)
      ])
      
      if (userRes.data.code === 200) {
        this.user = userRes.data.data
      }
      if (articlesRes.data.code === 200) {
        this.articles = articlesRes.data.data
      }
    } catch (e) {
      this.$message.error('加载失败')
    }
  },
  methods: {
    goToDetail(id) {
      this.$router.push('/article/' + id)
    },
    formatTime(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return `${date.getFullYear()}-${date.getMonth() + 1}-${date.getDate()}`
    },
    editArticle(article) {
      this.$router.push({ path: '/publish', query: { id: article.id } })
    },
    async deleteArticle(article) {
      try {
        await this.$confirm('确定要删除这篇文章吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        const res = await axios.delete('/api/articles/' + article.id)
        if (res.data.code === 200) {
          this.$message.success('删除成功')
          this.articles = this.articles.filter(a => a.id !== article.id)
        }
      } catch (e) {
        if (e !== 'cancel') {
           this.$message.error('删除失败')
        }
      }
    }
  }
}
</script>

<style scoped>
.user-container {
  padding: 40px;
  max-width: 800px;
  margin: 0 auto;
}

.header {
  display: flex;
  align-items: center;
}

.avatar-large {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  margin-right: 20px;
}

.info {
  flex: 1;
}

.info h3 {
  margin: 0 0 10px 0;
  font-size: 24px;
}

.info p {
  color: #666;
  margin: 0;
}

.empty-state {
  text-align: center;
  padding: 40px;
  color: #999;
}

.empty-state i {
  font-size: 48px;
  margin-bottom: 10px;
}

.article-list-user {
  margin-top: 20px;
}

.article-item {
  padding: 20px 0;
  border-bottom: 1px solid #eee;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.article-item > div:first-child {
  flex: 1;
  cursor: pointer;
}

.actions {
  margin-left: 20px;
}

.delete-btn {
  color: #f56c6c;
}

.article-item h4 {
  margin: 0 0 10px;
  font-size: 18px;
  color: #333;
}

.article-item .meta {
  font-size: 12px;
  color: #999;
  margin: 0;
}
</style>
