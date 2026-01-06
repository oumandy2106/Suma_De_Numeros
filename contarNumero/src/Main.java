import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        List<Float> numeros = new ArrayList<>();
        float numero = 0;
        Scanner scanner = new Scanner(System.in);
        float resultado = 0;

        boolean bandera = true;
        while(bandera){
            System.out.println("Ingresa un número");
            numero = scanner.nextFloat();
            if(numero == 0){
                bandera = false;
            }else{
                numeros.add(numero);
                resultado = resultado + numero;
            }
        }
        System.out.println("Los numeros ingresados fueron" );

        for(int i = 0; i<numeros.size(); i++){
            System.out.println(numeros.get(i));
        }

        System.out.println("La suma total es de: " + resultado);
    }
}