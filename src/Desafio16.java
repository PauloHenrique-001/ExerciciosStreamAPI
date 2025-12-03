import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Desafio16 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void paresEImpares(){
        /*System.out.println(numeros.stream().filter(n -> n%2 == 0).toList());
        System.out.println(numeros.stream().filter(n -> n%2 != 0).toList());*/
        Map<Boolean, List<Integer>> paresImpares =
                numeros.stream().collect(Collectors.partitioningBy(n -> n % 2 ==0));

        System.out.println(paresImpares.get(true));
        System.out.println(paresImpares.get(false));
    }

}

class Main16{
    public static void main(String[] args) {
        Desafio16.paresEImpares();
    }
}