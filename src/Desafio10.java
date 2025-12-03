import java.util.Arrays;
import java.util.List;

public class Desafio10 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void valoresImparesMultiplosDe3Ou5(){
        System.out.println(numeros.stream().filter(n-> n % 2 != 0 && (n % 3 == 0 || n % 5 == 0)).toList());
    }

}

class Main10{
    public static void main(String[] args) {
        Desafio10.valoresImparesMultiplosDe3Ou5();
    }
}