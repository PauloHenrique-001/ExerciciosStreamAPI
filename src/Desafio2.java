import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;

public class Desafio2 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void somaNumeroParesLista(){
        int soma = 0;
        //soma = numeros.stream().filter(n -> n % 2 == 0).mapToInt(n -> n).sum();
        //soma = numeros.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
        //soma = numeros.stream().filter(n -> n % 2 == 0).reduce(0, (n1, n2) -> n1+n2);
        soma = numeros.stream().filter(n -> n % 2 == 0).reduce(0, Integer::sum);
        System.out.println(soma);
    }

}

class Main2{
    public static void main(String[] args) {

        Desafio2.somaNumeroParesLista();
    }
}