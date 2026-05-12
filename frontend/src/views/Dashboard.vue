<template>
  <div class="min-h-screen bg-gray-50 flex flex-col">
    <!-- Navbar -->
    <nav class="bg-white shadow-sm z-10">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between h-16">
          <div class="flex items-center">
            <span class="text-2xl font-bold bg-clip-text text-transparent bg-gradient-to-r from-blue-600 to-indigo-600">
              📚 智慧图书
            </span>
          </div>
          <div class="flex items-center space-x-4">
            <span class="text-gray-600">欢迎, {{ username }}</span>
            <button @click="logout" class="text-sm text-red-500 hover:text-red-700 font-medium">
              退出登录
            </button>
          </div>
        </div>
      </div>
    </nav>

    <!-- Main Content -->
    <main class="flex-1 max-w-7xl mx-auto w-full px-4 sm:px-6 lg:px-8 py-8">
      
      <!-- Stats / Header -->
      <div class="flex flex-col md:flex-row md:items-center md:justify-between mb-8">
        <div>
            <h1 class="text-3xl font-bold text-gray-900">图书管理</h1>
            <p class="mt-1 text-gray-500">管理您的馆藏资源</p>
        </div>
        <div class="mt-4 md:mt-0 flex space-x-3">
            <div class="relative">
                <input 
                    v-model="searchQuery" 
                    @input="handleSearch"
                    type="text" 
                    placeholder="搜索书名或作者..." 
                    class="pl-10 pr-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 outline-none w-64 shadow-sm"
                >
                <span class="absolute left-3 top-2.5 text-gray-400">🔍</span>
            </div>
            <button 
                @click="openAddModal" 
                class="bg-indigo-600 hover:bg-indigo-700 text-white px-5 py-2 rounded-lg shadow-md transition transform hover:-translate-y-0.5"
            >
                + 新增图书
            </button>
        </div>
      </div>

      <!-- Content Area -->
      <div class="bg-white rounded-xl shadow-lg overflow-hidden border border-gray-100">
        <div class="min-w-full overflow-x-auto">
          <table class="min-w-full divide-y divide-gray-200">
            <thead class="bg-gray-50">
              <tr>
                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">ID</th>
                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">书名</th>
                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">作者</th>
                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">ISBN</th>
                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">出版日期</th>
                <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">操作</th>
              </tr>
            </thead>
            <tbody class="bg-white divide-y divide-gray-200">
              <tr v-if="loading" class="animate-pulse">
                <td colspan="6" class="px-6 py-4 text-center text-gray-400">加载中...</td>
              </tr>
              <tr v-else-if="books.length === 0">
                <td colspan="6" class="px-6 py-10 text-center text-gray-400">
                    <p class="text-lg">暂无数据</p>
                    <p class="text-sm">点击右上角添加新书</p>
                </td>
              </tr>
              <tr v-for="book in books" :key="book.id" class="hover:bg-gray-50 transition duration-150 ease-in-out">
                <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">#{{ book.id }}</td>
                <td class="px-6 py-4 whitespace-nowrap">
                  <div class="text-sm font-medium text-gray-900">{{ book.title }}</div>
                  <div class="text-xs text-gray-400 truncate max-w-xs">{{ book.description }}</div>
                </td>
                <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-600">
                    <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-blue-100 text-blue-800">
                        {{ book.author }}
                    </span>
                </td>
                <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500 font-mono">{{ book.isbn }}</td>
                <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{{ book.publishDate }}</td>
                <td class="px-6 py-4 whitespace-nowrap text-right text-sm font-medium">
                  <button @click="openEditModal(book)" class="text-indigo-600 hover:text-indigo-900 mr-4 transition">编辑</button>
                  <button @click="confirmDelete(book)" class="text-red-600 hover:text-red-900 transition">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </main>

    <!-- Modals -->
    <BookFormModal 
        :is-open="showFormModal" 
        :edit-data="currentBook" 
        @close="showFormModal = false" 
        @submit="handleFormSubmit" 
    />

    <DeleteModal 
        :is-open="showDeleteModal" 
        :book-title="bookToDelete?.title"
        @cancel="showDeleteModal = false"
        @confirm="handleDelete"
    />

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import BookFormModal from '../components/BookFormModal.vue'
import DeleteModal from '../components/DeleteModal.vue'

const router = useRouter()
const username = ref('Admin')
const books = ref([])
const loading = ref(true)
const searchQuery = ref('')

const showFormModal = ref(false)
const showDeleteModal = ref(false)
const currentBook = ref(null)
const bookToDelete = ref(null)

onMounted(() => {
  const userStr = localStorage.getItem('user')
  if (userStr) {
    const user = JSON.parse(userStr)
    username.value = user.username
  }
  fetchBooks()
})

const fetchBooks = async () => {
  loading.value = true
  try {
    const res = await axios.get('/api/books', {
        params: { search: searchQuery.value }
    })
    books.value = res.data
  } catch (err) {
    console.error('Failed to fetch books', err)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
    // Debounce could be added here
    fetchBooks()
}

const logout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}

// Modal Actions
const openAddModal = () => {
    currentBook.value = null
    showFormModal.value = true
}

const openEditModal = (book) => {
    currentBook.value = book
    showFormModal.value = true
}

const handleFormSubmit = async (formData) => {
    try {
        if (currentBook.value) {
            // Update
            await axios.post('/api/books', { ...formData, id: currentBook.value.id }) // Using POST for save as per generic repo, usually PUT but Controller uses POST for create/save
        } else {
            // Create
            await axios.post('/api/books', formData)
        }
        showFormModal.value = false
        fetchBooks()
    } catch (err) {
        console.error('Save failed', err)
        alert('操作失败: ' + err.message)
    }
}

const confirmDelete = (book) => {
    bookToDelete.value = book
    showDeleteModal.value = true
}

const handleDelete = async () => {
    if (!bookToDelete.value) return
    try {
        await axios.delete(`/api/books/${bookToDelete.value.id}`)
        showDeleteModal.value = false
        bookToDelete.value = null
        fetchBooks()
    } catch (err) {
        console.error('Delete failed', err)
        alert('删除失败')
    }
}
</script>
