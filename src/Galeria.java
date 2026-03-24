public class Galeria {

        public void insertarNuevaFotoDespuesDe(Foto fotoActual, String rutaNueva, String tituloNuevo) {

            if (fotoActual == null) {
                System.out.println("Error: No se puede insertar después de una foto nula.");
                return;
            }

            if (fotoActual.siguiente == null) {
                System.out.println("Aviso: Para insertar al final, usa el método específico. Aquí solo insertamos *entre*.");
                return;
            }

            // 1. Crear la nueva Foto
            Foto nuevaFoto = new Foto(rutaNueva, tituloNuevo);

            // 2. Identificar la foto que estaba después (la llamaremos 'fotoB')
            Foto fotoB = fotoActual.siguiente;

            // --- TU LÓGICA DE INSERCIÓN (adaptada) ---

            // A. Conectar la nueva foto a sus vecinas
            nuevaFoto.siguiente = fotoB;
            nuevaFoto.anterior = fotoActual;

            // B. Actualizar las conexiones de las fotos existentes
            fotoActual.siguiente = nuevaFoto;
            fotoB.anterior = nuevaFoto;

            System.out.println("¡Foto '" + tituloNuevo + "' insertada correctamente entre '"
                    + fotoActual.titulo + "' y '" + fotoB.titulo + "'!");
        }
    }

