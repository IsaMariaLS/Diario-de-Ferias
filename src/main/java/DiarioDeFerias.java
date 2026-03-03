import java.util.InputMismatchException;
import java.util.Scanner;

public class DiarioDeFerias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MeuDiarioDeFerias meuDiario = new MeuDiarioDeFerias();
        int opcao = -1;

        while (opcao != 0) {
            try {
                System.out.println("\n--- MENU DIÁRIO DE FÉRIAS ---");
                System.out.println("1 - Adicionar Atividade");
                System.out.println("2 - Listar Todas");
                System.out.println("3 - Pesquisar por Tag");
                System.out.println("4 - Listar por Nota (Maior p/ Menor)");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                opcao = sc.nextInt();
                sc.nextLine();
                switch (opcao) {
                    case 1:
                        System.out.print("Tag: ");
                        String tag = sc.nextLine();
                        System.out.print("Descrição: ");
                        String desc = sc.nextLine();

                        double nota = -1;
                        while (nota < 0 || nota > 10) {
                            System.out.print("Nota (0-10): ");
                            nota = sc.nextDouble();
                            sc.nextLine();
                            if (nota < 0 || nota > 10) System.out.println("Nota inválida!");
                        }
                        meuDiario.adicionarAtividades(new AtividadeDeFerias(tag, desc, nota));
                        break;
                    case 2:
                        meuDiario.listarTodasAtividas();
                        break;
                    case 3:
                        System.out.print("Tag para busca: ");
                        String busca = sc.nextLine();
                        meuDiario.pesquisarPorTag(busca);
                        break;
                    case 4:
                        meuDiario.listarOrdenadoPorNota();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inexistente!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida! Digite apenas números.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}