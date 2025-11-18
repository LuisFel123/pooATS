package ClasesYObjetos;

public class Coche {

    //atributos

    String color;
    String marca;
    int km;

    //metodo principal
    public static void main(String args[])
    {
        Coche coche1 = new Coche();
        coche1.color="verde";
        coche1.marca="audi";
        coche1.km=0;

        System.out.println("Color: "+coche1.color);
        System.out.println("Marca: "+coche1.marca);
        System.out.println("Kilometros: "+coche1.km);

        Coche coche2= new Coche();
        coche2.color="roja";
        coche2.marca="ferrari";
        coche2.km=120;

        System.out.println("************************");


        System.out.println("Color: "+coche2.color);
        System.out.println("Marca: "+coche2.marca);
        System.out.println("Kilomentros: "+coche2.km);
    }
}
