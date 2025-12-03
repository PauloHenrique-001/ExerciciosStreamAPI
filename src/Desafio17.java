import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Desafio17 {
    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void numerosPrimos(){
        System.out.println(numeros.stream().filter(n -> n>1 && (n == 2 || n == 3 || n % 2 != 0) &&
                IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(i -> n % i == 0)).toList());
    }

}

class Main17{
    public static void main(String[] args) {
        Desafio17.numerosPrimos();
    }
}