const API_BASE = '/api/orders';

async function fetchOrders() {
    try {
        const response = await fetch(API_BASE);
        const orders = await response.json();
        renderOrders(orders);
    } catch (error) {
        console.error('Error fetching orders:', error);
    }
}

async function createOrder() {
    const customerName = document.getElementById('customerName').value;
    if (!customerName) return showMessage('Please enter a customer name', 'error');

    try {
        const response = await fetch(API_BASE, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ customerName })
        });
        if (response.ok) {
            document.getElementById('customerName').value = '';
            showMessage('Order created successfully', 'success');
            fetchOrders();
        }
    } catch (error) {
        showMessage('Error creating order', 'error');
    }
}

async function updateStatus(id, action) {
    try {
        const response = await fetch(`${API_BASE}/${id}/${action}`, { method: 'POST' });
        if (response.ok) {
            showMessage(`Order ${action}ed successfully`, 'success');
            fetchOrders();
        } else {
            const errorText = await response.text();
            showMessage(errorText, 'error');
        }
    } catch (error) {
        showMessage('Operation failed', 'error');
    }
}

function renderOrders(orders) {
    const list = document.getElementById('ordersList');
    list.innerHTML = orders.length === 0 ? '<p>No orders found.</p>' : '';
    
    orders.forEach(order => {
        const div = document.createElement('div');
        div.className = 'order-card';
        div.innerHTML = `
            <div class="order-info">
                <strong>${order.customerName}</strong> <br>
                <small style="color: #64748b">${order.id}</small> <br>
                <span class="status-badge status-${order.status}">${order.status}</span>
            </div>
            <div class="actions">
                <button class="btn-action btn-pay" onclick="updateStatus('${order.id}', 'pay')">Pay</button>
                <button class="btn-action btn-ship" onclick="updateStatus('${order.id}', 'ship')">Ship</button>
                <button class="btn-action btn-deliver" onclick="updateStatus('${order.id}', 'deliver')">Deliver</button>
            </div>
        `;
        list.appendChild(div);
    });
}

function showMessage(text, type) {
    const msgDiv = document.getElementById('message');
    msgDiv.textContent = text;
    msgDiv.className = type === 'error' ? 'msg-error' : 'msg-success';
    msgDiv.style.display = 'block';
    setTimeout(() => { msgDiv.style.display = 'none'; }, 4000);
}

// Initial load
fetchOrders();
