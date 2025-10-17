package desafio.poo;
public class Casa extends Imovel{
    public Casa(String endereco, int numero, Proprietario proprietario){
        super(endereco, numero, proprietario);
    }
    @Override
    public String estaAlugadoMensagem(){
        if(alugado){
            return "Casa alugada";
        } else{
            return "Casa disponível";
        }
    }
}