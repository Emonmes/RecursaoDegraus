import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Map< Integer, Integer> memo = new HashMap<>();

    public static int contarFormas(int n){

        if (n== 0) return 1;
        if (n < 0) return 0;
        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        int resultado = contarFormas(n - 1) + contarFormas(n - 2);
        memo.put(n, resultado);

        return resultado;
    }

    public static void main (String [] args){



        Scanner sc = new Scanner(System.in);
        System.out.println("Digite quantos degraus tem a escada:");
        int numeroDegraus = sc.nextInt();

        int formas = contarFormas(numeroDegraus);




        System.out.println( formas + " Jeitos para subir em uma escada de " + numeroDegraus + " degraus ");


        }

    }

