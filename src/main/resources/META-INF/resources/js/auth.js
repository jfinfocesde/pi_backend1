// User authentication and session management
console.log('auth.js cargado');
function isAuthenticated() {
    return sessionStorage.getItem('isLoggedIn') === 'true';
}

// Simplified auth check: no-op (allow all actions without login)
function checkAuth() {
    return true;
}

// Update navigation based on auth status
function updateNavigation() {
    // Use sessionStorage consistently for session state
    const isLoggedIn = sessionStorage.getItem('isLoggedIn') === 'true';
    const userName = sessionStorage.getItem('userName');
    const nav = document.querySelector('nav');
    
    if (isLoggedIn) {
        // Replace login/register with user info and logout
        const loginLinks = nav.querySelector('a[href="login.html"]');
        const registerLinks = nav.querySelector('a[href="registro.html"]');
        if (loginLinks && registerLinks) {
            loginLinks.insertAdjacentHTML('beforebegin', `<span>👤 ${userName}</span>`);
            loginLinks.remove();
            registerLinks.insertAdjacentHTML('beforebegin', `<a href="#" onclick="logout()">Cerrar Sesión</a>`);
            registerLinks.remove();
        }
    }
}

function logout() {
    sessionStorage.removeItem('userId');
    sessionStorage.removeItem('userName');
    sessionStorage.removeItem('userEmail');
    sessionStorage.removeItem('isLoggedIn');
    sessionStorage.removeItem('returnUrl');
    // After logout, go to home instead of login (auth is not required)
    window.location.href = 'inicio.html';
}

function agregarAlCarrito(id) {
    // Allow adding to cart without login: manage cart locally in localStorage
    let carrito = JSON.parse(localStorage.getItem('carrito')) || [];

    // Find the book from global libros if available
    const libro = (window.libros || []).find(l => l.id === id) || null;
    if (!libro) {
        console.error('No se encontró el libro para agregar al carrito:', id);
        alert('Error: libro no encontrado');
        return;
    }

    const itemExistente = carrito.find(item => item.id === id);
    if (itemExistente) {
        itemExistente.cantidad = (itemExistente.cantidad || 1) + 1;
    } else {
        carrito.push({ ...libro, cantidad: 1 });
    }

    localStorage.setItem('carrito', JSON.stringify(carrito));
    alert('Libro agregado al carrito');
}

function rentarLibro(id) {
    // Open the PDF directly without requiring login
    const libro = window.libros && window.libros.find(l => l.id === id);
    if (!libro || !libro.pdfPage) {
        console.error('PDF no disponible para el libro id=', id);
        alert('Lo siento, el PDF no está disponible para este libro');
        return;
    }
    console.log('Redirigiendo al PDF:', libro.pdfPage);
    window.location.href = libro.pdfPage;
}

// Initialize page when loaded
window.addEventListener('load', () => {
    updateNavigation();
    // Check if we're on the catalog page
    if (window.location.pathname.includes('catalogo.html')) {
        console.log('Libros disponibles:', window.libros);
    }
});