let currentUser = null;

// Page load hote hi products dikhao (bina login ke public)
window.onload = function () {
    loadProducts();
};

// Helper: Protected APIs (Cart/Order) ke liye Authorization header banane ka function
function getAuthHeaders() {
    const token = localStorage.getItem("token");
    return {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + token
    };
}

// ---------------- AUTH ----------------
async function register() {
    const user = {
        name: document.getElementById("reg-name").value,
        email: document.getElementById("reg-email").value,
        password: document.getElementById("reg-password").value,
        address: document.getElementById("reg-address").value
    };

    const res = await fetch("/api/users/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });

    if (res.ok) {
        alert("Registration successful! Please login now to get your token.");
    } else {
        alert("Registration failed. Check email/fields.");
    }
}

async function login() {
    const credentials = {
        email: document.getElementById("login-email").value,
        password: document.getElementById("login-password").value
    };

    const res = await fetch("/api/users/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(credentials)
    });

    if (res.ok) {
        // Backend ab { token, user } return karta hai
        const data = await res.json();
        localStorage.setItem("token", data.token);
        setLoggedInUser(data.user);
    } else {
        alert("Invalid email or password!");
    }
}

async function logout() {
    await fetch("/api/users/logout", {
        method: "POST",
        headers: getAuthHeaders()
    });
    localStorage.removeItem("token");
    currentUser = null;
    document.getElementById("welcome-text").innerText = "Not logged in";
    document.getElementById("logout-btn").classList.add("hidden");
    document.getElementById("auth-section").classList.remove("hidden");
    document.getElementById("cart-section").classList.add("hidden");
    document.getElementById("order-section").classList.add("hidden");
}

function setLoggedInUser(user) {
    currentUser = user;
    document.getElementById("welcome-text").innerText = `Welcome, ${user.name}`;
    document.getElementById("logout-btn").classList.remove("hidden");
    document.getElementById("auth-section").classList.add("hidden");
    document.getElementById("cart-section").classList.remove("hidden");
    document.getElementById("order-section").classList.remove("hidden");
    loadCart();
    loadOrders();
}

// ---------------- PRODUCTS (Public — bina token ke) ----------------
async function loadProducts() {
    const res = await fetch("/api/products");
    const products = await res.json();
    renderProducts(products);
}

async function searchByName() {
    const keyword = document.getElementById("search-name").value;
    const res = await fetch(`/api/products/search/name?keyword=${encodeURIComponent(keyword)}`);
    renderProducts(await res.json());
}

async function searchByCategory() {
    const category = document.getElementById("search-category").value;
    const res = await fetch(`/api/products/search/category?category=${encodeURIComponent(category)}`);
    renderProducts(await res.json());
}

async function searchByPrice() {
    const min = document.getElementById("search-min").value || 0;
    const max = document.getElementById("search-max").value || 999999;
    const res = await fetch(`/api/products/search/price?min=${min}&max=${max}`);
    renderProducts(await res.json());
}

function renderProducts(products) {
    const list = document.getElementById("product-list");
    list.innerHTML = "";

    if (products.length === 0) {
        list.innerHTML = "<p>No products found.</p>";
        return;
    }

    products.forEach(p => {
        const imgSrc = p.imageUrl && p.imageUrl.trim() !== ""
            ? p.imageUrl
            : "https://via.placeholder.com/200x140?text=No+Image";

        const div = document.createElement("div");
        div.className = "product-card";
        div.innerHTML = `
            <img src="${imgSrc}" alt="${p.name}">
            <h3>${p.name}</h3>
            <p><small>${p.category}</small></p>
            <p>${p.description || ""}</p>
            <p><strong>₹${p.price}</strong> | Stock: ${p.stock}</p>
            <button onclick="addToCart(${p.id})">Add to Cart</button>
        `;
        list.appendChild(div);
    });
}

// ---------------- CART (Protected — JWT Token zaroori) ----------------
async function addToCart(productId) {
    if (!currentUser) {
        alert("Please login first to add items to your cart!");
        return;
    }

    const res = await fetch(`/api/cart/add?userId=${currentUser.id}&productId=${productId}&quantity=1`, {
        method: "POST",
        headers: getAuthHeaders()
    });

    if (res.ok) {
        alert("Added to cart!");
        loadCart();
    } else {
        alert("Unauthorized or failed to add item. Please login again.");
    }
}

async function loadCart() {
    if (!currentUser) return;

    const res = await fetch(`/api/cart/${currentUser.id}`, {
        headers: getAuthHeaders()
    });
    const items = await res.json();
    const list = document.getElementById("cart-list");
    list.innerHTML = "";

    if (items.length === 0) {
        list.innerHTML = "<p>Your cart is empty.</p>";
    } else {
        items.forEach(item => {
            const div = document.createElement("div");
            div.className = "cart-item";
            div.innerHTML = `
                <span>${item.product.name} (x${item.quantity}) — ₹${item.product.price * item.quantity}</span>
                <button class="danger" onclick="removeFromCart(${item.id})">Remove</button>
            `;
            list.appendChild(div);
        });
    }

    const totalRes = await fetch(`/api/cart/${currentUser.id}/total`, {
        headers: getAuthHeaders()
    });
    const totalData = await totalRes.json();
    document.getElementById("cart-total").innerText = totalData.total;
}

async function removeFromCart(cartItemId) {
    await fetch(`/api/cart/item/${cartItemId}`, {
        method: "DELETE",
        headers: getAuthHeaders()
    });
    loadCart();
}

// ---------------- ORDERS (Protected — JWT Token zaroori) ----------------
async function placeOrder() {
    if (!currentUser) return;

    const res = await fetch(`/api/orders/place/${currentUser.id}`, {
        method: "POST",
        headers: getAuthHeaders()
    });

    if (res.ok) {
        alert("Order placed successfully!");
        loadCart();
        loadOrders();
    } else {
        alert("Could not place order (is your cart empty?).");
    }
}

async function loadOrders() {
    if (!currentUser) return;

    const res = await fetch(`/api/orders/user/${currentUser.id}`, {
        headers: getAuthHeaders()
    });
    const orders = await res.json();
    const list = document.getElementById("order-list");
    list.innerHTML = "";

    if (orders.length === 0) {
        list.innerHTML = "<p>No orders yet.</p>";
        return;
    }

    orders.forEach(o => {
        const div = document.createElement("div");
        div.className = "order-item";
        div.innerHTML = `
            <span>Order #${o.id} — Status: <strong>${o.status}</strong> — Total: ₹${o.totalAmount}</span>
            <small>${new Date(o.orderDate).toLocaleString()}</small>
        `;
        list.appendChild(div);
    });
}