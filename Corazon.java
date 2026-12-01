 import java.util.Scanner;
 public class Corazon {
    public static void main (String [] args){
        Scanner tecl = new Scanner (System.in);
        System.out.println("Introduce la altura:");
        int altura = tecl.nextInt();
        double radio =(double) altura*0.3;
        double ancho = altura*4 +1;

        for(double y = 0; y < altura ; y++){
            for (double x = 0;x < ancho; x++){
                if(y <= radio){
                    if (x < radio*2){
                        double margen1 = ( Math.pow(x - radio,2)+Math.pow((y-radio),2))/Math.pow(radio,2); 
                        System.out.print( margen1 <=1?"?":" "); 
                    }else{
                        double margen2 = ( Math.pow(x - (radio*3+1),2)+Math.pow((y-radio),2))/Math.pow(radio,2);
                        System.out.print( margen2 <=1?"?":" ");
                    }
                }else{
                //Vertice 1 = (0,radio)
                //vertice 2 = (radio*4+1,radio)
                //vertice 3 = (radio*2+1,altura)
                double v1 = (x - (radio*4+1)) * (radio - radio) - (0 - (radio*4+1)) * (y - radio);
                double v2 = (x - (radio*2+1)) * (radio - altura) - ((radio*4+1) - (radio*2+1)) * (y - altura);
                double v3 = (x - 0) * (altura - radio) - ((radio*2+1) - 0) * (y - radio);
                System.out.print(v1 > 0 && v2 >0 && v3 >0 ||  v1 < 0 && v2 < 0 && v3 <0? "?":" ");
                }
               } System.out.println(""); 
            }
        tecl.close();
    }
}