<template>
  <div class="dashboard-container">
    <div class="dashboard-box">
      <div class="header">
        <h1>Welcome, {{ user.email }}!</h1>
        <button @click="handleLogout" class="logout-btn">Logout</button>
      </div>

      <div class="content">
        <p>You have successfully logged in.</p>
        <p>Your token: {{ maskToken(user.token) }}</p>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Dashboard',
  props: {
    user: {
      type: Object,
      required: true
    }
  },
  methods: {
    handleLogout() {
      this.$emit('logout')
    },
    maskToken(token) {
      if (!token) return ''
      return token.substring(0, 10) + '...' + token.substring(token.length - 10)
    }
  }
}
</script>

<style scoped>
.dashboard-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 20px;
}

.dashboard-box {
  background: white;
  border-radius: 8px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
  padding: 40px;
  width: 100%;
  max-width: 500px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  border-bottom: 2px solid #f0f0f0;
  padding-bottom: 20px;
}

.header h1 {
  color: #333;
  font-size: 24px;
}

.logout-btn {
  padding: 10px 20px;
  background: #e74c3c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-weight: 600;
  transition: background 0.3s;
}

.logout-btn:hover {
  background: #c0392b;
}

.content {
  color: #555;
  line-height: 1.8;
}

.content p {
  margin: 10px 0;
}
</style>
