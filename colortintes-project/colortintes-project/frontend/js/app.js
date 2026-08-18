let carrito = [];
function agregarCarrito(nombre, precio) {
  carrito.push({ nombre, precio });
  alert('✅ Producto agregado: ' + nombre + '\nCarrito: ' + carrito.length + ' producto(s)\nTotal: $' + carrito.reduce((s,p) => s + p.precio, 0).toLocaleString('es-CO'));
}
