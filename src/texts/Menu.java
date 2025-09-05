package texts;

import java.util.Scanner;

public class Menu {
    public int opcaoMenu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("O que você deseja fazer? ");
        int opcao;

        System.out.println("""
                1 - Cadastrar aluno
                2 - Listar alunos cadastrados
                3 - Buscar aluno por matrícula
                4 - Remover aluno
                5 - Sair
                """);


        opcao = scanner.nextInt();

        if (opcao < 1 || opcao > 5) {
            while (opcao < 1 || opcao > 5) {
                System.out.println("Operação não reconhecida. Tente novamente!");

                System.out.println("""
                1 - Cadastrar aluno
                2 - Listar alunos cadastrados
                3 - Buscar aluno por matrícula
                4 - Remover aluno
                5 - Sair
                """);

                opcao = scanner.nextInt();

                if (opcao > 0 && opcao <= 5) {
                    break;
                }
            }

        }

        return opcao;
    }
}
