function validarRegistro() {
  let valid = true;
  const campos = [
    {id:'nombre', msg:'El nombre es obligatorio'},
    {id:'apellido', msg:'El apellido es obligatorio'},
    {id:'telefono', msg:'Ingrese un teléfono válido (10 dígitos)', regex:/^\d{10}$/},
    {id:'email', msg:'Ingrese un correo válido', regex:/^[^\s@]+@[^\s@]+\.[^\s@]+$/},
    {id:'contrasena', msg:'La contraseña debe tener mínimo 8 caracteres', min:8}
  ];
  campos.forEach(c => {
    const val = document.getElementById(c.id).value.trim();
    const err = document.getElementById('err-'+c.id);
    if (!err) return;
    if (!val || (c.regex && !c.regex.test(val)) || (c.min && val.length < c.min)) {
      err.textContent = c.msg; valid = false;
    } else { err.textContent = ''; }
  });
  if (valid) alert('✅ Registro exitoso. Bienvenido/a a ColorTintes!');
}
