<template>
  <div v-if="isOpen" class="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50 backdrop-filter backdrop-blur-sm">
    <div class="bg-white rounded-xl shadow-2xl w-full max-w-lg p-8 transform transition-all scale-100">
      <h3 class="text-2xl font-bold text-gray-900 mb-6">{{ isEdit ? '编辑书籍' : '添加新书' }}</h3>
      
      <form @submit.prevent="handleSubmit" class="space-y-5">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">书名</label>
          <input v-model="form.title" type="text" required class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 outline-none" placeholder="请输入书名" />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">作者</label>
          <input v-model="form.author" type="text" required class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 outline-none" placeholder="请输入作者" />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">ISBN</label>
          <input v-model="form.isbn" type="text" required class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 outline-none" placeholder="请输入ISBN" />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">出版日期</label>
          <input v-model="form.publishDate" type="date" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 outline-none" />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-1">简介</label>
          <textarea v-model="form.description" rows="3" class="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 outline-none" placeholder="请输入简介"></textarea>
        </div>

        <div class="flex justify-end space-x-3 mt-8">
          <button type="button" @click="$emit('close')" class="px-5 py-2.5 bg-gray-100 hover:bg-gray-200 text-gray-700 rounded-lg transition font-medium">
            取消
          </button>
          <button type="submit" class="px-5 py-2.5 bg-indigo-600 hover:bg-indigo-700 text-white rounded-lg transition shadow-lg font-medium">
            {{ isEdit ? '保存修改' : '立即添加' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  isOpen: Boolean,
  editData: Object
})

const emit = defineEmits(['close', 'submit'])

const isEdit = ref(false)
const form = ref({
  title: '',
  author: '',
  isbn: '',
  publishDate: '',
  description: ''
})

watch(() => props.isOpen, (newVal) => {
  if (newVal) {
    if (props.editData) {
      isEdit.value = true
      form.value = { ...props.editData }
    } else {
      isEdit.value = false
      form.value = { title: '', author: '', isbn: '', publishDate: '', description: '' }
    }
  }
})

const handleSubmit = () => {
  emit('submit', form.value)
}
</script>
