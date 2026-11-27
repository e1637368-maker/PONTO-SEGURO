import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Scanner para ler o que o usuário digita no teclado
        Scanner teclado = new Scanner(System.in);

        // Instancia as classes que contêm os métodos de cada perfil
        FuncoesUser funcoesUser = new FuncoesUser();
        FuncoesAgente funcoesAgente = new FuncoesAgente();
        FuncoesAdm funcoesAdm = new FuncoesAdm();

        // Cria as listas dinâmicas (ArrayList) que guardam os dados enquanto o programa roda
        ArrayList<Usuario> usuarios = new ArrayList<>();
        ArrayList<Agente> agentes = new ArrayList<>();
        ArrayList<Administrador> administradores = new ArrayList<>();
        ArrayList<Denuncia> denuncias = new ArrayList<>();

        int opcao;

        // Loop principal do sistema
        do {
            System.out.println("\n================================");
            System.out.println("          PONTO SEGURO");
            System.out.println("================================");
            System.out.println("1 - Menu do Usuário");
            System.out.println("2 - Menu do Agente");
            System.out.println("3 - Menu do Administrador");
            System.out.println("0 - Sair do programa");
            System.out.println("================================");
            System.out.print("Escolha uma opção: ");

            opcao = FuncoesUser.lerInteiro(teclado);

            // Direciona para o perfil escolhido
            switch (opcao) {
                case 1:
                    System.out.println("\n1 - Realizar Cadastro | 2 - Fazer Login");
                    int opUser = FuncoesUser.lerInteiro(teclado);

                    if (opUser == 1) {
                        funcoesUser.cadastroUsuario(teclado, usuarios);
                    }
                    else if (opUser == 2) {    
                        funcoesUser.menuUsuario(teclado, usuarios, denuncias);
                    }
                    else {
                        System.out.println("Opção inválida!");
                    }
                    break;

                case 2:
                    System.out.println("\n1 - Realizar Cadastro | 2 - Fazer Login");
                    int opAgente = FuncoesUser.lerInteiro(teclado);

                    if (opAgente == 1) {
                        funcoesAgente.cadastroAgente(teclado, agentes);
                    }
                    else if (opAgente == 2) {
                        funcoesAgente.menuAgente(teclado, agentes, denuncias);
                    }
                    else {
                        System.out.println("Opção inválida!");
                    }
                    break;

                case 3:
                    System.out.println("\n1 - Realizar Cadastro | 2 - Fazer Login");
                    int opAdm = FuncoesUser.lerInteiro(teclado);

                    if (opAdm == 1) {
                        funcoesAdm.cadastroAdm(teclado, administradores);
                    }
                    else if (opAdm == 2) {
                        funcoesAdm.menuAdm(teclado, administradores, usuarios, denuncias);
                    }
                    else {
                        System.out.println("Opção inválida!");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente!");
            }
        } while (opcao != 0);

        teclado.close();
    }
}