import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Desafio8 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void somarDigitosLista(){
        System.out.println(numeros.stream().reduce(0, Integer::sum));
    }

}

class Main8{
    public static void main(String[] args) {
        Desafio8.somarDigitosLista();
    }
}