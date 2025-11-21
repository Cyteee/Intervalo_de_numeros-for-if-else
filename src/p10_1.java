import java.util.Locale;
import java.util.Scanner;

public class p10_1 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero inteiro para definir a quantidade dos numeros a serem digitados: ");
        int N = sc.nextInt();

        System.out.println("Numeros entre 10 e 20 estarao no intervalo, numeros fora disso, estarao fora deste intervalo!");

        int intervalo = 0;
        int foraIntervalo = 0;
        for (int i = 0; i<N; i++){
            System.out.println("Digite um numero: ");
            int x = sc.nextInt();
            if (x >= 10 && x <= 20){
                intervalo += 1;
            }
            else {
                foraIntervalo += 1;
            }
        }

        System.out.printf("%nEsses sao os resultados dos numero inteiros fora do intervalo: %d%n" +
                "Esses sao os resultados dos numeros inteiros dentro do intervalo: %d%n", foraIntervalo,intervalo );

        sc.close();
    }
}