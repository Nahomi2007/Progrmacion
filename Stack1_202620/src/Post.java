public class Post {
    /**ATRIBUTOS*/
    private String titulo;
    private String mensaje;
    /**Constructor*/
    public Post(String titulo, String mensaje) {
        this.titulo = titulo;
        this.mensaje = mensaje;
    }
    /**Get y Set*/
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    /**toString*/
    @Override
    public String toString() {
        return "Titulo:" + titulo + ", mensaje: " + mensaje +"\n";
    }
}