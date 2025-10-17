package desafio.poo;
public class Proprietario {
    private String nome;
    private String telefone;
    private String cpf;
    
    public Proprietario(String nome, String telefone, String cpf){
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
    }
    
    //getters e setters
    public String getNome() {return nome;}
    public void setNome(String nome){
        if(nome != null && !nome.isBlank()) 
        this.nome = nome;
    }
    public String getTelefone() {return telefone;}
    public void setTelefone(String telefone){
        if(telefone != null && !telefone.isBlank()) 
        this.telefone = telefone;
    }
    public String getCpf() {return cpf;}
    public void setCpf(String cpf){
        if(cpf != null && !cpf.isBlank()) 
        this.cpf = cpf;
    }
}