package ClasesYObjetos;

import javax.swing.*;

public class Operacion {
    int numero1;
    int numero2;
    int suma;
    int resta;
    int multiplicacion;
    int division;


    //metodo para que el usuario nos digite dos numeros

    public void leerNumeros() {
        numero1 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero"));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero 2"));

    }


    //metodo para sumar dos numeros
    public void sumar() {
        suma = numero1 + numero2;
    }

    //metodo para restar dos numeros
    public void restar() {
        resta = numero1 - numero2;
    }

    //metodo para multiplicar dos numeros
    public void multiplicar() {
        multiplicacion = numero1 * numero2;
    }

    //metood para dividir dos numeros
    public void dividir() {
        division = numero1 / numero2;
    }


    public void mostrarResultados() {
        System.out.println("La suma es: " + suma);
        System.out.println("La resta es: " + resta);
        System.out.println("La multiplicación es: " + multiplicacion);
        System.out.println("La division es: " + division);
    }


}