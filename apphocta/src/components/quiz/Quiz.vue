<template>
  <div class="quiz-container">
    <div class="quiz-header">
      <h2>📝 Bài tập trắc nghiệm</h2>
      <p>Kiểm tra kiến thức của bạn</p>
    </div>

    <div v-if="loading" class="loading">Đang tải câu hỏi...</div>
    <div v-else-if="error" class="error">
      <p>{{ error }}</p>
      <button @click="loadQuestions">Thử lại</button>
    </div>
    <div v-else-if="currentQuestion && !isFinished" class="quiz-content">
      <div class="progress">
        Câu {{ currentIndex + 1 }} / {{ questions.length }}
      </div>
      
      <div class="question">
        <h3>{{ currentQuestion.noiDung }}</h3>
      </div>
      
      <div class="options">
        <div 
          v-for="(option, key) in options" 
          :key="key"
          class="option"
          :class="{ selected: selectedAnswer === key }"
          @click="selectAnswer(key)"
        >
          <span class="option-letter">{{ key }}</span>
          <span class="option-text">{{ option }}</span>
        </div>
      </div>
      
      <div class="quiz-actions">
        <button @click="nextQuestion" :disabled="!selectedAnswer">
          {{ currentIndex === questions.length - 1 ? 'Nộp bài' : 'Câu tiếp theo' }}
        </button>
      </div>
    </div>
    
    <div v-else-if="isFinished" class="result">
      <h2>🎉 Kết quả của bạn 🎉</h2>
      <div class="score">
        <div class="score-number">{{ score }} / {{ questions.length }}</div>
        <div class="score-percent">{{ Math.round(score / questions.length * 100) }}%</div>
      </div>
      <div class="total-points">
        <h3>🏆 Tổng điểm nhận được: {{ totalPointsEarned }} điểm</h3>
      </div>
      <button @click="resetQuiz" class="btn-restart">Làm lại</button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'

const questions = ref([])
const currentIndex = ref(0)
const selectedAnswer = ref(null)
const userAnswers = ref([])
const loading = ref(true)
const isFinished = ref(false)
const error = ref('')
const totalPointsEarned = ref(0)

const API_URL = 'http://localhost:8080/api'

// Lấy thông tin user
const user = JSON.parse(localStorage.getItem('user'))
console.log('User hiện tại:', user)

const currentQuestion = computed(() => questions.value[currentIndex.value])

const options = computed(() => {
  if (!currentQuestion.value) return {}
  return {
    'A': currentQuestion.value.luaChonA,
    'B': currentQuestion.value.luaChonB,
    'C': currentQuestion.value.luaChonC,
    'D': currentQuestion.value.luaChonD
  }
})

const score = computed(() => {
  return userAnswers.value.filter(a => a.isCorrect === true).length
})

const loadQuestions = async () => {
  loading.value = true
  error.value = ''
  try {
    const response = await fetch(`${API_URL}/cau-hoi/ngau-nhien?soLuong=6`)
    
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`)
    }
    
    const data = await response.json()
    console.log('Dữ liệu câu hỏi:', data)
    
    if (data && data.length > 0) {
      questions.value = data
    } else {
      error.value = 'Không có câu hỏi nào!'
    }
  } catch (err) {
    console.error('Lỗi:', err)
    error.value = 'Không thể tải câu hỏi: ' + err.message
  } finally {
    loading.value = false
  }
}

const selectAnswer = (key) => {
  selectedAnswer.value = key
}

const nextQuestion = async () => {
  if (!selectedAnswer.value) return
  
  const question = currentQuestion.value
  const selectedKey = selectedAnswer.value
  const correctKey = question.dapAnDung
  
  const isCorrect = (selectedKey === correctKey)
  
  console.log('===== KIỂM TRA =====')
  console.log('Câu hỏi:', question.noiDung)
  console.log('Đáp án chọn:', selectedKey)
  console.log('Đáp án đúng:', correctKey)
  console.log('Kết quả:', isCorrect ? 'ĐÚNG' : 'SAI')
  
  // Lưu kết quả
  userAnswers.value.push({
    questionId: question.id,
    questionText: question.noiDung,
    selectedAnswer: selectedKey,
    correctAnswer: correctKey,
    isCorrect: isCorrect
  })
  
  // Nộp bài lên server và nhận điểm
  if (user && user.id) {
    try {
      const response = await fetch(`${API_URL}/ket-qua/nop-bai?nguoiDungId=${user.id}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          cauHoiId: question.id,
          dapAnChon: selectedKey
        })
      })
      
      const result = await response.json()
      console.log('Kết quả từ server:', result)
      
      // Cộng điểm nếu đúng
      if (isCorrect) {
        totalPointsEarned.value += 10
        console.log('Đã cộng 10 điểm! Tổng điểm hiện tại:', totalPointsEarned.value)
      }
      
      // Cập nhật lại thông tin user trong localStorage
      const userInfoResponse = await fetch(`${API_URL}/nguoi-dung/detail?id=${user.id}`)
      const updatedUser = await userInfoResponse.json()
      localStorage.setItem('user', JSON.stringify(updatedUser))
      
    } catch (err) {
      console.error('Lỗi nộp bài:', err)
    }
  } else {
    console.error('Không tìm thấy user!')
  }
  
  // Chuyển câu tiếp theo
  if (currentIndex.value < questions.value.length - 1) {
    currentIndex.value++
    selectedAnswer.value = null
  } else {
    console.log('Hoàn thành! Điểm nhận được:', totalPointsEarned.value)
    isFinished.value = true
  }
}

