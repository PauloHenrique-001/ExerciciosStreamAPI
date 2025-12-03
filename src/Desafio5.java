import java.util.Arrays;
import java.util.List;

public class Desafio5 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void mediaMaiores5(){
        double media;
        media = numeros.stream().filter(n -> n > 5).mapToDouble(Integer::doubleValue).average().orElse(0);
        System.out.println(media);
    }

}

class Main5{
    public static void main(String[] args) {
        Desafio5.mediaMaiores5();
    }
}