import java.util.Scanner;
 public class Estrella {
    public static void main (String [] args){
   Scanner tecl = new Scanner (System.in);
        System.out.println("Introduce la altura:");
        int altura = tecl.nextInt();
        boolean mismoSigno = false;
        boolean signo = false;
        double ancho = altura * 2 ;
        double [] X = {0.50,0.348,0,0.234,0.18,0.50,0.82,0.768,1,0.65};
        double [] Y = {0,0.317,0.368,0.624,1,0.832,1,0.624,0.366,0.314};
        for (int z=0; z <= 9;z++){
                  X[z] *= ancho;
                  Y[z] *= altura;
        }
        for(double y = 0; y < altura ; y++){
            for (double x = 0;x < ancho; x++){
               signo = false;
               for (int i =0;i<=18; i++){
                 int w = 0;
                 
                 if (i % 2 == 0){
                  int j = i/2;
                  w = (j-1 +10) %10;
                  mismoSigno =
               (x - X[w]) * (Y[j]- Y[w]) - (X[j] - X[w]) * (y - Y[w]) > 0 &&
               (x - ancho/2) * (Y[w] - altura/2.0) - (X[w] - ancho/2.0) * (y - altura/2.0) > 0 &&
               (x - X[j]) * (altura/2.0 - Y[j]) - (ancho/2.0 - X[j]) * (y - Y[j]) > 0
               ||
               (x - X[w]) * (Y[j] - Y[w]) - (X[j] - X[w]) * (y - Y[w]) < 0 &&
               (x - ancho/2.0) * (Y[w] - altura/2.0) - (X[w] - ancho/2.0) * (y - altura/2.0) < 0 &&
               (x - X[j]) * (altura/2.0 - Y[j]) - (ancho/2.0 - X[j]) * (y - Y[j]) < 0;
               if (mismoSigno){
                  signo= true;
                  break;
                 }
               }
            }
              
              System.out.print(signo ? "?" : " ");
               }
               System.out.println("");
      }
      tecl.close();
   }
    }
   

