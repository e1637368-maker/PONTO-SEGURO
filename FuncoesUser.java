import java.util.ArrayList;
import java.util.Scanner;

public class FuncoesUser {

    // Método para cadastrar um novo usuário na lista
    public void cadastroUsuario(Scanner teclado, ArrayList<Usuario> usuarios) {
        System.out.println("\n=== CADASTRO DE USUÁRIO ===");
        
        System.out.print("Digite o seu nome: ");
        String nome = teclado.nextLine();
        
        System.out.print("Digite seu CPF: ");
        String cpf = teclado.nextLine();
        
        System.out.print("Digite sua senha: ");
        String senha = teclado.nextLine();

        // Laço 'for' percorre a lista para verificar se o CPF já foi cadastrado antes
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getCpf().equals(cpf)) {
                System.out.println("\nJá existe um usuário com esse CPF!");
                return; // Encerra o método sem cadastrar duplicado
            }
        }

        // Instancia (cria) o objeto Usuario e adiciona no ArrayList

        Usuario usuario = new Usuario(nome, cpf, senha);

        usuarios.add(usuario);

        System.out.println("\nCadastro realizado com sucesso!");
    }

    // Método de login e menu interno do Usuário
    public void menuUsuario(Scanner teclado, ArrayList<Usuario> usuarios, ArrayList<Denuncia> denuncias) {
        System.out.println("\n=== LOGIN USUÁRIO ===");

        System.out.print("Digite seu CPF: ");
        String cpf = teclado.nextLine();
        
        System.out.print("Digite sua senha: ");
        String senha = teclado.nextLine();

        // Procura na lista um usuário com CPF e senha iguais aos digitados
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario userLogado = usuarios.get(i);

            if (userLogado.getCpf().equals(cpf) && userLogado.getSenha().equals(senha)) {
                System.out.println("\nBem-vindo(a), " + userLogado.getNome() + "!");
                int opcao;

                // Laço 'do-while' mantém o menu aberto até o usuário digitar 0 para sair
                do {
                    System.out.println("\n--- MENU DO USUÁRIO ---");
                    System.out.println("1 - Fazer denúncia");
                    System.out.println("2 - Minhas denúncias (Acompanhar / Excluir)");
                    System.out.println("3 - Ver locais denunciados");
                    System.out.println("4 - Editar perfil");
                    System.out.println("0 - Sair do perfil");
                    System.out.print("Escolha uma opção: ");

                    opcao = lerInteiro(teclado);

                    // Estrutura 'switch' escolhe o que executar conforme a opção digitada
                    switch (opcao) {
                        case 1:
                            System.out.print("Tipo da denúncia: ");
                            String tipo = teclado.nextLine();

                            System.out.print("Local: ");
                            String local = teclado.nextLine();
                            
                            System.out.print("Descrição: ");
                            String descricao = teclado.nextLine();

                            // Cria a denúncia vinculada ao CPF do usuário logado
                            denuncias.add(new Denuncia(tipo, local, descricao, userLogado.getCpf()));
                            System.out.println("\nDenúncia cadastrada com sucesso!");
                            break;

                        case 2:
                            boolean temDenuncia = false;
                            System.out.println("\n--- MINHAS DENÚNCIAS ---");
                            
                            // Lista apenas as denúncias que pertencem ao CPF do usuário logado
                            for (int d = 0; d < denuncias.size(); d++) {
                                if (denuncias.get(d).getCpfUser().equals(userLogado.getCpf())) {
                                    temDenuncia = true;
                                    System.out.println("ID: " + d + " | Tipo: " + denuncias.get(d).getTipo()
                                            + " | Local: " + denuncias.get(d).getLocal()
                                            + " | Status: " + denuncias.get(d).getStatus());
                                }
                            }

                            if (temDenuncia == false) {
                                System.out.println("Você ainda não fez nenhuma denúncia.");
                            } else {
                                System.out.print("\nDeseja excluir alguma denúncia? (1 - Sim / 2 - Não): ");
                                int resp = lerInteiro(teclado);
                                if (resp == 1) {
                                    System.out.print("Digite o ID da denúncia: ");
                                    int id = lerInteiro(teclado);
                                    
                                    // Valida se o ID existe e se a denúncia realmente é desse usuário
                                    if (id >= 0 && id < denuncias.size() && denuncias.get(id).getCpfUser().equals(userLogado.getCpf())) {
                                        denuncias.remove(id);
                                        System.out.println("Denúncia excluída com sucesso!");
                                    } else {
                                        System.out.println("ID inválido ou não pertence a você!");
                                    }
                                }
                            }
                            break;

                        case 3:
                            System.out.println("\n--- LOCAIS DENUNCIADOS ---");

                            //Verifica se o ArrayList denuncias está vazio
                            if (denuncias.isEmpty()) {
                                System.out.println("Nenhuma denúncia registrada.");
                            } else {

                                // Mostra todas as denúncias cadastradas no sistema
                                for (int d = 0; d < denuncias.size(); d++) {
                                    System.out.println("- " + denuncias.get(d).getLocal() + " (" + denuncias.get(d).getTipo() + ") - Status: " + denuncias.get(d).getStatus());
                                }
                            }
                            break;

                        case 4:
                            System.out.println("1 - Alterar Nome | 2 - Alterar Senha");
                            int opEdit = lerInteiro(teclado);
                            if (opEdit == 1) {

                                System.out.print("Novo nome: ");
                                userLogado.setNome(teclado.nextLine());

                                System.out.println("Nome alterado!");
                            } else if (opEdit == 2) {

                                System.out.print("Nova senha: ");
                                userLogado.setSenha(teclado.nextLine());
                                
                                System.out.println("Senha alterada!");
                            }
                            break;

                        case 0:
                            System.out.println("Saindo...");
                            break;

                        default:
                            System.out.println("Opção inválida!");
                    }
                } while (opcao != 0);
                return;
            }
        }
        System.out.println("\nCPF ou senha incorretos!");
    }

    // Método auxiliar: lê o texto digitado e converte para número inteiro.
    // Se o usuário digitar uma letra por engano, evita que o programa trave e retorna -1.
    public static int lerInteiro(Scanner teclado) {
        try {
            return Integer.parseInt(teclado.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }
}