import java.util.Scanner; //

public class Main {

    public static void main(String[] args) {

        System.out.printf("\nNombre del estudiante: ");

        Scanner scanner = new Scanner(System.in); //

        String nombre = scanner.nextLine();

        double[] numeros = new double[5];
        double suma = 0;
        int cont = 1;

        System.out.printf("\n");

        for (int i = 0; i < 5; i++) {

            System.out.printf("[Materia No." + cont + "]: ");

            numeros[i] = scanner.nextDouble();

            suma += numeros[i];

            cont++;
        }

        pantalla(nombre, numeros);
        promedio(numeros, suma);
    }

    public static void pantalla(String nombre2, double[] numero3){

        System.out.println("\nNombre: " + nombre2);

        int cuent=1;

        for (int i = 0; i < numero3.length; i++) {

            System.out.println("Calificacion " +cuent+ ": " + numero3[i]);

            cuent++;
        }
    }

    public static void promedio(double[] numeros2, double suma2){

        double prom = suma2/numeros2.length;

        System.out.println("Promedio: "+prom);

        calificacion(prom) ;
    }

    public static void calificacion(double prom2) {

        if (prom2<=50){
            String calif="Calificación: F";
            System.out.println(calif);
        }
            else if (prom2>=51 && prom2<=60){
                String calif="Calificación: E";
               System.out.println(calif);
            }
            else if (prom2>=61 && prom2<=70){
                String calif="Calificación: D";
                System.out.println(calif);
            }
            else if (prom2>=71 && prom2<=80){
                String calif="Calificación: C";
                System.out.println(calif);
            }
            else if (prom2>=81 && prom2<=90){
                String calif="Calificación: B";
                System.out.println(calif);
            }
            else if (prom2>=91 && prom2<=100){
                String calif="Calificación: A";
                System.out.println(calif);
            }
    }
}