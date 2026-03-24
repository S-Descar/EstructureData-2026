public class Foto {
    // Atributos visibles para que otras clases los modifiquen fácilmente
    public String rutaArchivo; // Ej: "c:/fotos/vacaciones.jpg"
    public String titulo;

    // Punteros para la navegación doblemente ligada
    public Foto siguiente;
    public Foto anterior;

    // Constructor actualizado
    public Foto(String rutaArchivo, String titulo) {
        this.rutaArchivo = rutaArchivo;
        this.titulo = titulo;
        this.siguiente = null; // Al crearla, no está conectada a nada
        this.anterior = null;
    }
}

