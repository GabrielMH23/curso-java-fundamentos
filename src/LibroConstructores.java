class Libro {
    String titulo;
    String autor;

    public Libro(String nombreTitulo, String nombreAutor){
        titulo = nombreTitulo;
        autor = nombreAutor;
    }

    public void mostrarInfo(){
        System.out.println("El libro " + titulo + " fue escrito por " + autor);
    }
}

public class LibroConstructores {
    public static void main(String[] args){
        Libro miLibro = new Libro("El Alquimista","Paulo Cohelo");

        miLibro.mostrarInfo();
    }
}
