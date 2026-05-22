import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    host: true, // listen on 0.0.0.0 so http://127.0.0.1:5173 works (not only IPv6 ::1)
    port: 5173,
    proxy: {
      // API Gateway (Eureka-routed services). Use http://localhost:8080 when not using the proxy (e.g. VITE_API_BASE_URL).
      '/user': { target: 'http://localhost:8080', changeOrigin: true },
      '/doctor': { target: 'http://localhost:8080', changeOrigin: true },
      '/appointment': { target: 'http://localhost:8080', changeOrigin: true },
      '/records': { target: 'http://localhost:8080', changeOrigin: true },
    },
  },
})
