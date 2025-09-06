import java.util.Arrays;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
//      se crea y llena el arreglo con numeros aleatorios
        int[] numeros = new int[100];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = new Random().nextInt(100);
        }

        System.out.println("El arreglo sin todavia organizar sus valores");
        System.out.println(Arrays.toString(numeros));

//      Ordenamiento burbuja
        long inicioBurbuja = System.nanoTime();
        System.out.println();
        System.out.println("----Ordenamiento Burbuja-----");
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length -1 -i; j++){
                if(numeros[j] > numeros[j+1]){
                    int temp = numeros[j];
                    numeros[j] = numeros[j+1];
                    numeros[j+1] = temp;
                }
            }
        }
        long finBurbuja = System.nanoTime();
        long tiempoBurbuja = (finBurbuja - inicioBurbuja);
        System.out.println(Arrays.toString(numeros));
        System.out.println("El tiempo en nano segundos para el ordenamiento burbuja fue de: " + tiempoBurbuja);
        System.out.println();

//      Volvemos a darle valores aleatorios y en desorden a el Array
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = new Random().nextInt(100);
        }
        System.out.println("Arreglo sin ordenar");
        System.out.println(Arrays.toString(numeros));

//      Ordenamiento por seleccion
        System.out.println();
        System.out.println("---Ordenamiento por seleccion---");
        long inicioSeleccion = System.nanoTime();
        for (int i = 0; i < numeros.length; i++){
            int contardorMasPequeño = i;
            for (int j = i + 1; j < numeros.length; j++){
                if (numeros[contardorMasPequeño] > numeros[j]){
                    contardorMasPequeño = j;
                }
            }
            int temporal = numeros[i];
            numeros[i] = numeros[contardorMasPequeño];
            numeros[contardorMasPequeño] = temporal;
        }
        long finSeleccion = System.nanoTime();
        long tiempoSeleccion = finSeleccion - inicioSeleccion;
        System.out.println(Arrays.toString(numeros));
        System.out.println("El tiempo en nano segundos para el ordenamiento por selección fue de: " + tiempoSeleccion);
        System.out.println();

//      Volvemos a darle valores aleatorios y en desorden a el Array
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = new Random().nextInt(100);
        }
        System.out.println("Arreglo sin ordenar");
        System.out.println(Arrays.toString(numeros));

//      Ordenamiento por inserción
        System.out.println();
        System.out.println("---Ordenamiento por inserción---");
        long inicioInsercion = System.nanoTime();
        for (int i = 1; i < numeros.length; i++){
            int actual = numeros[i];
            int j = i - 1;
            while(j >= 0 && numeros[j] > actual){
                numeros[j+1] = numeros[j];
                j--;
            }
            numeros[j+1] = actual;
        }
        long finInsercion = System.nanoTime();
        long tiempoInsercion = finInsercion - inicioInsercion;
        System.out.println(Arrays.toString(numeros));
        System.out.println("El tiempo en nano segundos para el ordenamiento por Inserción fue de: " + tiempoInsercion);
    }
}