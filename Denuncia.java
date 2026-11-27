public class Denuncia {
    
    // Atributos privados da denúncia
    private String tipo;
    private String local;
    private String descricao;
    private String cpfUser; // Guarda o CPF de quem denunciou (para não perder o vínculo se mudar o nome)
    private String status;  // Guarda a situação atual (Em análise, Em atendimento, Aprovada, Reprovada)

    // Construtor: cria a denúncia e define o status inicial como "Em análise"
    public Denuncia(String tipo, String local, String descricao, String cpfUser) {
        this.tipo = tipo;
        this.local = local;
        this.descricao = descricao;
        this.cpfUser = cpfUser;
        this.status = "Em análise";
    }

    // Getters para consultar os dados da denúncia
    public String getTipo() { 
        return tipo; 
    }

    public String getLocal() { 
        return local; 
    }

    public String getDescricao() { 
        return descricao; 
    }

    public String getCpfUser() { 
        return cpfUser; 
    }

    public String getStatus() { 
        return status; 
    }

    // Setter para o Agente ou Administrador atualizar o andamento da denúncia
    public void setStatus(String status) { 
        this.status = status; 
    }
}
