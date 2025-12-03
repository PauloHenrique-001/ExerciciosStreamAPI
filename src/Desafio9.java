import java.util.Arrays;
import java.util.List;

public class Desafio9 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static boolean todoNumerosDiferentes(){
        return numeros.stream().distinct().toList().equals(numeros);
    }

}

class Main9{
    public static void main(String[] args) {
        System.out.println(Desafio9.todoNumerosDiferentes());
    }
}