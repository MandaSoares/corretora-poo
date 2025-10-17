package desafio.poo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        List<Imovel> imoveis = new ArrayList<>();

       while (true) {
            System.out.println("1 - Cadastrar Casa");
            System.out.println("2 - Cadastrar Apartamento");
            System.out.println("3 - Listar Imóveis");
            System.out.println("4 - Alugar/Disponibilizar Imóvel");
            System.out.println("5 - Calcular valor do aluguel");
            System.out.println("6 - Deletar Imóvel");
            System.out.println("7 - Sair");
            System.out.print("Escolha: ");
            int opcao = in.nextInt();
            in.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Endereço: ");
                    String endereco = in.nextLine();
                    System.out.print("Número: ");
                    int numero = in.nextInt(); in.nextLine();
                    System.out.print("Nome do proprietário: ");
                    String nome = in.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = in.nextLine();
                    System.out.print("CPF: ");
                    String cpf = in.nextLine();
                    Proprietario p = new Proprietario(nome, telefone, cpf);
                    imoveis.add(new Casa(endereco, numero, p));
                    System.out.println("Casa cadastrada com sucesso!");
                }
                case 2 -> {
                    System.out.print("Endereço: ");
                    String endereco = in.nextLine();
                    System.out.print("Número: ");
                    int numero = in.nextInt(); in.nextLine();
                    System.out.print("Nome do proprietário: ");
                    String nome = in.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = in.nextLine();
                    System.out.print("CPF: ");
                    String cpf = in.nextLine();
                    Proprietario p = new Proprietario(nome, telefone, cpf);
                    imoveis.add(new Apartamento(endereco, numero, p));
                    System.out.println("Apartamento cadastrado com sucesso!");
                }
                case 3 -> {
                    if (imoveis.isEmpty()) {
                        System.out.println("Nenhum imóvel cadastrado.");
                    } else {
                        for (int i = 0; i < imoveis.size(); i++) {
                            Imovel im = imoveis.get(i);
                            System.out.println((i + 1) + " - " + im.getEndereco() + ", nº " + im.getNumero());
                            System.out.println("   " + im.estaAlugadoMensagem());
                        }
                    }
                }
                case 4 -> {
                    if (imoveis.isEmpty()) {
                        System.out.println("Nenhum imóvel cadastrado.");
                        break;
                    }
                    System.out.print("Número do imóvel na lista: ");
                    int i = in.nextInt(); in.nextLine();
                    if (i > 0 && i <= imoveis.size()) {
                        Imovel im = imoveis.get(i - 1);
                        im.setAlugado(!im.estaAlugado());
                        System.out.println(im.estaAlugadoMensagem());
                    } else {
                        System.out.println("Imóvel inválido.");
                    }
                }
                case 5 -> {
                    if (imoveis.isEmpty()) {
                        System.out.println("Nenhum imóvel cadastrado.");
                        break;
                    }
                    System.out.print("Número do imóvel na lista: ");
                    int i = in.nextInt();
                    System.out.print("Número de meses: ");
                    int meses = in.nextInt();
                    if (i > 0 && i <= imoveis.size()) {
                        Imovel im = imoveis.get(i - 1);
                        System.out.println("Valor total: R$" + im.calcularAluguel(meses));
                    } else {
                        System.out.println("Imóvel inválido.");
                    }
                }
                case 6 -> {
                    if (imoveis.isEmpty()) {
                        System.out.println("Nenhum imóvel cadastrado.");
                        break;
                    }
                    System.out.print("Número do imóvel na lista: ");
                    int i = in.nextInt();
                    if (i > 0 && i <= imoveis.size()) {
                        imoveis.remove(i - 1);
                        System.out.println("Imóvel removido.");
                    } else {
                        System.out.println("Imóvel inválido.");
                    }
                }
                case 7 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}