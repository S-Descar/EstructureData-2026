public class Main {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO APLICACIÓN DE GALERÍA ---\n");

        // 1. Inicializar la galería con 2 fotos: [Foto1] <-> [Foto3]
        Foto foto1 = new Foto("ruta/foto1.jpg", "Playa Vacaciones");
        Foto foto3 = new Foto("ruta/foto3.jpg", "Cena Familiar");

        // Las conectamos manualmente para la prueba
        foto1.siguiente = foto3;
        foto3.anterior = foto1;

        System.out.println("Galería inicial creada.");

        // --- Escenario: El usuario está viendo Foto 1 y sube una nueva ---

        // 2. Instanciar la lógica de la galería y hacer la inserción
        Galeria appGaleria = new Galeria();
        System.out.println("\nEl usuario decide insertar una foto después de 'Playa Vacaciones'...");

        appGaleria.insertarNuevaFotoDespuesDe(foto1, "ruta/foto2.jpg", "Amanecer");

        // --- Verificación ---

        // 3. Probamos la navegación "Siguiente" (Carrusel hacia adelante)
        System.out.println("\n>> Navegando hacia adelante (Carrusel):");
        Foto temp = foto1;
        while (temp != null) {
            System.out.println("   Viendo: [" + temp.titulo + "]");
            temp = temp.siguiente;
        }


        System.out.println("\n<< Navegando hacia atrás (Navegación reversa):");
        Foto ultimo = foto3;
        while (ultimo != null) {
            System.out.println("   Viendo: [" + ultimo.titulo + "]");
            ultimo = ultimo.anterior;
        }
    }
}