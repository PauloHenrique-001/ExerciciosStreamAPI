import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio11 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void somaDosQuadrados(){
        //System.out.println(numeros.stream().reduce(0, (n1, n2) -> n1 + (n2*n2)));
        System.out.println(numeros.stream().reduce((n1, n2) -> n1 + (n2*n2)).orElse(0));
    }

}

class Main11{
    public static void main(String[] args) {
        Desafio11.somaDosQuadrados();
    }
}