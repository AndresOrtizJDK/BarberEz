function toggleClientes() {
    const bloque = document.getElementById('bloque-clientes');
    const boton = document.getElementById('toggleBtn');

    if (bloque.style.display === 'none') {
        bloque.style.display = 'block';
        boton.textContent = 'Ocultar';
    } else {
        bloque.style.display = 'none';
        boton.textContent = 'Mostrar';
    }
}

function toggleBusqueda() {
    const inner = document.querySelector('#buscar .inner-buscar');
    const btn   = document.getElementById('toggleBtn-buscar');

    if (inner.style.display === 'none') {
        inner.style.display = 'block';
        btn.textContent     = 'Ocultar';
    } else {
        inner.style.display = 'none';
        btn.textContent     = 'Mostrar';
    }
}

function toggleEliminar() {
    const inner = document.querySelector('#editar .inner-eliminar');
    const btn   = document.getElementById('toggleBtn-eliminar');

    if (inner.style.display === 'none') {
        inner.style.display = 'block';
        btn.textContent     = 'Ocultar';
    } else {
        inner.style.display = 'none';
        btn.textContent     = 'Mostrar';
    }
}


function mostrarInput() {
    const campo = document.getElementById('campo').value;
    const inputContainer = document.getElementById('inputContainer');
    const input = document.getElementById('nuevoValor');

    if (campo === "") {
        inputContainer.style.display = 'none';
        input.type = 'text';
        input.value = "";
        return;
    }

    inputContainer.style.display = 'block';

    if (campo === "fecha_nacimiento") {
        input.type = 'date';
    } else {
        input.type = 'text';
    }
}

setTimeout(() => {
    const mensaje = document.querySelector(".mensaje-exito, .mensaje-error");
    if (mensaje) {
        mensaje.style.opacity = "0";
        mensaje.style.transition = "opacity 0.5s ease";
        setTimeout(() => mensaje.remove(), 500);
    }
}, 3000);
