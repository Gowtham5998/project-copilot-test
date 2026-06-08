<template>
  <div class="app-container">
    <LoginPage v-if="!isLoggedIn" @login="handleLogin" />
    <Dashboard v-else @logout="handleLogout" :user="currentUser" />
  </div>
</template>

<script>
import LoginPage from './components/LoginPage.vue'
import Dashboard from './components/Dashboard.vue'

export default {
  name: 'App',
  components: {
    LoginPage,
    Dashboard
  },
  data() {
    return {
      isLoggedIn: false,
      currentUser: null
    }
  },
  mounted() {
    const savedUser = localStorage.getItem('user')
    if (savedUser) {
      this.currentUser = JSON.parse(savedUser)
      this.isLoggedIn = true
    }
  },
  methods: {
    handleLogin(userData) {
      this.currentUser = userData
      this.isLoggedIn = true
      localStorage.setItem('user', JSON.stringify(userData))
    },
    handleLogout() {
      this.isLoggedIn = false
      this.currentUser = null
      localStorage.removeItem('user')
    }
  }
}
</script>

<style scoped>
.app-container {
  width: 100%;
}
</style>
