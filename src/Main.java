import modelos.Aluno;
import texts.Menu;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();

        List<Aluno> listaDeAlunos = new LinkedList();
        int opcao = 0;

        System.out.println("""
                *********************************************
                
                * Bem vindo ao Sistema de Gestão de Alunos! *
                
                *********************************************
                """);

        boolean menuMain = true;
        while (menuMain) {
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
                    scanner.nextLine();

                    System.out.print("Digite o curso do aluno: ");
                    String curso = scanner.nextLine();

                    Aluno aluno = new Aluno(nome, matricula, curso);
                    listaDeAlunos.add(aluno);
                    System.out.println("Aluno adicionado com sucesso!");
                    System.out.println();
                    continue;

                case 2:
                    System.out.println("""
                            ********************
                
                            * Lista de Alunos! *
                
                            ********************
                            """);
                    System.out.println();
                    for (Aluno a : listaDeAlunos) {
                        System.out.println("Aluno: "+a.getNome());
                        System.out.println("Curso: "+a.getCurso());
                        System.out.println("Matrícula: "+a.getMatricula());
                        System.out.println();
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("""
                            *************************
                
                            * Buscar por Matrícula! *
                
                            *************************
                            """);

                    System.out.println();
                    System.out.print("Digite o número da matrícula que você deseja pesquisar: ");
                    int pesquisa = scanner.nextInt();

                    boolean encontrado = false;
                    for (Aluno a: listaDeAlunos) {
                        if(a.getMatricula() == pesquisa) {
                            System.out.println("Nome: " + a.getNome());
                            System.out.println("Curso: " + a.getCurso());
                            System.out.println("Matrícula: " + a.getMatricula());
                            System.out.println();
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Aluno não encontrado!");
                        System.out.println();
                    }
                    break;
                case 4:
                    System.out.println("""
                                ******************
                    
                                * Remover Aluno! *
                    
                                ******************
                                """);
                    System.out.println();
                    System.out.print("Digite a matrícula do aluno que você deseja remover: ");
                    int remover = scanner.nextInt();
                    scanner.nextLine();

                    Aluno alunoRemover = null;
                    for (Aluno a : listaDeAlunos) {
                        if (a.getMatricula() == remover) {
                            System.out.println("Nome: " + a.getNome());
                            System.out.println("Curso: " + a.getCurso());
                            System.out.println("Matrícula: " + a.getMatricula());

                            System.out.println();
                            System.out.println("Você deseja remover esse aluno? sim/nao");
                            String resp = scanner.nextLine();

                            if (resp.equalsIgnoreCase("sim")) {
                                alunoRemover = a;
                            }
                            break;
                        }

                    }
                    if (alunoRemover != null) {
                        listaDeAlunos.remove(alunoRemover);
                        System.out.println("Aluno Removido Com Sucesso!");
                        System.out.println();
                    } else {
                        System.out.println("Nenhum aluno removido!");
                    }
                    break;
                case 5:
                    System.out.println("""
                            ***********
                    
                            * Saindo! *
                    
                            ***********
                            """);
                    menuMain = false;
                    break;
            }
        }
    }
}