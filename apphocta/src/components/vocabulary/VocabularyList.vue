<template>
  <div class="vocabulary-container">
    <div class="header">
      <h2>📖 Danh sách từ vựng</h2>
      <div class="search-bar">
        <input 
          type="text" 
          v-model="keyword" 
          @input="searchVocabulary"
          placeholder="🔍 Tìm kiếm từ vựng..."
        />
      </div>
    </div>
    
    <div v-if="loading" class="loading">Đang tải...</div>
    
    <table v-else class="vocabulary-table">
      <thead>
        <tr>
          <th>Từ</th>
          <th>Phát âm</th>
          <th>Nghĩa</th>
          <th>Chủ đề</th>
          <th>Độ khó</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in vocabularies" :key="item.id">
          <td><strong>{{ item.tu }}</strong></td>
          <td class="pronunciation">{{ item.phatAm }}</td>
          <td>{{ item.nghia }}</td>
          <td>{{ item.tenChuDe }}</td>
          <td>
            <span :class="['badge', item.doKho.toLowerCase()]">
              {{ item.doKho }}
            </span>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const vocabularies = ref([])
const loading = ref(true)
const keyword = ref('')

const API_URL = 'http://localhost:8080/api'

const loadVocabularies = async () => {
  loading.value = true
  try {
    const response = await fetch(`${API_URL}/tu-vung/tat-ca`)
    const data = await response.json()
    vocabularies.value = data
  } catch (error) {
    console.error('Lỗi tải từ vựng:', error)
  } finally {
    loading.value = false
  }
}

const searchVocabulary = async () => {
  if (keyword.value.trim() === '') {
    loadVocabularies()
  } else {
    try {
      const response = await fetch(`${API_URL}/tu-vung/tim-kiem?tuKhoa=${keyword.value}`)
      const data = await response.json()
      vocabularies.value = data
    } catch (error) {
      console.error('Lỗi tìm kiếm:', error)
    }
  }
}

onMounted(() => {
  loadVocabularies()
})
</script>

<style scoped>
.vocabulary-container {
  padding: 20px;
  background: white;
  margin: 20px;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
  min-height: calc(100vh - 100px);
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  flex-wrap: wrap;
  gap: 15px;
}

.header h2 {
  color: #333;
}

.search-bar {
  flex: 1;
  max-width: 400px;
}

.search-bar input {
  width: 100%;
  padding: 10px 15px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 16px;
}

.vocabulary-table {
  width: 100%;
  border-collapse: collapse;
}

.vocabulary-table th,
.vocabulary-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #ddd;
}

.vocabulary-table th {
  background: #667eea;
  color: white;
}

.vocabulary-table tr:hover {
  background: #f5f5f5;
}

.pronunciation {
  color: #666;
  font-style: italic;
}

.badge {
  padding: 4px 10px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: bold;
}

.badge.easy {
  background: #4CAF50;
  color: white;
}

.badge.medium {
  background: #FF9800;
  color: white;
}

.badge.hard {
  background: #f44336;
  color: white;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #666;
}
</style>