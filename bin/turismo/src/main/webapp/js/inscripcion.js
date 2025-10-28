// Función para cargar las salidas cuando se selecciona una actividad
function cargarSalidas() {
    var actividadNombre = document.getElementById("actividad").value;
    if (!actividadNombre) {
        return; // Si no se seleccionó ninguna actividad, no hacer nada
    }

    // ----------------------------
    // Remover mensaje de error y de éxito
    // ----------------------------
    var errorDiv = document.querySelector('.alert.alert-danger');
    if (errorDiv) {
        errorDiv.remove(); // elimina el div de error del DOM
    }

    var successDiv = document.querySelector('.alert.alert-success');
    if (successDiv) {
        successDiv.remove(); 
    }

    // ----------------------------
    // Petición AJAX al servlet para obtener salidas
    // ----------------------------
    $.ajax({
        url: 'inscripcion-salida',  // URL del servlet
        type: 'GET',
        data: { actividad: actividadNombre },  // Pasamos el parámetro de actividad
        success: function(response) {
            // Reemplazamos todas las opciones del <select> con el HTML recibido
            var salidaSelect = document.getElementById("salida");
            salidaSelect.innerHTML = response;
        },
        error: function(xhr, status, error) {
            alert("Error al cargar las salidas: " + error);
        }
    });
}
