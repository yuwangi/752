<template>
  <div class="publish-container glass-card">
    <h2>写文章</h2>
    <el-form :model="form" ref="form">
      <el-form-item>
        <el-input v-model="form.title" placeholder="请输入标题" class="title-input"></el-input>
      </el-form-item>
      
      <el-form-item label="文章分类" class="category-select">
        <el-radio-group v-model="form.category" size="medium">
          <el-radio-button v-for="type in categoryOptions" :key="type" :label="type"></el-radio-button>
        </el-radio-group>
      </el-form-item>
      <el-form-item>
        <el-input type="textarea" :rows="15" v-model="form.content" placeholder="请输入正文 (支持 HTML/Markdown)"></el-input>
      </el-form-item>
      <el-form-item>
        <el-input v-model="form.summary" placeholder="摘要 (选填)"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="publish">发布文章</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  data() {
    return {
      form: {
        title: '',
        category: '简书',
        content: '',
        summary: '',
        authorId: null
      },
      categoryOptions: ['简书', '知乎', '小红书', '新浪微博', '百度贴吧']
    }
  },
  async created() {
    const id = this.$route.query.id
    if (id) {
      try {
        const res = await axios.get('/api/articles/' + id)
        if (res.data.code === 200) {
          this.form = res.data.data
        }
      } catch (e) {
        this.$message.error('加载文章失败')
      }
    }
  },
  methods: {
    async publish() {
      const user = JSON.parse(localStorage.getItem('user'))
      // Only set authorId if new article or not present. For update, authorId is usually kept or checked by backend.
      if (!this.form.authorId) {
         this.form.authorId = user.id
      }
      
      if (!this.form.title || !this.form.content) {
        this.$message.warning('标题和内容不能为空')
        return
      }
      
      try {
        let res
        if (this.form.id) {
          res = await axios.put('/api/articles', this.form)
        } else {
          res = await axios.post('/api/articles', this.form)
        }
        
        if (res.data.code === 200) {
          this.$message.success(this.form.id ? '更新成功' : '发布成功')
          this.$router.push('/user/' + user.id)
        } else {
          this.$message.error(res.data.message)
        }
      } catch (e) {
        this.$message.error('操作失败')
      }
    }
  }
}
</script>

<style scoped>
.publish-container {
  padding: 40px;
  max-width: 900px;
  margin: 0 auto;
}

.title-input {
  width: 100%;
}
.title-input >>> .el-input__inner {
  font-size: 24px;
  font-weight: bold;
  height: 50px;
}
</style>
