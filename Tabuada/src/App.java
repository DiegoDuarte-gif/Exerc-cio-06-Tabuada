// Nome: Diego Ferreira Duarte
// Matrícula: 1261933438
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número para saber a sua tabuada até o 10: ");
        int num = scanner.nextInt();
        int multiplicador = 1;
        while (multiplicador <= 10) {
            int resultado = num * multiplicador;
            System.out.println(num + " x " + multiplicador + " = " + resultado);
            multiplicador++;
        }
        scanner.close();
    }
}
