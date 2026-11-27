public class Administrador {
    
    // Atributos privados (Encapsulamento)
    private String nome;
    private String cpf;
    private String senha;

    // Construtor: cria o objeto Administrador
    public Administrador(String nome, String cpf, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
    }

    // Getters e Setters
    public String getNome() { 
        return nome; 
    }

    public String getCpf() { 
        return cpf; 
    }

    public String getSenha() { 
        return senha; 
    }

    public void setNome(String nome) { 
        this.nome = nome; 
    }

    public void setSenha(String senha) { 
        this.senha = senha; 
    }
}