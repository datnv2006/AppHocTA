<template>
  <div class="register-container">
    <div class="register-card">
      <div class="logo">
        <h1>📚 Học Tiếng Anh</h1>
        <p>Tạo tài khoản mới</p>
      </div>

      <div v-if="errorMessage" class="error-message">
        {{ errorMessage }}
      </div>

      <div v-if="successMessage" class="success-message">
        {{ successMessage }}
      </div>

      <form @submit.prevent="handleRegister">
        <div class="form-group">
          <label>👤 Họ và tên</label>
          <input 
            type="text" 
            v-model="fullname"
            placeholder="Nhập họ và tên"
            required
          />
        </div>

        <div class="form-group">
          <label>📧 Email</label>
          <input 
            type="email" 
            v-model="email"
            placeholder="Nhập email"
            required
          />
        </div>

        <div class="form-group">
          <label>🔒 Mật khẩu</label>
          <input 
            type="password" 
            v-model="password"
            placeholder="Nhập mật khẩu"
            required
          />
        </div>

        <div class="form-group">
          <label>🔒 Xác nhận mật khẩu</label>
          <input 
            type="password" 
            v-model="confirmPassword"
            placeholder="Nhập lại mật khẩu"
            required
          />
        </div>

        <button type="submit" class="btn-register" :disabled="loading">
          {{ loading ? 'Đang xử lý...' : 'Đăng ký' }}
        </button>
      </form>

      <div class="login-link">
        Đã có tài khoản? 
        <router-link to="/login">Đăng nhập</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const fullname = ref('')
const email = ref('')
const password = ref('')
const confirmPassword = ref('')
const errorMessage = ref('')
const successMessage = ref('')
const loading = ref(false)

const API_URL = 'http://localhost:8080/api'

const handleRegister = async () => {
  errorMessage.value = ''
  successMessage.value = ''

  // Kiểm tra mật khẩu
  if (password.value !== confirmPassword.value) {
    errorMessage.value = 'Mật khẩu xác nhận không khớp!'
    setTimeout(() => {
      errorMessage.value = ''
    }, 3000)
    return
  }

  loading.value = true

  try {
    const response = await fetch(`${API_URL}/nguoi-dung/dang-ky`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        email: email.value,
        matKhau: password.value,
        hoTen: fullname.value
      })
    })

    if (!response.ok) {
      const error = await response.text()
      throw new Error(error || 'Đăng ký thất bại!')
    }

    successMessage.value = 'Đăng ký thành công! Chuyển hướng đến trang đăng nhập...'
    
    setTimeout(() => {
      router.push('/login')
    }, 2000)
    
  } catch (error) {
    errorMessage.value = error.message
    setTimeout(() => {
      errorMessage.value = ''
    }, 3000)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.register-container {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 20px;
}

.register-card {
  background: white;
  border-radius: 20px;
  padding: 40px;
  width: 100%;
  max-width: 450px;
  box-shadow: 0 20px 40px rgba(0,0,0,0.1);
  animation: fadeIn 0.5s ease;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.logo {
  text-align: center;
  margin-bottom: 30px;
}

.logo h1 {
  font-size: 28px;
  color: #667eea;
}

.logo p {
  color: #666;
  margin-top: 5px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #333;
  font-weight: 500;
}

.form-group input {
  width: 100%;
  padding: 12px 15px;
  border: 2px solid #e0e0e0;
  border-radius: 10px;
  font-size: 16px;
  transition: all 0.3s;
}

.form-group input:focus {
  outline: none;
  border-color: #667eea;
}

.btn-register {
  width: 100%;
  padding: 12px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 10px;
  font-size: 16px;
  font-weight: bold;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-register:hover:not(:disabled) {
  background: #5a67d8;
  transform: translateY(-2px);
}

.btn-register:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.error-message {
  background: #fee;
  color: #c33;
  padding: 10px;
  border-radius: 8px;
  margin-bottom: 20px;
  text-align: center;
}

.success-message {
  background: #efe;
  color: #3c3;
  padding: 10px;
  border-radius: 8px;
  margin-bottom: 20px;
  text-align: center;
}

.login-link {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.login-link a {
  color: #667eea;
  text-decoration: none;
  font-weight: bold;
}

.login-link a:hover {
  text-decoration: underline;
}
</style>