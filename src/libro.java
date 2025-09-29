public class libro{

    private String autor;
    private String nombre;
    private int numPag;
    private int aPubli;

    public libro(){
        this.nombre = "";
        this.autor = "";
        this.numPag = 0;
        this.aPubli = 0;
    }

    public libro(String autor, String nombre, int numPag, int aPubli){

        this.autor = autor;
        this.nombre = nombre;
        this.numPag = numPag;
        this.aPubli = aPubli;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumPag() {
        return numPag;
    }

    public void setNumPag(int numPag) {
        this.numPag = numPag;
    }

    public int getaPubli() {
        return aPubli;
    }

    public void setaPubli(int aPubli) {
        this.aPubli = aPubli;
    }

    public boolean esAntiguo(){
        int aActual = 2025;
        return (aActual - aPubli) > 20;
    }

    @Override
    public String toString (){
        return "Autor: " + autor + "," +
                " \n Titulo: " + nombre + "," +
                "\n Número de páginas: " + numPag + "," +
                "\n Año de Publicación:  " + aPubli;
    }

    public static void main(String[] args) {
        libro lib1 = new libro("\n Edgar Allan Poe", "El Gato Negro", 128, 1843);
        libro lib2 = new libro("\n Antoine de Saint-Exupéry", "El Principito", 96, 1943);

        System.out.println("\n --Libro número 1: ");
        System.out.println(lib1);
        System.out.println("¿Es antiguo el libro?: " + lib1.esAntiguo());

        System.out.println("\n --Libro número 2: ");
        System.out.println(lib2);
        System.out.println("¿Es antiguo el libro?: " + lib2.esAntiguo());


    }

}