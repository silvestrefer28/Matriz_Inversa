import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class MatrizInversa {

    public static void main(String[] args) {
        try {
            // Leer archivo de entrada
            File file = new File("entrada.txt");
            Scanner sc = new Scanner(file);

            // Leer matriz 2x2
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            double d = sc.nextDouble();

            sc.close();

            // Calcular determinante
            double det = (a * d) - (b * c);

            // Verificar si tiene inversa
            if (det == 0) {
                FileWriter fw = new FileWriter("salida.txt");
                fw.write("La matriz no tiene inversa (det = 0)");
                fw.close();
                return;
            }

            // Calcular matriz inversa
            double invA =  d / det;
            double invB = -b / det;
            double invC = -c / det;
            double invD =  a / det;

            // Escribir archivo de salida
            FileWriter fw = new FileWriter("salida.txt");
            fw.write(invA + " " + invB + "\n");
            fw.write(invC + " " + invD + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
