<template>
  <div style="padding:24px; font-family:system-ui,sans-serif; max-width:760px; margin:0 auto;">
    <h1 style="font-size:24px; margin-bottom:20px;">User Management — Experiment 2</h1>

    <div style="border:1px solid #ddd; border-radius:8px; padding:16px; margin-bottom:20px; background:#fafafa;">
      <h3 style="margin:0 0 12px;">Add User</h3>
      <div style="display:flex; gap:8px; flex-wrap:wrap;">
        <input v-model="form.username" placeholder="username" style="padding:8px; border:1px solid #ccc; border-radius:4px;" />
        <input v-model="form.password" placeholder="password" style="padding:8px; border:1px solid #ccc; border-radius:4px;" />
        <input v-model="form.email" placeholder="email" style="padding:8px; border:1px solid #ccc; border-radius:4px;" />
        <button @click="createUser" style="padding:8px 16px; border:none; border-radius:4px; background:#2563eb; color:#fff; cursor:pointer;">Create</button>
      </div>
    </div>

    <button @click="loadUsers" style="padding:8px 16px; margin-bottom:12px; cursor:pointer;">Refresh List</button>

    <table v-if="users.length" style="width:100%; border-collapse:collapse;">
      <thead>
        <tr style="background:#f1f5f9; text-align:left;">
          <th style="padding:8px; border:1px solid #ddd;">ID</th>
          <th style="padding:8px; border:1px solid #ddd;">Username</th>
          <th style="padding:8px; border:1px solid #ddd;">Email</th>
          <th style="padding:8px; border:1px solid #ddd;">Action</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="u in users" :key="u.id">
          <td style="padding:8px; border:1px solid #ddd;">{{ u.id }}</td>
          <td style="padding:8px; border:1px solid #ddd;">{{ u.username }}</td>
          <td style="padding:8px; border:1px solid #ddd;">{{ u.email }}</td>
          <td style="padding:8px; border:1px solid #ddd;">
            <button @click="deleteUser(u.id)" style="padding:4px 10px; border:none; border-radius:4px; background:#dc2626; color:#fff; cursor:pointer;">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>
    <p v-else style="color:#666;">No users yet.</p>

    <p v-if="error" style="color:red; margin-top:12px;">Error: {{ error }}</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const API = 'http://localhost:8080/api/users'
const users = ref([])
const error = ref('')
const form = ref({ username: '', password: '', email: '' })

async function loadUsers() {
  try {
    error.value = ''
    const res = await axios.get(API)
    users.value = res.data
  } catch (e) {
    error.value = e.message
  }
}

async function createUser() {
  try {
    error.value = ''
    await axios.post(API, form.value)
    form.value = { username: '', password: '', email: '' }
    await loadUsers()
  } catch (e) {
    error.value = e.message
  }
}

async function deleteUser(id) {
  try {
    error.value = ''
    await axios.delete(`${API}/${id}`)
    await loadUsers()
  } catch (e) {
    error.value = e.message
  }
}

onMounted(loadUsers)
</script>