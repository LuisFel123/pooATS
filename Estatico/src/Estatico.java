public class Estatico {

    private static String frase="Primera frase";

    public static int suma(int num1, int num2){
        return num1+num2;
    }
    public static void main(String args[]){
        System.out.println(Estatico.frase);
        System.out.println("La suma es: "+Estatico.suma(5,6));
    }
}
