package desafio.poo;
public abstract class Imovel {
    protected String endereco;
    protected int numero;
    protected boolean alugado;
    protected Proprietario proprietario;

    public Imovel(String endereco, int numero, Proprietario proprietario){
        this.endereco = endereco;
        this.numero = numero;
        this.proprietario = proprietario;
        this.alugado = false;
    }

    //getters e setters
    public String getEndereco() {return endereco;}
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

    public int getNumero() {return numero;}
    public void setNumero(int numero){
        this.numero = numero;
    }

    public boolean estaAlugado() {return alugado;}
    public void setAlugado(boolean alugado){
        this.alugado = alugado;
    }

    public Proprietario getProprietario() {return proprietario;}
    public void setProprietario(Proprietario proprietario){
        this.proprietario = proprietario;
    }

    public String contatoProprietario(){
        return proprietario.getNome() + " - " + proprietario.getTelefone();
    }

    public int calcularAluguel(int meses){
        return meses * 1000;
    }

    public abstract String estaAlugadoMensagem();
}