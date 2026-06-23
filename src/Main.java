import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<Pessoa> pessoas = new HashSet<>();

        pessoas.add(new Pessoa("Fernanda", 30));
        pessoas.add(new Pessoa("João", 25));
        pessoas.add(new Pessoa("Maria", 40));
        pessoas.add(new Pessoa("Fernanda", 30));
        pessoas.add(new Pessoa("João", 25));
        pessoas.add(new Pessoa("Carlos", 35));

        System.out.println("Quantidade de pessoas no conjunto: "
                + pessoas.size());

        System.out.println("\nPessoas cadastradas:");

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        System.out.println("\nExplicação:");
        System.out.println(
                "O HashSet não permite elementos duplicados. " +
                        "Como a classe Pessoa sobrescreveu os métodos " +
                        "equals() e hashCode(), duas pessoas com o mesmo " +
                        "nome e idade são consideradas iguais. " +
                        "Por isso, os objetos repetidos não foram adicionados " +
                        "ao conjunto."
        );
    }
}