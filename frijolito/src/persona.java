public class persona {
    private String nombre;
    private int edad;
    private double altura;
    private String profesion;

    public persona(String nombre,int edad, double altura, String profesion){
        
        this.nombre=nombre;
        this.edad=edad;
        this.altura=altura;
        this.profesion=profesion;
        

        }

        
        public void mostrarDatos(){
            System.out.println("\nnombre: " + this.nombre);
            System.out.println("Edad: " + this.edad);
            System.out.println("Altura: "+ this.altura);
            System.out.println("Profesion: "+this.profesion);
            System.out.println();


    }


}
