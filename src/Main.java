import modelos.Aluno;
import texts.Menu;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        Aluno aluno = new Aluno(null, null, 0);
        List listaDeAlunos = new LinkedList();
        int opcao = 0;

        System.out.println("""
                *********************************************
                
                * Bem vindo ao Sistema de Gestão de Alunos! *
                
                *********************************************
                """);


        while (true) {
            menu.opcaoMenu();

            switch (menu.opcaoMenu()) {
                case 1:
                    System.out.println("""
                            ***********************
                
                            * Cadastro de Alunos! *
                
                            ***********************
                            """);

                    System.out.println();
                    System.out.print("Digite o nome do aluno: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite a matricula do aluno: ");
                    int matricula = scanner.nextInt();
                    System.out.print("Digite o curso do aluno: ");
                    String curso = scanner.nextLine();

                    aluno = new Aluno(nome, curso, matricula);
                    listaDeAlunos.add(aluno);
                    continue;

                case 2:
                    System.out.println("""
                            ********************
                
                            * Lista de Alunos! *
                
                            ********************
                            """);
                    System.out.println();
                    System.out.println(listaDeAlunos.toString());
                    continue;

                case 3:
                    System.out.println("""
                            *************************
                
                            * Buscar por Matrícula! *
                
                            *************************
                            """);

                    System.out.println();
                    System.out.print("Digite o número da matrícula que você deseja pesquisar: ");
                    int pesquisa = scanner.nextInt();

                    for (Object Pesquisa : listaDeAlunos) {
                        if(aluno.getMatricula() == pesquisa) {
                            System.out.println("Nome: " + aluno.getNome());
                            System.out.println("Curso: " + aluno.getCurso());
                            System.out.println("Matrícula: " + aluno.getMatricula());
                        }
                    }
                    continue;
                case 4:
                    System.out.println("""
                                ******************
                    
                                * Remover Aluno! *
                    
                                ******************
                                """);
                    System.out.println();
                    System.out.print("Digite a matrícula do aluno que você deseja remover: ");
                    int remover = scanner.nextInt();

                    for (Object Remover : listaDeAlunos) {
                        if (aluno.getMatricula() == remover) {
                            System.out.println("Nome: " + aluno.getNome());
                            System.out.println("Curso: " + aluno.getCurso());
                            System.out.println("Matrícula: " + aluno.getMatricula());

                            System.out.println();
                            System.out.println("Você deseja remover esse aluno? sim/nao");
                            String resp = scanner.nextLine();

                            if (resp.equals("sim")) {
                                listaDeAlunos.remove(Remover);
                            } else {
                                System.out.println("Voltando a aplicação");
                            }
                        }

                    }
                    continue;
                case 5:
                    System.out.println("""
                            ***********
                    
                            * Saindo! *
                    
                            ***********
                            """);
                    break;
            }
        }
    }
}