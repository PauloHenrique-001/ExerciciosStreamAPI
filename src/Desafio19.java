import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio19 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 45, 5, 4, 3, 15, 30);

    public static void lista(){
        System.out.println(numeros);
    }

    public static Integer somaDivisiveis3E5(){
        //return numeros.stream().filter(n -> n % 3 == 0 && n % 5 == 0).reduce(Integer::sum).orElse(0);
        return numeros.stream().filter(n -> n % 3 == 0 && n % 5 == 0).mapToInt(Integer::intValue).sum();
    }

}

class Main19{
    public static void main(String[] args) {
        System.out.println(Desafio19.somaDivisiveis3E5());
    }
}