const resetQuiz = () => {
  currentIndex.value = 0
  selectedAnswer.value = null
  userAnswers.value = []
  totalPointsEarned.value = 0
  isFinished.value = false
  loadQuestions()
}

onMounted(() => {
  loadQuestions()
})
</script>

<style scoped>
.quiz-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 30px 20px;
  min-height: calc(100vh - 100px);
}

.quiz-header {
  text-align: center;
  margin-bottom: 30px;
}

.quiz-header h2 {
  color: #333;
  margin-bottom: 10px;
}

.quiz-header p {
  color: #666;
}

.loading, .error {
  text-align: center;
  padding: 50px;
  color: #666;
}

.error {
  color: #f44336;
}

.error button {
  margin-top: 15px;
  padding: 8px 20px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
}

.quiz-content {
  background: white;
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 5px 15px rgba(0,0,0,0.1);
}

.progress {
  background: #e0e0e0;
  border-radius: 10px;
  padding: 8px 15px;
  margin-bottom: 20px;
  text-align: center;
  font-weight: bold;
  color: #667eea;
}

.question {
  margin-bottom: 30px;
}

.question h3 {
  font-size: 20px;
  color: #333;
  line-height: 1.5;
}

.options {
  display: flex;
  flex-direction: column;
  gap: 15px;
  margin-bottom: 30px;
}

.option {
  display: flex;
  align-items: center;
  padding: 15px;
  border: 2px solid #e0e0e0;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s;
}

.option:hover {
  border-color: #667eea;
  background: #f0f0ff;
}

.option.selected {
  border-color: #4CAF50;
  background: #e8f5e9;
}

.option-letter {
  width: 35px;
  height: 35px;
  background: #667eea;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  margin-right: 15px;
}

.option.selected .option-letter {
  background: #4CAF50;
}

.option-text {
  font-size: 16px;
  color: #333;
}

.quiz-actions {
  display: flex;
  justify-content: flex-end;
}

.quiz-actions button {
  padding: 12px 30px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 10px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s;
}

.quiz-actions button:hover:not(:disabled) {
  background: #5a67d8;
  transform: translateY(-2px);
}

.quiz-actions button:disabled {
  background: #ccc;
  cursor: not-allowed;
}

.result {
  background: white;
  border-radius: 20px;
  padding: 40px;
  text-align: center;
  box-shadow: 0 5px 15px rgba(0,0,0,0.1);
}

.result h2 {
  color: #333;
  margin-bottom: 30px;
}

.score {
  margin-bottom: 20px;
}

.score-number {
  font-size: 48px;
  font-weight: bold;
  color: #667eea;
  margin-bottom: 10px;
}

.score-percent {
  font-size: 24px;
  color: #4CAF50;
}

.total-points {
  margin-top: 20px;
  padding: 15px;
  background: #e8f5e9;
  border-radius: 10px;
}

.total-points h3 {
  color: #4CAF50;
}

.btn-restart {
  padding: 12px 30px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 10px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s;
  margin-top: 20px;
}

.btn-restart:hover {
  background: #5a67d8;
  transform: translateY(-2px);
}
</style>