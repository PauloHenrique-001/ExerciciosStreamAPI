import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Desafio18 {

    //public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
    public static List<Integer> numeros = Arrays.asList(3, 3, 3, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static boolean todosNumerosIguais(){
        return numeros.stream().distinct().count() == 1;
    }

}

class Main18{
    public static void main(String[] args) {
        System.out.println(Desafio18.todosNumerosIguais());
    }
}