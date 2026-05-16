import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue2'

export default defineConfig({
  plugins: [vue()],
  server: {
    host: '0.0.0.0',
    port: 3752,
    proxy: {
      '/api': {
        target: 'http://backend:8752', // Docker service name
        changeOrigin: true
        // rewrite: (path) => path.replace(/^\/api/, '') // Keep /api prefix as backend expects it
      }
    }
  }
})
