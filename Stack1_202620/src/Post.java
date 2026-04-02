public class Post {
    /**ATRIBUTOS*/
    private String titulo;
    private String mensaje;
    private int contLike;
    /**Constructor*/
    public Post(String titulo, String mensaje) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        contLike=0;
    }
    /**metodo para like*/
    public void aumentarLikes(){
        contLike++;
    }
    public void restarLikes(){
        contLike = 0;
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

        return "Titulo:" + titulo + ", mensaje: " + mensaje + "likes: " + contLike +"\n";
    }
}