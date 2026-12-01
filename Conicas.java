import java.util.Scanner;

public class Conicas {

    static Scanner tecl = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = menu();
            switch (opcion) {
                case 1:
                    Circunferencia(leerNumero(20, 50), leerCaracter());
                    break;
                case 2:
                    Elipse(leerNumero(20, 50), leerCaracter());
                    break;
                case 3:
                    Parabola(leerNumero(20, 50), leerCaracter() );
                    break;
                case 4:
                    Hiperbola (leerNumero(20,50),leerCaracter());
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
            }
        } while (opcion != 5);
    }

    public static int menu() {
        int opcion;
        System.out.printf("1. Circunferencia%n2. Elipse%n3. Parabola%n4. Hiperbola%n5. Salir%n");
        System.out.println("Seleccione una opcion: ");
        opcion = tecl.nextInt();
        while (opcion < 1 || opcion > 5) {
            System.out.println("Opción incorrecta. Seleccione una opcion: ");
            opcion = tecl.nextInt();
        }
        return opcion;
    }

    public static int leerNumero(int minimo, int maximo) {
        int numero;
        System.out.println("Introduce un número entre " + minimo + " y " + maximo + ":");
        numero = tecl.nextInt();
        while (numero < minimo || numero > maximo) {
            System.out.println("Introduce un número entre " + minimo + " y " + maximo + ":");
            numero = tecl.nextInt();
        }
        return numero;
    }

    public static char leerCaracter() {
        char caracter;
        System.out.println("Introduce un caracter no alfabetico ni numerico");
        caracter = tecl.next().charAt(0);
        while (Character.isLetterOrDigit(caracter)) {
            System.out.println("Introduce un caracter no alfabetico ni numerico");
            caracter = tecl.next().charAt(0);
        }
        return caracter;
    }

    public static void Circunferencia(int numero, char caracter) {
        double diametro = numero;
        double radio = numero /2.0;
        for (double y = 0; y < diametro; y++) {
            for (double x = 0; x < radio * 2; x += 0.40) {
                double margen = (Math.pow(x - radio, 2) + Math.pow(y - radio, 2)) / Math.pow(radio, 2);
                System.out.print(margen >= 0.9 && margen <= 1.1 ? caracter : " ");
            }
            System.out.println();
        }
    }

        public static void Elipse(int numero, char caracter) {
            double alto = numero;
            double ancho = numero / 0.3;
            double a = ancho /2.0; // horizontal
            double b = alto/2.0; // vertical
            for (double y = 0; y <= alto; y++) {
                for (double x = 0; x <= ancho; x++) {
                    double margen = Math.pow(x - a, 2) / Math.pow(a, 2) + Math.pow(y - b, 2) / Math.pow(b, 2);
                    System.out.print(margen >= 0.9 && margen <= 1.1 ? caracter : " ");
                }
                System.out.println();
            }
            }

            public static void Parabola (int numero,char caracter){
                System.out.println("¿Desea una parabola hacia arriba (Introduzca 1) o hacia abajo (Introduzca 2)?");
                    int opcion = tecl.nextInt();
                    double alto = numero;
                    double ancho = numero/0.3;
                    double variableFocal = Math.pow(ancho,2)/(4*alto);
                    double verticeX = ancho/2.0;
                    double verticeY;
                    boolean condicion = true;
                    do{
                        if (opcion == 1){
                        variableFocal = -variableFocal;
                        verticeY=alto;
                        condicion = false;
                    }else if (opcion == 2){
                        verticeY = 0;
                        condicion = false;
                    }else{
                        System.out.println("opcion no valida");
                        verticeY = 3;
                        opcion = tecl.nextInt();
                    }
                    }while (condicion);
                    
                    for (double y = 0; y <= alto; y++) {
                        for (double x = 0; x <= ancho; x++) {
                            double margen =Math.pow(x - verticeX,2) - variableFocal*(y - verticeY);
                            System.out.print(margen/variableFocal >= -1.5 && margen/variableFocal <= 1.5 ? caracter : " ");
                        }
                        System.out.println();
                    }  

                }

                public static void Hiperbola (int numero, char caracter){
                    System.out.println("¿Desea una hiperbola en vertical (Introduzca 1) o en horizontal (Introduzca 2)?");
                    int opcion = tecl.nextInt();
                    double alto = numero;
                    double ancho = numero;
                    double signoTipoHiper = 1;
                    double a = 1;
                    double b = 1;
                    boolean condicion = true;
                    do{
                    if (opcion == 1){
                        signoTipoHiper = -1;
                        a = ancho / 2.0;
                        b = alto / 4.0;
                        condicion = false;
                    }else if (opcion == 2){
                        signoTipoHiper = 1;
                        a = ancho / 4.0;
                        b = alto / 2.0;
                        condicion = false;
                    }else{
                        System.out.println("opcion no valida");
                        opcion = tecl.nextInt();
                    }
                    }while (condicion);
                    
                    for (double y = 0; y <= alto; y++) {
                        for (double x = 0; x <= ancho; x+=0.4) {
                            double margen =signoTipoHiper*((Math.pow(x - ancho/2.0,2)/Math.pow(a,2)))+signoTipoHiper*(-(Math.pow(y - alto/2.0,2)/Math.pow(b,2)))-1;
                            System.out.print(margen >= -0.2 && margen <= 0.2 ? caracter : " ");
                        }
                        System.out.println();
                    } 

                }
            }