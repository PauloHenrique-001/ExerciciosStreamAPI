import java.util.Arrays;
import java.util.List;

public class Desafio7 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void segundoMaiorNumero(){
        System.out.println(numeros.stream().distinct().sorted().toList().reversed().stream()
                .skip(1).findFirst().orElse(0));
    }

}

class Main7{
    public static void main(String[] args) {
        Desafio7.segundoMaiorNumero();
    }
}