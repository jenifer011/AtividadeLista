package Trabalho;

import java.util.ArrayList;
import java.util.Scanner;

public class Aluno {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> alunos = new ArrayList<>();
        ArrayList<String> matriculas = new ArrayList<>();
        ArrayList<String> datasAlunos = new ArrayList<>();

        ArrayList<String> professores = new ArrayList<>();
        ArrayList<String> siapes = new ArrayList<>();
        ArrayList<String> disciplinas = new ArrayList<>();
        ArrayList<String> datasProf = new ArrayList<>();
        ArrayList<Integer> cargas = new ArrayList<>();

        int opcao;

        do {
            System.out.println("MENU");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Editar aluno");
            System.out.println("4 - Cadastrar professor");
            System.out.println("5 - Listar professores");
            System.out.println("6 - Editar professor");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {

                System.out.print("Nome do aluno: ");
                String nome = scanner.nextLine();

                System.out.print("Matrícula: ");
                String matricula = scanner.nextLine();

                System.out.print("Data de nascimento: ");
                String data = scanner.nextLine();

                alunos.add(nome);
                matriculas.add(matricula);
                datasAlunos.add(data);

                System.out.println("Aluno cadastrado!");
            }

            else if (opcao == 2) {

                System.out.println("ALUNOS");

                for (int i = 0; i < alunos.size(); i++) {
                    System.out.println("\nCódigo: " + i);
                    System.out.println("Nome: " + alunos.get(i));
                    System.out.println("Matrícula: " + matriculas.get(i));
                    System.out.println("Nascimento: " + datasAlunos.get(i));
                }
            }

            else if (opcao == 3) {

                System.out.println("\nDigite o código do aluno para editar:");

                int i = scanner.nextInt();
                scanner.nextLine();

                if (i >= 0 && i < alunos.size()) {

                    System.out.print("Novo nome: ");
                    alunos.set(i, scanner.nextLine());

                    System.out.print("Nova matrícula: ");
                    matriculas.set(i, scanner.nextLine());

                    System.out.print("Nova data de nascimento: ");
                    datasAlunos.set(i, scanner.nextLine());

                    System.out.println("Aluno atualizado!");
                } else {
                    System.out.println("Aluno não encontrado!");
                }
            }

            else if (opcao == 4) {

                System.out.print("Nome do professor: ");
                String nome = scanner.nextLine();

                System.out.print("SIAPE: ");
                String siape = scanner.nextLine();

                System.out.print("Disciplina: ");
                String disciplina = scanner.nextLine();

                System.out.print("Data de nascimento: ");
                String data = scanner.nextLine();

                System.out.print("Carga horária: ");
                int carga = scanner.nextInt();
                scanner.nextLine();

                professores.add(nome);
                siapes.add(siape);
                disciplinas.add(disciplina);
                datasProf.add(data);
                cargas.add(carga);

                System.out.println("Professor cadastrado!");
            }

            else if (opcao == 5) {

                System.out.println("PROFESSORES");

                for (int i = 0; i < professores.size(); i++) {
                    System.out.println("\nCódigo: " + i);
                    System.out.println("Nome: " + professores.get(i));
                    System.out.println("SIAPE: " + siapes.get(i));
                    System.out.println("Disciplina: " + disciplinas.get(i));
                    System.out.println("Nascimento: " + datasProf.get(i));
                    System.out.println("Carga horária: " + cargas.get(i));
                }
            }

            else if (opcao == 6) {

                System.out.println("\nDigite o código do professor:");

                int i = scanner.nextInt();
                scanner.nextLine();

                if (i >= 0 && i < professores.size()) {

                    System.out.print("Novo nome: ");
                    professores.set(i, scanner.nextLine());

                    System.out.print("Novo SIAPE: ");
                    siapes.set(i, scanner.nextLine());

                    System.out.print("Nova disciplina: ");
                    disciplinas.set(i, scanner.nextLine());

                    System.out.print("Nova data de nascimento: ");
                    datasProf.set(i, scanner.nextLine());

                    System.out.print("Nova carga horária: ");
                    cargas.set(i, scanner.nextInt());
                    scanner.nextLine();

                    System.out.println("Professor atualizado!");
                } else {
                    System.out.println("Professor não encontrado!");
                }
            }

            else if (opcao == 0) {
                System.out.println("Saindo...");
            }

            else {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}