public class Usuario {
    
    // Atributos privados (Encapsulamento: protege os dados para só serem acessados via métodos)
    private String nome;
    private String cpf;
    private String senha;

    // Construtor: usado para criar um novo objeto Usuario na memória com seus dados iniciais
    public Usuario(String nome, String cpf, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
    }

    // Métodos Getters: servem para ler os valores dos atributos privados
    public String getNome() { 
        return nome; 
    }

    public String getCpf() { 
        return cpf; 
    }

    public String getSenha() { 
        return senha; 
    }

    // Métodos Setters: servem para alterar nome e senha quando o usuário edita o perfil
    public void setNome(String nome) { 
        this.nome = nome; 
    }

    public void setSenha(String senha) { 
        this.senha = senha; 
    }
}