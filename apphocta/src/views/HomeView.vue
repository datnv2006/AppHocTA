<template>
  <div class="home">
    <div class="hero">
      <h1>📚 Học Tiếng Anh</h1>
      <p>Phương pháp học từ vựng thông minh với Flashcard</p>
      <div class="buttons">
        <router-link to="/login" class="btn btn-login">Đăng nhập</router-link>
        <router-link to="/register" class="btn btn-register">Đăng ký</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped>
.home {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.hero {
  text-align: center;
  color: white;
  padding: 40px;
}

.hero h1 {
  font-size: 48px;
  margin-bottom: 20px;
}

.hero p {
  font-size: 20px;
  margin-bottom: 40px;
  opacity: 0.9;
}

.buttons {
  display: flex;
  gap: 20px;
  justify-content: center;
}

.btn {
  padding: 12px 30px;
  font-size: 16px;
  border: none;
  border-radius: 50px;
  cursor: pointer;
  text-decoration: none;
  transition: all 0.3s;
}

.btn-login {
  background: white;
  color: #667eea;
}

.btn-login:hover {
  transform: translateY(-3px);
  box-shadow: 0 10px 20px rgba(0,0,0,0.2);
}

.btn-register {
  background: transparent;
  color: white;
  border: 2px solid white;
}

.btn-register:hover {
  background: white;
  color: #667eea;
  transform: translateY(-3px);
}
</style>