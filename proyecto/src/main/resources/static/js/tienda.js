

document.addEventListener('DOMContentLoaded', () => {


    const catalogoContainer = document.getElementById('catalogo-productos');
    const searchForm = document.getElementById('search-form');
    const searchInput = document.getElementById('search-input');
    const cartItemsList = document.getElementById('cart-items-list');
    const cartTotalSpan = document.getElementById('cart-total');
    const checkoutButton = document.getElementById('checkout-button');


    const renderProductos = (items) => {
        console.log("2. Función renderProductos llamada con:", items);
        if (!catalogoContainer) return;

        catalogoContainer.innerHTML = '';
        if (!items || items.length === 0) {
            catalogoContainer.innerHTML = '<p class="text-center">No se encontraron productos.</p>';
            return;
        }

        items.forEach(item => {
            const productoHTML = `
                <div class="col-md-4 mb-4">
                    <div class="card h-100 shadow-sm">
                        <img src="${item.imageUrl || 'https://placehold.co/600x400/EEE/31343C?text=Sin+Imagen'}"
                             class="card-img-top"
                             alt="${item.nombre}"
                             style="height: 200px; object-fit: cover;">

                        <div class="card-body d-flex flex-column">
                            <h5 class="card-title">${item.nombre}</h5>
                            <p class="card-text text-muted">${item.descripcion || 'Sin descripción'}</p>
                            <div class="mt-auto">
                                <p class="fs-4 fw-bold mb-2">$${item.precio ? item.precio.toFixed(2) : '0.00'}</p>
                                <small>Stock: ${item.stock}</small>
                                ${item.stock > 0 ? `
                                <div class="input-group mt-2">
                                    <input type="number" class="form-control quantity-input" value="1" min="1" max="${item.stock}" aria-label="Cantidad" data-item-id="${item.id}">
                                    <button type="button" class="btn btn-primary add-to-cart-btn" data-item-id="${item.id}">
                                        <i class="fas fa-cart-plus"></i> Agregar
                                    </button>
                                </div>
                                ` : `
                                <div class="text-danger mt-2"><small>Sin stock</small></div>
                                `}
                            </div>
                        </div>
                    </div>
                </div>
            `;
            catalogoContainer.insertAdjacentHTML('beforeend', productoHTML);
        });
    };


    const updateCartView = (cart) => {
        console.log("5. Actualizando vista del carrito con los datos recibidos:", cart);
        cartItemsList.innerHTML = '';

        if (!cart || !cart.items || cart.items.length === 0) {
            cartItemsList.innerHTML = '<li class="list-group-item text-center"><em>El carrito está vacío</em></li>';
            cartTotalSpan.textContent = '$0.00';
            checkoutButton.disabled = true;
            return;
        }

        cart.items.forEach(cartItem => {
            const producto = cartItem.item;
            const cantidad = cartItem.quantity;
            const itemTotal = producto.precio * cantidad;
            const cartItemHTML = `
                <li class="list-group-item d-flex justify-content-between align-items-center">
                    <div>
                        <strong>${producto.nombre}</strong><br>
                        <small>Cantidad: ${cantidad}</small>
                    </div>
                    <span>$${itemTotal.toFixed(2)}</span>
                </li>
            `;
            cartItemsList.insertAdjacentHTML('beforeend', cartItemHTML);
        });

        cartTotalSpan.textContent = `$${cart.total.toFixed(2)}`;
        checkoutButton.disabled = false;
    };


    const fetchProductos = async (url) => {
        try {
            const response = await fetch(url);
            if (!response.ok) throw new Error(`Error al cargar productos: ${response.statusText}`);
            const items = await response.json();
            console.log("1. Datos recibidos de la API (/api/items):", items);
            renderProductos(items);
        } catch (error) {
            console.error(error);
            if (catalogoContainer) catalogoContainer.innerHTML = `<p class="text-center text-danger">Error al cargar productos.</p>`;
        }
    };


    const fetchCart = async () => {
        try {
            const carritoId = 1;
            const response = await fetch(`/api/carrito/${carritoId}`);
            if (!response.ok) throw new Error('Error al cargar el carrito');
            const cart = await response.json();
            updateCartView(cart);
        } catch (error) {
            console.error(error);
        }
    };


    if (searchForm) {
        searchForm.addEventListener('submit', (event) => {
            event.preventDefault();
            const query = searchInput.value.trim();
            const url = query ? `/api/items/buscar?query=${encodeURIComponent(query)}` : '/api/items';
            fetchProductos(url);
        });
    }

    if (catalogoContainer) {
        catalogoContainer.addEventListener('click', async (event) => {
            const addButton = event.target.closest('.add-to-cart-btn');
            if (!addButton) return;
            const itemId = addButton.dataset.itemId;
            const quantityInput = catalogoContainer.querySelector(`.quantity-input[data-item-id="${itemId}"]`);
            const cantidad = quantityInput ? parseInt(quantityInput.value, 10) : 1;
            console.log(`4. Click detectado. Intentando agregar item ID: ${itemId}, Cantidad: ${cantidad}`);
            try {
                const carritoId = 1;
                const response = await fetch(`/api/carrito/${carritoId}/productos?productoId=${itemId}&cantidad=${cantidad}`, { method: 'POST' });
                if (!response.ok) {
                    const errorData = await response.text();
                    throw new Error(`El servidor respondió con un error: ${errorData}`);
                }
                const updatedCart = await response.json();
                updateCartView(updatedCart);
            } catch (error) {
                console.error("Error al agregar producto al carrito:", error);
                alert("No se pudo agregar el producto. Revisa la consola para más detalles.");
            }
        });
    }


    if (checkoutButton) {
        checkoutButton.addEventListener('click', async (event) => {
            event.preventDefault();

            checkoutButton.disabled = true;
            checkoutButton.innerHTML = '<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Procesando...';

            try {
                const response = await fetch('/api/orders/checkout', {
                    method: 'POST'
                });

                if (!response.ok) {
                    const errorData = await response.json();
                    throw new Error(errorData.message || 'No se pudo completar la compra.');
                }

                const emptyCart = await response.json();
                updateCartView(emptyCart);

                // Recargamos los productos para mostrar el stock actualizado
                fetchProductos('/api/items');

                alert('¡Gracias por tu compra! El stock ha sido actualizado.');

            } catch (error) {
                console.error("Error al finalizar la compra:", error);
                alert(`Error al procesar la compra: ${error.message}`);
            } finally {
                // El estado del botón se restaura a través de la función updateCartView,
                // pero restauramos el texto aquí por si acaso.
                checkoutButton.textContent = 'Finalizar Compra';
            }
        });
    }


    fetchProductos('/api/items');
    fetchCart();
});