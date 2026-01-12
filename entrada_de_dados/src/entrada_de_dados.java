import java.util.Scanner;
import java.util.Locale;
public class entrada_de_dados {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        String x;
        int y;
        double z;
        char v;
        System.out.println("Digite seu nome: ");
        x = sc.next();
        System.out.println("Digite sua idade: ");
        y = sc.nextInt();
        System.out.println("Digite um valor decimal: ");
        z = sc.nextDouble();
        System.out.println("Digite sua letra da sorte: ");
        v = sc.next().charAt(0);
        System.out.println("========================");
        System.out.println("Seu nome: " + x);
        System.out.println("Sua idade: " + y);
        System.out.println("Seu número decimal da sorte: " + z);
        System.out.println("Sua letra da sorte é: " + v);
        sc.close();
    }
}
