function filtrar(cat) {
  document.querySelectorAll('.filtro').forEach(b => b.classList.remove('active'));
  event.target.classList.add('active');
  document.querySelectorAll('.producto-card').forEach(card => {
    card.style.display = (cat === 'todos' || card.dataset.cat === cat) ? 'block' : 'none';
  });
}
