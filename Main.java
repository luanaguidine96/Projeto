import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> num = new ArrayList<>();

        System.out.println("Digite 10 números:");

        for (int i = 0; i < 10; i++) {
            int n = scanner.nextInt(); //le o valor digitado e guarda em n
            num.add(n); //adiciona o seu valor digitado na lista num
        }

        System.out.println("Números digitados:");

        for (int i = 0; i < num.size(); i++) {
            System.out.print(num.get(i));

            if (i != num.size() - 1) {
                System.out.print(", ");
            }
        }

        scanner.close();
    }
}