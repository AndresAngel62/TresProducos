//Calcular el IVA de tres productos donde al final nos lance el total del costo con IVA y sin IVA
import java.util.Scanner;

public class TresProductos{
    public static void main(String[] arg)   
 {
    Scanner Scanner = new Scanner(System.in);
    final double IVA=.16;
    double producto1=0;
    double producto2=0;
    double producto3=0;
    double  Total_sin_iva=0;
    double  Total_con_iva=0;


   System.out.print("Introduce el costo del primer producto :");
   producto1=Scanner.nextDouble();
   System.out.print("Introdusca el costo del segundo producto :");
   producto2=Scanner.nextDouble();
   System.out.print("Introdusca el tercer producto :");
   producto3=Scanner.nextDouble();

   Total_sin_iva=producto1+producto2+producto3;
   Total_con_iva=Total_sin_iva+(Total_sin_iva*IVA);
//TIKER
   System.out.print("tiker");
   System.out.print("\nProducto 1 : "+producto1);
   System.out.print("\nProducto 2 : "+producto2);
   System.out.print("\nProducto 3 : "+producto3);
   System.out.print("\nCosto antes de inpuesto: "+Total_sin_iva);
   System.out.print("\nCosto despues de inpuesto:"+Total_con_iva);



 }
}



