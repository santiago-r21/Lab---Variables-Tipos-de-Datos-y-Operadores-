import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    String Nombre_product;
    double Precio_product;
    int cantidad_product;
    final double Impuesto=0.21;
    boolean puedeComprar;

    double Dinero_ingresado;
        System.out.println("Bienvenido");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el nombre del producto");
        Nombre_product= scanner.nextLine();
        System.out.println("Ingrese el precio del producto");
        Precio_product= scanner.nextDouble();
        System.out.println("Ingrese la cantidad");
        cantidad_product= scanner.nextInt();
        System.out.println("Ingrese el dinero");
        Dinero_ingresado= scanner.nextDouble();
    //!Total y subtotal
    double subtotal= Precio_product*cantidad_product;
    double impuesto_Final=subtotal*Impuesto;
    double totalAPagar = subtotal+impuesto_Final;
    //!Reto
    int totalRedondeado= (int) totalAPagar;
    //!Validacion
        if(Dinero_ingresado>=totalAPagar){
            puedeComprar=true;
        }else{
            puedeComprar=false;
        };
        System.out.println("Ticket de compra");
        System.out.println("Producto: "+Nombre_product);
        System.out.println("Precio: "+Precio_product);
        System.out.println("Cantidad: "+cantidad_product);
        System.out.println("Impuesto de compra: " + Impuesto );
        System.out.println("Total a pagar: " + totalAPagar );
        System.out.println("Promocion especial: " + totalRedondeado );
        System.out.println("Dinero ingresado: " + Dinero_ingresado );
        System.out.println("¿Compra aprobada?" + puedeComprar );
    }
}