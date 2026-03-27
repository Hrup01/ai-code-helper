import axios from 'axios';

export const http = axios.create({
  baseURL: 'http://localhost:8080/api',
  timeout: 30000
});

export function buildChatSseUrl(memoryId, userMessage) {
  return http.getUri({
    url: '/ai/chat',
    params: {
      memoryId,
      userMessage
    }
  });
}
