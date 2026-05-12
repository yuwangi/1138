<template>
  <div v-if="isOpen" class="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50 backdrop-filter backdrop-blur-sm">
    <div class="bg-white rounded-lg shadow-xl w-full max-w-sm p-6 transform transition-all scale-100">
      <h3 class="text-lg font-bold text-gray-900 mb-2">确认删除?</h3>
      <p class="text-gray-600 mb-6">您确定要删除书籍 <span class="font-bold text-indigo-600">"{{ bookTitle }}"</span> 吗？此操作无法撤销。</p>
      
      <div class="flex justify-end space-x-3">
        <button 
          @click="$emit('cancel')" 
          class="px-4 py-2 bg-gray-100 hover:bg-gray-200 text-gray-800 rounded-md transition"
        >
          取消
        </button>
        <button 
          @click="$emit('confirm')" 
          class="px-4 py-2 bg-red-600 hover:bg-red-700 text-white rounded-md transition shadow-md"
        >
          确认删除
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps({
  isOpen: Boolean,
  bookTitle: String
})

defineEmits(['cancel', 'confirm'])
</script>
