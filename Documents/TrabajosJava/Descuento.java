import java.util.Scanner;
public class Descuento{
    public static void main(String[] args) {
        
    Scanner scanner  = new Scanner(System.in);

    final double DISCOUNT = 0.10f;

    double resultadoFinal, total, diferencia;

    System.out.println("INGRESE EL PRECIO DEL PRIMER PRODUCTO");
    double producto_1 = scanner.nextDouble();

    System.out.println("INGRESE EL PRECIO DEL SEGUNDO PRODUCTO");
    double producto_2 = scanner.nextDouble();

    System.out.println("INGRESE EL PRECIO DEL TERCER PRODUCTO");
    double producto_3 = scanner.nextDouble();

    System.out.println("INGRESE EL PRECIO DEL CUARTO PRODUCTO");
    double producto_4 = scanner.nextDouble();

    System.out.println("INGRESE EL PRECIO DEL QUINTO PRODUCTO");
    double producto_5 = scanner.nextDouble();

    total = producto_1 + producto_2 + producto_3 + producto_4 + producto_5;

    diferencia = DISCOUNT * total;

    resultadoFinal = total - diferencia;

    System.out.println("EL descuento que se aplico fue" + diferencia);
    System.out.println("EL total a pagar es: " + resultadoFinal); 






    


    }
}
 