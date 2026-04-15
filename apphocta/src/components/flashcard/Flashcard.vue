<template>
  <div class="flashcard-container">
    <div v-if="loading" class="loading">Đang tải...</div>
    <div v-else-if="currentIndex >= words.length" class="completed">
      <h2>🎉 Hoàn thành! 🎉</h2>
      <button @click="loadWords">Học lại</button>
    </div>
    <div v-else>
      <div class="card" :class="{ flipped: isFlipped }" @click="flipCard">
        <div class="front">
          <h2>{{ currentWord.tu }}</h2>
          <p>{{ currentWord.phatAm }}</p>
        </div>
        <div class="back">
          <h3>{{ currentWord.nghia }}</h3>
          <p>{{ currentWord.viDu }}</p>
          <p class="meaning-ex">{{ currentWord.nghiaViDu }}</p>
        </div>
      </div>
      
      <div class="controls">
        <button @click="prevCard" :disabled="currentIndex === 0">◀ Trước</button>
        <span>{{ currentIndex + 1 }} / {{ words.length }}</span>
        <button @click="nextCard">Sau ▶</button>
      </div>
      
      <div class="actions">
        <button class="btn-dontknow" @click="handleDontKnow">❌ Chưa nhớ</button>
        <button class="btn-know" @click="handleKnow">✅ Đã nhớ</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'

const words = ref([])
const currentIndex = ref(0)
const isFlipped = ref(false)
const loading = ref(true)

const currentWord = computed(() => words.value[currentIndex.value] || {})

const API_URL = 'http://localhost:8080/api'

const loadWords = async () => {
  loading.value = true
  try {
    const response = await fetch(`${API_URL}/tu-vung/ngau-nhien`)
    const data = await response.json()
    words.value = data
    currentIndex.value = 0
    isFlipped.value = false
  } catch (error) {
    console.error('Lỗi tải từ vựng:', error)
  } finally {
    loading.value = false
  }
}

const flipCard = () => {
  isFlipped.value = !isFlipped.value
}

const nextCard = () => {
  isFlipped.value = false
  currentIndex.value++
}

const prevCard = () => {
  isFlipped.value = false
  currentIndex.value--
}

const handleKnow = async () => {
  const user = JSON.parse(localStorage.getItem('user'))
  if (user && currentWord.value.id) {
    await fetch(`${API_URL}/tien-trinh-hoc/tra-loi?nguoiDungId=${user.id}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        tuVungId: currentWord.value.id,
        dung: true
      })
    })
  }
  nextCard()
}

const handleDontKnow = async () => {
  const user = JSON.parse(localStorage.getItem('user'))
  if (user && currentWord.value.id) {
    await fetch(`${API_URL}/tien-trinh-hoc/tra-loi?nguoiDungId=${user.id}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        tuVungId: currentWord.value.id,
        dung: false
      })
    })
  }
  nextCard()
}

onMounted(() => {
  loadWords()
})
</script>

<style scoped>
.flashcard-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: calc(100vh - 100px);
  padding: 20px;
}

.card {
  width: 500px;
  height: 350px;
  background: white;
  border-radius: 20px;
  cursor: pointer;
  position: relative;
  transition: transform 0.6s;
  transform-style: preserve-3d;
  box-shadow: 0 10px 30px rgba(0,0,0,0.2);
}

.card.flipped {
  transform: rotateY(180deg);
}

.front, .back {
  position: absolute;
  width: 100%;
  height: 100%;
  backface-visibility: hidden;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-radius: 20px;
  padding: 20px;
  text-align: center;
}

.front {
  background: white;
}

.back {
  background: #4CAF50;
  color: white;
  transform: rotateY(180deg);
}

.back h3 {
  font-size: 28px;
  margin-bottom: 15px;
}

.controls {
  display: flex;
  gap: 30px;
  margin-top: 30px;
}

.controls button {
  padding: 10px 25px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 10px;
  cursor: pointer;
  font-size: 16px;
}

.controls button:disabled {
  background: #ccc;
  cursor: not-allowed;
}

.actions {
  display: flex;
  gap: 20px;
  margin-top: 30px;
}

.btn-know {
  background: #4CAF50;
  color: white;
  padding: 12px 40px;
  border: none;
  border-radius: 10px;
  cursor: pointer;
  font-size: 16px;
}

.btn-dontknow {
  background: #f44336;
  color: white;
  padding: 12px 40px;
  border: none;
  border-radius: 10px;
  cursor: pointer;
  font-size: 16px;
}
</style>