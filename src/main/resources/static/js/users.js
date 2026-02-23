// users.js - Users page specific

const API = {
  users: '/api/users',
  bookings: '/api/bookings'
};

async function loadUsers() {
  try {
    const res = await fetch(API.users);
    if (!res.ok) return;
    const response = await res.json();
    const users = response.data || response;
    renderUsers(users);
  } catch (e) {
    console.error('Failed to load users', e);
  }
}

function renderUsers(users) {
  const tbody = document.getElementById('usersBody') || document.querySelector('tbody');
  if (!tbody) return;
  tbody.innerHTML = '';

  (Array.isArray(users) ? users : []).forEach((user, index) => {
    const row = document.createElement('tr');
    row.dataset.id = user.id;
    row.dataset.status = (user.status || 'Active').toLowerCase();
    const statusColor = user.status === 'Active' ? 'status-active' : 'status-inactive';
    row.innerHTML = `
      <td>${index + 1}</td>
      <td>${user.fullName || user.email || ''}</td>
      <td>${user.email || ''}</td>
      <td>${user.phone || '-'}</td>
      <td>${user.userType || 'Customer'}</td>
      <td>${user.totalBookings || 0}</td>
      <td>${user.completedBookings || 0}</td>
      <td>₹${Number(user.totalSpent || 0).toLocaleString()}</td>
      <td><span class="status ${statusColor}">${user.status || 'Active'}</span></td>
      <td>
        <button class="action-btn" onclick="viewUserDetails(${user.id})">View</button>
        <button class="action-btn" onclick="editUser(${user.id})">Edit</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function viewUserDetails(userId) {
  try {
    const res = await fetch(`${API.users}/${userId}`);
    if (!res.ok) return;
    const response = await res.json();
    const user = response.data;
    alert(`
User: ${user.fullName}
Email: ${user.email}
Phone: ${user.phone}
City: ${user.city}
Total Bookings: ${user.totalBookings}
Total Spent: ₹${Number(user.totalSpent || 0).toLocaleString()}
Status: ${user.status}
    `);
  } catch (e) {
    console.error('Failed to load user details', e);
  }
}

async function editUser(userId) {
  try {
    const res = await fetch(`${API.users}/${userId}`);
    if (!res.ok) return;
    const response = await res.json();
    const user = response.data;
    
    const fullName = prompt('Full Name:', user.fullName);
    if (fullName === null) return;
    
    const phone = prompt('Phone:', user.phone);
    if (phone === null) return;
    
    const updateRes = await fetch(`${API.users}/${userId}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ fullName, phone })
    });
    
    if (updateRes.ok) {
      alert('User updated successfully');
      loadUsers();
    }
  } catch (e) {
    console.error('Failed to update user', e);
  }
}

function initLogout() {
  const logoutBtn = document.getElementById('logoutBtn');
  if (logoutBtn) {
    logoutBtn.addEventListener('click', () => {
      localStorage.removeItem('authToken');
      window.location.href = '/login';
    });
  }
}

document.addEventListener('DOMContentLoaded', () => {
  loadUsers();
  initLogout();
});
