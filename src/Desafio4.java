import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Desafio4 {

    public static List<Integer> numeros = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3));

    public static void lista(){
        System.out.println(numeros);
    }

    public static void removerTodosValoresImpares(){
        numeros.removeIf(n -> n % 2 != 0);
    }

}

class Main4{
    public static void main(String[] args) {
        Desafio4.removerTodosValoresImpares();
        Desafio4.lista();
    }
}