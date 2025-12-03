import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Desafio1 {

    public static List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

    public static void lista(){
        System.out.println(numeros);
    }

    public static void listaEmOrdemNumerica(){
        List<Integer> listaOrdenada = numeros;
        //Collections.sort(listaOrdenada);
        //listaOrdenada.sort(Comparator.naturalOrder());
        //listaOrdenada.sort((n1, n2) -> n1.compareTo(n2));
        //listaOrdenada.sort(Integer::compareTo);
        //listaOrdenada.sort((n1, n2) -> Integer.compare(n1, n2));
        //listaOrdenada.sort(Integer::compare);
        //listaOrdenada.sort(Comparator.comparingInt(Integer::intValue));
        listaOrdenada = listaOrdenada.stream().sorted().toList();
        System.out.println(listaOrdenada);
    }

}

class Main{
    public static void main(String[] args) {

        Desafio1.lista();
        Desafio1.listaEmOrdemNumerica();

    }
}