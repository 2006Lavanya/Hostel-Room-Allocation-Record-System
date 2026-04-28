// ===== SHARED UTILITIES =====

// Auth guard
function getAdmin() {
    const a = sessionStorage.getItem('admin');
    if (!a) { window.location.href = '/login'; return null; }
    return JSON.parse(a);
}

function logout() {
    sessionStorage.removeItem('admin');
    window.location.href = '/login';
}

// Render sidebar
function renderSidebar(activePage) {
    const admin = getAdmin();
    if (!admin) return;

    const nav = [
        { href: '/dashboard',    icon: '📊', label: 'Dashboard' },
        { href: '/students',     icon: '👨‍🎓', label: 'Students' },
        { href: '/rooms',        icon: '🏠', label: 'Rooms' },
        { href: '/allocations',  icon: '🔑', label: 'Allocations' },
        { href: '/fees',         icon: '💰', label: 'Fee Management' },
        { href: '/waiting-list', icon: '⏳', label: 'Waiting List' },
        { href: '/reports',      icon: '📈', label: 'Reports' },
        { href: '/admins',       icon: '👤', label: 'Admin Management' },
    ];

    const navHtml = nav.map(n => `
        <a class="nav-item ${activePage === n.href ? 'active' : ''}" href="${n.href}">
            <span class="icon">${n.icon}</span> ${n.label}
        </a>
    `).join('');

    document.getElementById('sidebar').innerHTML = `
        <div class="sidebar-header">
            <div class="sidebar-logo">🏠</div>
            <h2>Hostel Management</h2>
            <p>System v1.0</p>
        </div>
        <div class="nav-section">
            <div class="nav-section-title">Navigation</div>
            ${navHtml}
        </div>
        <div class="sidebar-footer">
            <div class="admin-badge">
                <div class="admin-avatar">👤</div>
                <div>
                    <div style="font-weight:600;font-size:12px;">${admin.fullName}</div>
                    <div style="opacity:0.6;font-size:11px;">${admin.role}</div>
                </div>
            </div>
            <button onclick="logout()" style="width:100%;padding:8px;background:rgba(255,255,255,0.1);border:none;color:#fff;border-radius:6px;cursor:pointer;font-size:12px;">
                🚪 Logout
            </button>
        </div>
    `;
}

// Toast
function toast(message, type = 'success') {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        container.className = 'toast-container';
        document.body.appendChild(container);
    }
    const t = document.createElement('div');
    t.className = `toast ${type}`;
    t.textContent = message;
    container.appendChild(t);
    setTimeout(() => t.remove(), 3500);
}

// Modal helpers
function openModal(id)  { document.getElementById(id).classList.add('open'); }
function closeModal(id) { document.getElementById(id).classList.remove('open'); }

// API helpers
async function apiGet(url) {
    const res = await fetch(url);
    if (!res.ok) throw await res.json();
    return res.json();
}

async function apiPost(url, body) {
    const res = await fetch(url, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });
    if (!res.ok) throw await res.json();
    return res.json();
}

async function apiPut(url, body) {
    const res = await fetch(url, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });
    if (!res.ok) throw await res.json();
    return res.json();
}

async function apiDelete(url) {
    const res = await fetch(url, { method: 'DELETE' });
    if (!res.ok) throw await res.json();
    return res.json();
}

function fmt(n) { return Number(n || 0).toLocaleString('en-IN'); }
function fmtRs(n) { return '₹' + Number(n || 0).toLocaleString('en-IN', { minimumFractionDigits: 2 }); }
