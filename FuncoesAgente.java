import java.util.ArrayList;
import java.util.Scanner;

public class FuncoesAgente {

    public void cadastroAgente(Scanner teclado, ArrayList<Agente> agentes) {
        System.out.println("\n=== CADASTRO DE AGENTE ===");
        
        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        
        System.out.print("CPF: ");
        String cpf = teclado.nextLine();
        
        System.out.print("Senha: ");
        String senha = teclado.nextLine();

        for (int i = 0; i < agentes.size(); i++) {
            if (agentes.get(i).getCpf().equals(cpf)) {
                System.out.println("\nJá existe um agente com esse CPF!");
                return;
            }
        }

        Agente agente = new Agente(nome, cpf, senha);

        agentes.add(agente);

        System.out.println("\nAgente cadastrado com sucesso!");
    }

    public void menuAgente(Scanner teclado, ArrayList<Agente> agentes, ArrayList<Denuncia> denuncias) {
        System.out.println("\n=== LOGIN AGENTE ===");
        
        System.out.print("CPF: ");
        String cpf = teclado.nextLine();
        
        System.out.print("Senha: ");
        String senha = teclado.nextLine();

        for (int i = 0; i < agentes.size(); i++) {
            Agente agenteLogado = agentes.get(i);

            if (agenteLogado.getCpf().equals(cpf) && agenteLogado.getSenha().equals(senha)) {
                System.out.println("\nBem-vindo, Agente " + agenteLogado.getNome() + "!");
                int opcao;

                do {
                    System.out.println("\n--- MENU DO AGENTE ---");
                    System.out.println("1 - Listar denúncias e iniciar atendimento");
                    System.out.println("0 - Sair");
                    System.out.print("Escolha uma opção: ");
                    opcao = FuncoesUser.lerInteiro(teclado);

                    if (opcao == 1) {
                        if (denuncias.isEmpty()) {
                            System.out.println("Nenhuma denúncia cadastrada.");
                        } else {
                            for (int d = 0; d < denuncias.size(); d++) {
                                System.out.println("ID: " + d + " | Local: " + denuncias.get(d).getLocal()
                                        + " | Tipo: " + denuncias.get(d).getTipo()
                                        + " | Status: " + denuncias.get(d).getStatus());
                            }
                            System.out.print("\nDigite o ID para marcar como 'Em atendimento' (ou -1 para voltar): ");
                            int id = FuncoesUser.lerInteiro(teclado);
                            
                            // Valida se o ID existe na lista antes de alterar
                            if (id >= 0 && id < denuncias.size()) {
                                denuncias.get(id).setStatus("Em atendimento");
                                System.out.println("Status atualizado para 'Em atendimento'!");
                            }
                        }
                    }
                } while (opcao != 0);
                return;
            }
        }
        System.out.println("\nCPF ou senha inválidos!");
    }
}