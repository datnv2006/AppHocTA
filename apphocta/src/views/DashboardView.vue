<template>
  <div class="dashboard">
    <nav class="navbar">
      <div class="logo">
        <h2>📚 Học Tiếng Anh</h2>
      </div>
      <div class="nav-menu">
        <router-link to="/dashboard">Trang chủ</router-link>
        <router-link to="/flashcard">Flashcard</router-link>
        <router-link to="/vocabulary">Từ vựng</router-link>
        <router-link to="/quiz">Bài tập</router-link>
      </div>
      <div class="user-info">
        <span>👋 {{ user?.hoTen }}</span>
        <button @click="logout" class="logout-btn">Đăng xuất</button>
      </div>
    </nav>

    <div class="container">
      <div class="hero">
        <h1>Chào mừng <span>{{ user?.hoTen }}</span>!</h1>
        <p>Học từ vựng mỗi ngày với phương pháp flashcard thông minh</p>
      </div>

      <div class="stats">
        <div class="stat-card">
          <h3>{{ totalWords }}</h3>
          <p>Từ đã học</p>
        </div>
        <div class="stat-card">
          <h3>{{ correctRate }}%</h3>
          <p>Tỷ lệ đúng</p>
        </div>
        <div class="stat-card">
          <h3>{{ user?.tongDiem || 0 }}</h3>
          <p>Tổng điểm</p>
        </div>
      </div>

      <div class="features">
        <div class="feature" @click="$router.push('/flashcard')">
          <div class="feature-icon">🃏</div>
          <h3>Flashcard</h3>
          <p>Học từ vựng bằng thẻ ghi nhớ</p>
        </div>
        <div class="feature" @click="$router.push('/vocabulary')">
          <div class="feature-icon">📖</div>
          <h3>Từ điển</h3>
          <p>Tra cứu và quản lý từ vựng</p>
        </div>
        <div class="feature" @click="$router.push('/quiz')">
          <div class="feature-icon">📝</div>
          <h3>Bài tập</h3>
          <p>Kiểm tra kiến thức với quiz</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const user = ref(null)
const totalWords = ref(0)
const correctRate = ref(0)

const API_URL = 'http://localhost:8080/api'

const loadUser = () => {
  const userStr = localStorage.getItem('user')
  if (!userStr) {
    router.push('/login')
    return
  }
  user.value = JSON.parse(userStr)
}

const loadStats = async () => {
  if (!user.value) return
  
  try {
    const wordsRes = await fetch(`${API_URL}/tien-trinh-hoc/thong-ke/nguoi-dung/${user.value.id}/so-tu-da-hoc`)
    totalWords.value = await wordsRes.json()
    
    const rateRes = await fetch(`${API_URL}/tien-trinh-hoc/thong-ke/nguoi-dung/${user.value.id}/ty-le-dung`)
    const rate = await rateRes.json()
    correctRate.value = Math.round(rate)
  } catch (error) {
    console.error('Lỗi tải thống kê:', error)
  }
}

const logout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}

onMounted(() => {
  loadUser()
  loadStats()
})
</script>

<style scoped>
.dashboard {
  min-height: 100vh;
  background: #f5f5f5;
}

.navbar {
  background: white;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
  padding: 15px 30px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  position: sticky;
  top: 0;
  z-index: 100;
}

.logo h2 {
  color: #667eea;
}

.nav-menu {
  display: flex;
  gap: 20px;
}

.nav-menu a {
  text-decoration: none;
  color: #333;
  padding: 8px 16px;
  border-radius: 8px;
  transition: all 0.3s;
}

.nav-menu a:hover, .nav-menu a.router-link-active {
  background: #667eea;
  color: white;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 15px;
}

.logout-btn {
  padding: 8px 20px;
  background: #f44336;
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
}

.logout-btn:hover {
  background: #d32f2f;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px;
}

.hero {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 60px;
  border-radius: 20px;
  text-align: center;
  margin-bottom: 40px;
}

.hero h1 {
  font-size: 36px;
  margin-bottom: 15px;
}

.hero h1 span {
  color: #FFD700;
}

.hero p {
  font-size: 18px;
  opacity: 0.9;
}

.stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 40px;
}

.stat-card {
  background: white;
  padding: 25px;
  border-radius: 15px;
  text-align: center;
  box-shadow: 0 5px 15px rgba(0,0,0,0.1);
  transition: transform 0.3s;
}

.stat-card:hover {
  transform: translateY(-5px);
}

.stat-card h3 {
  font-size: 36px;
  color: #667eea;
  margin-bottom: 10px;
}

.stat-card p {
  color: #666;
  font-size: 16px;
}

.features {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 30px;
}

.feature {
  background: white;
  padding: 30px;
  border-radius: 15px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
  box-shadow: 0 5px 15px rgba(0,0,0,0.1);
}

.feature:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(0,0,0,0.2);
}

.feature-icon {
  font-size: 48px;
  margin-bottom: 15px;
}

.feature h3 {
  color: #333;
  margin-bottom: 10px;
}

.feature p {
  color: #666;
}
</style>