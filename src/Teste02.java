import java.util.HashSet;
import java.util.Set;

public class Teste02 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();

        lista.add(new Aluno(55000,"Renato Nivaldex","Engenharia"));
        lista.add(new Aluno(55670,"Ismael Ligeirinho","SI"));
        lista.add(new Aluno(58900,"Patrício Árvore Binária","ADM"));
        lista.add(new Aluno(67700,"Ana Maria","SI"));
        lista.add(new Aluno(68900,"Ana Maria","ADM"));
        lista.add(new Aluno(55000,"Carla","Engenharia"));


        lista.forEach(aluno -> System.out.println(aluno));

    }
}
