<template>
  <div class="page">
    <header class="header">
      <h1>Ai编程小助手</h1>
      <p>会话ID：{{ memoryId }}</p>
    </header>

    <main ref="messageContainerRef" class="message-container">
      <div
        v-for="item in messages"
        :key="item.id"
        class="message-row"
        :class="item.role === 'user' ? 'is-user' : 'is-ai'"
      >
        <div class="message-bubble">{{ item.content }}</div>
      </div>
    </main>

    <footer class="input-area">
      <textarea
        v-model="inputValue"
        placeholder="输入你的编程学习或面试问题..."
        :disabled="sending"
        @keydown.enter.exact.prevent="handleSend"
      />
      <button type="button" :disabled="sending || !canSend" @click="handleSend">
        {{ sending ? '回答中...' : '发送' }}
      </button>
    </footer>
  </div>
</template>

<script setup>
import { computed, nextTick, onBeforeUnmount, onMounted, ref } from 'vue';
import { buildChatSseUrl } from './api/http';

const memoryId = ref(0);
const inputValue = ref('');
const sending = ref(false);
const messages = ref([]);
const messageContainerRef = ref(null);
let eventSource = null;

const canSend = computed(() => inputValue.value.trim().length > 0);

function createMemoryId() {
  const seed = Date.now() + Math.floor(Math.random() * 10000);
  return seed % 2147483647;
}

function scrollToBottom() {
  nextTick(() => {
    const container = messageContainerRef.value;
    if (!container) {
      return;
    }
    container.scrollTop = container.scrollHeight;
  });
}

function closeSse() {
  if (eventSource) {
    eventSource.close();
    eventSource = null;
  }
}

function handleSend() {
  if (!canSend.value || sending.value) {
    return;
  }

  const userMessage = inputValue.value.trim();
  inputValue.value = '';
  sending.value = true;

  messages.value.push({
    id: `user-${Date.now()}`,
    role: 'user',
    content: userMessage
  });

  const aiMessageId = `ai-${Date.now()}`;
  messages.value.push({
    id: aiMessageId,
    role: 'ai',
    content: ''
  });
  scrollToBottom();

  closeSse();
  eventSource = new EventSource(buildChatSseUrl(memoryId.value, userMessage));

  eventSource.onmessage = (event) => {
    const messageIndex = messages.value.findIndex((item) => item.id === aiMessageId);
    if (messageIndex === -1) {
      return;
    }
    messages.value[messageIndex].content += event.data;
    scrollToBottom();
  };

  eventSource.onerror = () => {
    sending.value = false;
    const messageIndex = messages.value.findIndex((item) => item.id === aiMessageId);
    if (messageIndex !== -1 && !messages.value[messageIndex].content) {
      messages.value[messageIndex].content = '抱歉，服务暂时不可用，请稍后重试。';
    }
    closeSse();
    scrollToBottom();
  };
}

onMounted(() => {
  memoryId.value = createMemoryId();
  messages.value.push({
    id: `ai-welcome-${Date.now()}`,
    role: 'ai',
    content: '你好，我是 Ai编程小助手。你可以问我编程学习路线、项目实践或求职面试相关问题。'
  });
});

onBeforeUnmount(() => {
  closeSse();
});
</script>
