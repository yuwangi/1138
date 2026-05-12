<template>
  <div class="flex h-screen w-full">
    <!-- Left Side: Image/Branding -->
    <div class="hidden md:flex w-1/2 bg-gradient-to-br from-blue-500 to-indigo-600 items-center justify-center text-white p-10">
      <div class="max-w-md text-center">
        <h1 class="text-4xl font-bold mb-6">智慧图书管理系统</h1>
        <p class="text-lg opacity-90">高效、便捷、现代化的图书资源管理平台</p>
      </div>
    </div>

    <!-- Right Side: Login Form -->
    <div class="flex-1 flex items-center justify-center p-8 bg-white">
      <div class="w-full max-w-md">
        <h2 class="text-3xl font-bold text-gray-800 mb-8 text-center">欢迎登录</h2>
        
        <form @submit.prevent="handleLogin" class="space-y-6">
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-1">用户名</label>
            <input 
              v-model="username"
              type="text" 
              class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition"
              placeholder="请输入用户名"
              required
            />
          </div>

          <div>
            <label class="block text-sm font-medium text-gray-700 mb-1">密码</label>
            <input 
              v-model="password"
              type="password" 
              class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition"
              placeholder="请输入密码"
              required
            />
          </div>

          <div v-if="error" class="text-red-500 text-sm text-center">
            {{ error }}
          </div>

          <button 
            type="submit" 
            class="w-full bg-indigo-600 hover:bg-indigo-700 text-white font-semibold py-2.5 rounded-lg transition duration-200 transform hover:scale-[1.01]"
            :disabled="loading"
          >
            <span v-if="loading">登录中...</span>
            <span v-else>立即登录</span>
          </button>
        </form>

        <div class="mt-8 text-center">
            <div class="text-sm text-gray-500 bg-gray-100 py-2 rounded">
                <p>默认账号: <span class="font-mono font-bold text-gray-700">admin</span></p>
                <p>默认密码: <span class="font-mono font-bold text-gray-700">123456</span></p>
            </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()
const username = ref('')
const password = ref('')
const error = ref('')
const loading = ref(false)

const handleLogin = async () => {
  loading.value = true
  error.value = ''
  
  try {
    // In production, use environment variable for API URL
    const response = await axios.post('/api/auth/login', {
      username: username.value,
      password: password.value
    })
    
    if (response.data.user) {
      localStorage.setItem('user', JSON.stringify(response.data.user))
      router.push('/')
    }
  } catch (err) {
    console.error(err)
    error.value = '登录失败，请检查账号密码'
  } finally {
    loading.value = false
  }
}
</script>
