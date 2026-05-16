<template>
  <div class="detail-container glass-card" v-if="article">
    <h1 class="title">{{ article.title }}</h1>
    
    <div class="category-tag mb-4" v-if="article.category">
      <el-tag size="small" effect="plain">{{ article.category }}</el-tag>
    </div>
    
    <div class="author-info">
      <img :src="article.authorAvatar" class="avatar">
      <div class="info">
        <span class="name">{{ article.authorName }}</span>
        <span class="meta">
          {{ new Date(article.createdAt).toLocaleString() }} · 阅读 {{ article.views }}
        </span>
      </div>
      
      <!-- Edit/Delete Actions -->
      <div class="actions" v-if="canEdit">
        <el-button type="text" icon="el-icon-edit" @click="editArticle">编辑</el-button>
        <el-button type="text" icon="el-icon-delete" class="delete-btn" @click="handleDelete">删除</el-button>
      </div>
    </div>

    <div class="content" v-html="article.content"></div>

    <!-- Interaction Section (Likes) -->
    <div class="interaction-section">
      <el-button 
        type="primary" 
        icon="el-icon-magic-stick" 
        @click="handleLike" 
        :disabled="liked"
        plain
        class="like-btn"
      >
        {{ liked ? '已赞' : '点赞' }} {{ article.likes || 0 }}
      </el-button>
    </div>

    <el-divider></el-divider>

    <!-- Comment Section -->
    <div class="comment-section">
      <h3>评论 ({{ comments.length }})</h3>
      
      <div class="comment-input" v-if="user">
        <el-input
          type="textarea"
          :rows="3"
          placeholder="写下你的评论..."
          v-model="newComment"
          maxlength="500"
          show-word-limit
        >
        </el-input>
        <div class="comment-actions">
          <el-button type="primary" size="small" @click="submitComment" :disabled="!newComment.trim()">发表评论</el-button>
        </div>
      </div>
      <div class="comment-guest" v-else>
        <p>请 <router-link to="/login">登录</router-link> 后发表评论</p>
      </div>

      <div class="comment-list">
        <div class="comment-item" v-for="comment in comments" :key="comment.id">
          <img :src="comment.userAvatar" class="comment-avatar">
          <div class="comment-content">
            <div class="comment-meta">
              <span class="comment-author">{{ comment.userName }}</span>
              <span class="comment-time">{{ new Date(comment.createdAt).toLocaleString() }}</span>
            </div>
            <div class="comment-text">{{ comment.content }}</div>
          </div>
        </div>
        <div v-if="comments.length === 0" class="no-comments">
          暂无评论，快来抢沙发吧！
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
      article: null,
      user: JSON.parse(localStorage.getItem('user')),
      liked: false,
      comments: [],
      newComment: ''
    }
  },
  computed: {
    canEdit() {
      // Use loose equality to handle string/number ID differences
      return this.user && this.article && this.user.id == this.article.authorId
    }
  },
  async created() {
    const id = this.$route.params.id
    try {
      const res = await axios.get('/api/articles/' + id)
      if (res.data.code === 200) {
        this.article = res.data.data
      }
      this.fetchComments()
    } catch (e) {
      this.$message.error('加载失败')
    }
  },
  methods: {
    editArticle() {
      this.$router.push({ path: '/publish', query: { id: this.article.id } })
    },
    async handleDelete() {
      try {
        await this.$confirm('确定要删除这篇文章吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const res = await axios.delete('/api/articles/' + this.article.id)
        if (res.data.code === 200) {
          this.$message.success('删除成功')
          this.$router.push('/')
        } else {
          this.$message.error(res.data.message)
        }
      } catch (e) {
        if (e !== 'cancel') {
          this.$message.error('删除失败')
        }
      }
    },
    async handleLike() {
      if (!this.user) {
        this.$message.warning('请先登录')
        this.$router.push('/login')
        return
      }
      if (this.liked) return
      
      try {
        const res = await axios.post('/api/articles/' + this.article.id + '/like')
        if (res.data.code === 200) {
          this.article.likes = (this.article.likes || 0) + 1
          this.liked = true
          this.$message.success('点赞成功')
        }
      } catch (e) {
        this.$message.error('点赞失败')
      }
    },
    async fetchComments() {
      try {
        const res = await axios.get('/api/comments/article/' + this.$route.params.id)
        if (res.data.code === 200) {
          this.comments = res.data.data
        }
      } catch (e) {
        console.error('Failed to load comments', e)
      }
    },
    async submitComment() {
      if (!this.newComment.trim()) return
      
      try {
        const commentData = {
          articleId: this.article.id,
          userId: this.user.id,
          content: this.newComment.trim()
        }
        const res = await axios.post('/api/comments', commentData)
        if (res.data.code === 200) {
          this.$message.success('评论成功')
          this.newComment = ''
          this.fetchComments()
        } else {
          this.$message.error(res.data.message)
        }
      } catch (e) {
        this.$message.error('评论失败')
      }
    }
  }
}
</script>

<style scoped>
.detail-container {
  padding: 40px;
  max-width: 800px;
  margin: 0 auto;
}

.title {
  font-size: 32px;
  font-weight: 700;
  margin-bottom: 20px;
}

.author-info {
  display: flex;
  align-items: center;
  margin-bottom: 40px;
}

.avatar {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  margin-right: 15px;
}

.info {
  display: flex;
  flex-direction: column;
}

.name {
  font-weight: 700;
  font-size: 16px;
}

.meta {
  color: #999;
  font-size: 13px;
}

.content {
  line-height: 1.8;
  font-size: 16px;
  color: #333;
}

.actions {
  margin-left: auto;
}

.delete-btn {
  color: #f56c6c;
}
.delete-btn:hover {
  color: #ff4d4f;
}

.category-tag {
  margin-bottom: 20px;
}

/* Interaction Section */
.interaction-section {
  margin-top: 40px;
  text-align: center;
}

.like-btn {
  font-size: 16px;
  padding: 12px 30px;
  border-radius: 30px;
  transition: all 0.3s ease;
}

.like-btn:not(.is-disabled):hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.3);
}

/* Comment Section */
.comment-section {
  margin-top: 40px;
}

.comment-section h3 {
  font-size: 18px;
  margin-bottom: 20px;
  color: #333;
}

.comment-input {
  margin-bottom: 30px;
}

.comment-actions {
  margin-top: 10px;
  text-align: right;
}

.comment-guest {
  padding: 20px;
  text-align: center;
  background: rgba(255, 255, 255, 0.5);
  border-radius: 8px;
  margin-bottom: 30px;
  color: #666;
}

.comment-guest a {
  color: #409EFF;
  text-decoration: none;
  font-weight: 500;
}

.comment-guest a:hover {
  text-decoration: underline;
}

.comment-list {
  margin-top: 20px;
}

.comment-item {
  display: flex;
  padding: 20px 0;
  border-bottom: 1px solid rgba(0, 0, 0, 0.05);
}

.comment-item:last-child {
  border-bottom: none;
}

.comment-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  margin-right: 15px;
}

.comment-content {
  flex: 1;
}

.comment-meta {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
}

.comment-author {
  font-weight: 600;
  font-size: 14px;
  color: #333;
}

.comment-time {
  font-size: 12px;
  color: #999;
}

.comment-text {
  font-size: 15px;
  color: #444;
  line-height: 1.6;
}

.no-comments {
  text-align: center;
  padding: 40px 0;
  color: #999;
  font-size: 14px;
}
</style>
