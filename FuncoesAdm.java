import java.util.ArrayList;
import java.util.Scanner;

public class FuncoesAdm {

    public void cadastroAdm(Scanner teclado, ArrayList<Administrador> administradores) {
        System.out.println("\n=== CADASTRO DE ADMINISTRADOR ===");

        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        
        System.out.print("CPF: ");
        String cpf = teclado.nextLine();
        
        System.out.print("Senha: ");
        String senha = teclado.nextLine();

        for (int i = 0; i < administradores.size(); i++) {
            if (administradores.get(i).getCpf().equals(cpf)) {
                System.out.println("\nJá existe um administrador com esse CPF!");
                return;
            }
        }

        Administrador administrador = new Administrador(nome, cpf, senha);

        administradores.add(administrador);

        System.out.println("\nAdministrador cadastrado com sucesso!");
    }

    public void menuAdm(Scanner teclado, ArrayList<Administrador> administradores, ArrayList<Usuario> usuarios, ArrayList<Denuncia> denuncias) {
        System.out.println("\n=== LOGIN ADMINISTRADOR ===");

        System.out.print("CPF: ");
        String cpfadm = teclado.nextLine();
        
        System.out.print("Senha: ");
        String senhaadm = teclado.nextLine();

        for (int i = 0; i < administradores.size(); i++) {
            Administrador admLogado = administradores.get(i);

            if (admLogado.getCpf().equals(cpfadm) && admLogado.getSenha().equals(senhaadm)) {
                System.out.println("\nBem-vindo, Adm " + admLogado.getNome() + "!");
                int opcao;

                do {
                    System.out.println("\n--- MENU DO ADMINISTRADOR ---");
                    System.out.println("1 - Avaliar Denúncias (Aprovar / Reprovar)");
                    System.out.println("2 - Gerenciar Usuários (Listar / Excluir)");
                    System.out.println("3 - Editar meu perfil");
                    System.out.println("0 - Sair");
                    System.out.print("Escolha uma opção: ");
                    opcao = FuncoesUser.lerInteiro(teclado);

                    switch (opcao) {
                        case 1:
                            if (denuncias.isEmpty()) {
                                System.out.println("Nenhuma denúncia cadastrada.");

                            } else {
                                for (int d = 0; d < denuncias.size(); d++) {
                                    System.out.println("ID: " + d + " | Tipo: " + denuncias.get(d).getTipo()
                                            + " | Local: " + denuncias.get(d).getLocal()
                                            + " | Status: " + denuncias.get(d).getStatus());
                                }
                                System.out.print("\nDigite o ID da denúncia para avaliar: ");
                                int id = FuncoesUser.lerInteiro(teclado);

                                if (id >= 0 && id < denuncias.size()) {
                                    System.out.println("1 - Aprovar | 2 - Reprovar");
                                    int decisao = FuncoesUser.lerInteiro(teclado);
                                    
                                    if (decisao == 1) {
                                        denuncias.get(id).setStatus("Aprovada");
                                        System.out.println("Denúncia aprovada!");

                                    } else if (decisao == 2) {
                                        denuncias.get(id).setStatus("Reprovada");
                                        System.out.println("Denúncia reprovada!");

                                    }
                                } else {
                                    System.out.println("ID inválido!");
                                }
                            }
                            break;

                        case 2:
                            if (usuarios.isEmpty()) {
                                System.out.println("Nenhum usuário cadastrado.");
                            } else {
                                // Lista todos os cidadãos cadastrados
                                for (int u = 0; u < usuarios.size(); u++) {
                                    System.out.println("ID: " + u + " | Nome: " + usuarios.get(u).getNome() + " | CPF: " + usuarios.get(u).getCpf());
                                }
                                System.out.print("Deseja remover algum usuário? (1 - Sim / 2 - Não): ");
                                
                                if (FuncoesUser.lerInteiro(teclado) == 1) {
                                    System.out.print("Digite o ID do usuário: ");
                                    int idUser = FuncoesUser.lerInteiro(teclado);

                                    if (idUser >= 0 && idUser < usuarios.size()) {
                                        usuarios.remove(idUser);
                                        System.out.println("Usuário removido!");
                                    } else {
                                        System.out.println("ID inválido!");
                                    }
                                }
                            }
                            break;

                        case 3:
                            System.out.print("Novo nome: ");
                            admLogado.setNome(teclado.nextLine());
                            System.out.println("Nome atualizado!");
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
        System.out.println("\nCPF ou senha inválidos!");
    }
}