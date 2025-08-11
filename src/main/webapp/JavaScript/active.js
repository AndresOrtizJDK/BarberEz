document.addEventListener("DOMContentLoaded", function () {
    const sections = document.querySelectorAll("section");
    const navLinks = document.querySelectorAll("#menu li a");
    const footer = document.querySelector("footer");
    const body = document.body;
    let isFooterVisible = false; // Estado del footer

    function updateView() {
        let currentSection = "inicio";

        sections.forEach((section) => {
            const rect = section.getBoundingClientRect();
            if (rect.top <= window.innerHeight / 2 && rect.bottom >= window.innerHeight / 2) {
                currentSection = section.getAttribute("id");
            }
        });

        // Resaltar el enlace activo
        navLinks.forEach((link) => {
            link.classList.toggle("active", link.getAttribute("href") === `#${currentSection}`);
        });

        // Actualizar la URL sin recargar la página
        history.pushState(null, "", `#${currentSection}`);
    }

    // Manejar clics en el menú con animación
    navLinks.forEach((link) => {
        link.addEventListener("click", function (event) {
            event.preventDefault();
            const targetId = this.getAttribute("href").substring(1);
            const targetSection = document.getElementById(targetId);

            if (targetSection) {
                targetSection.scrollIntoView({ behavior: "smooth" });

                setTimeout(() => {
                    if (targetId === "contacto") {
                        toggleFooter();
                    } else {
                        hideFooter();
                    }

                    // Cambiar la URL después del scroll
                    history.pushState(null, "", `#${targetId}`);
                }, 500);
            }
        });
    });

    // Función para alternar el footer
    function toggleFooter() {
        if (isFooterVisible) {
            hideFooter();
        } else {
            showFooter();
        }
    }

    function showFooter() {
        footer.classList.add("footer-visible");
        isFooterVisible = true;
    }
    
    function hideFooter() {
        footer.classList.add("footer-hidden"); // Inicia la animación de salida
    
        setTimeout(() => {
            footer.classList.remove("footer-visible", "footer-hidden"); // Elimina ambas clases tras la animación
            isFooterVisible = false;
        }, 500); // Duración de la animación en milisegundos
    }
    
     // Cerrar footer si se hace clic fuera de él
     document.addEventListener("click", function (event) {
        if (isFooterVisible && !footer.contains(event.target) && event.target.getAttribute("href") !== "#contacto") {
            hideFooter();
        }
    });

    // Evitar que el clic dentro del footer lo cierre
    footer.addEventListener("click", function (event) {
        event.stopPropagation();
    });


   
    window.addEventListener("scroll", updateView);
    updateView();
});




