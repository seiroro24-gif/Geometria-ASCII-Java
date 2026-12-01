import java.util.Scanner;
 public class Circulo {
    public static void main (String [] args){
        Scanner tecl = new Scanner (System.in);
        System.out.println("Introduce el radio:");
        double radio = tecl.nextInt();
        for(double y = 0; y < radio * 2; y++){
            for (double x = 0; x < radio * 2; x+=0.35){
                double margen = (Math.pow(x - radio,2) +Math.pow(y-radio,2))/Math.pow(radio,2);
                System.out.print( margen <=1 ?"?":" ");
                }
                System.out.println("");
            }

        tecl.close();
    }
 }
 