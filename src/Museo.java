public class Museo {
    private String nomMuseo;
    private String ciudad;
    private int aApertura;
    private int maxPer;
    private double precioEntrada;
    private int numColecciones;
    private int visitasAnuales;

    public Museo(String nomMuseo, String ciudad, int aApertura, int maxPer, double precioEntrada, int numColecciones, int visitasAnuales) {
        this.nomMuseo = nomMuseo;
        this.ciudad = ciudad;
        this.aApertura = aApertura;
        this.maxPer = maxPer;
        this.precioEntrada = precioEntrada;
        this.numColecciones = numColecciones;
        this.visitasAnuales = visitasAnuales;
    }

    public String getNomMuseo() {
        return nomMuseo;
    }

    public void setNomMuseo(String nomMuseo) {
        this.nomMuseo = nomMuseo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getaApertura() {
        return aApertura;
    }

    public void setaApertura(int aApertura) {
        this.aApertura = aApertura;
    }

    public int getMaxPer() {
        return maxPer;
    }

    public void setMaxPer(int maxPer) {
        this.maxPer = maxPer;
    }

    public double getPrecioEntrada() {
        return precioEntrada;
    }

    public void setPrecioEntrada(double precioEntrada) {
        this.precioEntrada = precioEntrada;
    }

    public int getNumColecciones() {
        return numColecciones;
    }

    public void setNumColecciones(int numColecciones) {
        this.numColecciones = numColecciones;
    }

    public int getVisitasAnuales() {
        return visitasAnuales;
    }

    public void setVisitasAnuales(int visitasAnuales) {
        this.visitasAnuales = visitasAnuales;
    }

    public int antiguedad() {
        return 2024 - aApertura;
    }

    public double ingresosAnuales() {
        return visitasAnuales * precioEntrada;
    }

    public double promedioVisitantesPorColeccion() {
        if (numColecciones > 0) {
            return (double) visitasAnuales / numColecciones;
        }
        return 0;
    }

    public String toString() {
        return "\nNombre delMuseo: " + nomMuseo +
                "\nCiudad en la que está el museo: " + ciudad +
                "\nAño de inauguración: " + aApertura +
                "\nCapacidad del museo(personas): " + maxPer + " personas" +
                "\nPrecio de la entrada: " + precioEntrada + " $ " +
                "\nNúmero de Colecciones: " + numColecciones +
                "\nCantidad de visitantes anuales: " + visitasAnuales;
    }

    public static void main(String[] args) {
        Museo muse1 = new Museo("Museo del Prado", "Madrid", 1819, 5000, 120000, 12, 2000000);

        System.out.println("\n --Información del museo: ");
        System.out.println(muse1);

        System.out.println("\n --Estadisticas del museo: ");
        System.out.println("Años que lleva funcionando: " + muse1.antiguedad());
        System.out.println("Ingresos anuales: $" + muse1.ingresosAnuales());
        System.out.println("Promedio visitantes por colección: " + muse1.promedioVisitantesPorColeccion());

        Museo muse2 = new Museo("Museo Nacional", "Bogotá", 1823, 3000, 80000, 8, 1500000);
        System.out.println("\n Segundo museo: ");
        System.out.println("Años que lleva funcionando: " + muse2.antiguedad());
        System.out.println("Ingresos anuales: $" + muse2.ingresosAnuales());
    }
}
