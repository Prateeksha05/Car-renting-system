// ===== Tab Switching =====
function switchTab(tabName) {
    document.querySelectorAll('.tab-btn').forEach(btn => btn.classList.remove('active'));
    document.querySelectorAll('.tab-content').forEach(tab => tab.classList.remove('active'));
    document.querySelector(`[data-tab="${tabName}"]`).classList.add('active');
    document.getElementById(tabName + '-tab').classList.add('active');
}

// ===== Booking Modal =====
let currentPrice = 0;
function openBookingModal(carId, carName, pricePerDay) {
    currentPrice = pricePerDay;
    document.getElementById('modal-car-name').textContent = carName;
    document.getElementById('booking-car-id').value       = carId;
    document.getElementById('booking-price').value        = pricePerDay;
    document.getElementById('booking-days').value         = '';
    document.getElementById('preview-days').textContent   = '-';
    document.getElementById('preview-price').textContent  = '₹' + pricePerDay.toLocaleString('en-IN');
    document.getElementById('preview-total').textContent  = '-';
    document.getElementById('booking-modal').classList.add('active');
    setTimeout(() => document.getElementById('booking-days').focus(), 100);
}

function closeBookingModal() {
    document.getElementById('booking-modal').classList.remove('active');
}

// ===== Live Bill Preview =====
function updateBillPreview() {
    const days  = parseInt(document.getElementById('booking-days').value) || 0;
    const total = days * currentPrice;
    document.getElementById('preview-days').textContent  = days > 0 ? days + ' day(s)' : '-';
    document.getElementById('preview-total').textContent = days > 0
        ? '₹' + total.toLocaleString('en-IN', { minimumFractionDigits: 2 }) : '-';
}

// ===== DOMContentLoaded =====
document.addEventListener('DOMContentLoaded', function () {
    // Close modal on overlay click
    const overlay = document.getElementById('booking-modal');
    if (overlay) {
        overlay.addEventListener('click', function (e) {
            if (e.target === overlay) closeBookingModal();
        });
    }

    // Auto-dismiss alerts
    document.querySelectorAll('.alert').forEach(alert => {
        setTimeout(() => {
            alert.style.opacity = '0';
            alert.style.transition = 'opacity 0.5s';
            setTimeout(() => alert.remove(), 500);
        }, 5000);
    });

    // URL params for login page
    const params = new URLSearchParams(window.location.search);
    if (params.get('registered') === 'true') showAlert('Registration successful! Please log in.', 'success');
    if (params.get('logout')     === 'true') showAlert('You have been logged out.', 'success');
    if (params.get('error'))                 showAlert(decodeURIComponent(params.get('error')), 'error');
});

// ===== Show Alert =====
function showAlert(message, type) {
    const container = document.getElementById('alert-container');
    if (!container) return;
    const alert = document.createElement('div');
    alert.className = `alert alert-${type}`;
    alert.textContent = message;
    container.appendChild(alert);
    setTimeout(() => {
        alert.style.opacity = '0';
        alert.style.transition = 'opacity 0.5s';
        setTimeout(() => alert.remove(), 500);
    }, 5000);
}

// ===== Print Bill =====
function printBill() { window.print(); }

// ===== Form Validation =====
function validateLoginForm() {
    const u = document.getElementById('login-username').value.trim();
    const p = document.getElementById('login-password').value;
    if (!u) { showAlert('Please enter your username.', 'error'); return false; }
    if (!p) { showAlert('Please enter your password.', 'error'); return false; }
    return true;
}

function validateRegisterForm() {
    const n = document.getElementById('reg-fullname').value.trim();
    const u = document.getElementById('reg-username').value.trim();
    const p = document.getElementById('reg-password').value;
    if (!n)          { showAlert('Please enter your full name.', 'error'); return false; }
    if (!u)          { showAlert('Please enter a username.', 'error'); return false; }
    if (p.length < 4){ showAlert('Password must be at least 4 characters.', 'error'); return false; }
    return true;
}

function validateBookingForm() {
    const days = parseInt(document.getElementById('booking-days').value);
    if (!days || days < 1) { showAlert('Please enter at least 1 day.', 'error'); return false; }
    if (days > 30)         { showAlert('Maximum rental period is 30 days.', 'error'); return false; }
    return true;
}
