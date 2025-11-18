package paquete1;

public class Clase2 {

    public static void main(String [] args){

        Clase1 objeto1 = new Clase1();

        objeto1.setEdad(10);
        objeto1.setNombre("Luis Hernadez");


        System.out.println("La edad es: "+objeto1.getEdad()+" y mi nombre es "+ objeto1.getNombre());
    }
}
