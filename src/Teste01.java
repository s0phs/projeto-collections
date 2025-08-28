import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste01 {

    public static void main(String[] args) {

        List<Aluno> lista = new ArrayList<>();

        lista.add(new Aluno(55000,"Renato Nivaldex","Engenharia"));
        lista.add(new Aluno(55670,"Ismael Ligeirinho","SI"));
        lista.add(new Aluno(58900,"Patrício Árvore Binária","ADM"));
        lista.add(new Aluno(67700,"Ana Maria","SI"));
        lista.add(new Aluno(68900,"Ana Maria","ADM"));

        lista.forEach(aluno -> System.out.println(aluno));

        //deixa em ordem alfabetica e, se tiver dois nomes iguais, usa o nome do curso como parametro
        lista.sort(Comparator.comparing(Aluno::getNome).thenComparing(Aluno::getCurso));

        System.out.println();
        System.out.println("========= Ordem Alfabetica =========");
        lista.forEach(aluno -> System.out.println(aluno));

    }

}
