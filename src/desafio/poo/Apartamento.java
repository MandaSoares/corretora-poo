package desafio.poo;
public class Apartamento extends Imovel{
    public Apartamento(String endereco, int numero, Proprietario proprietario){
        super(endereco, numero, proprietario);
    }

    @Override
    public String estaAlugadoMensagem(){
        if(alugado){
            return "Apartamento número" + numero + "está alugado";
        }else{
            return "Apartamento número"+ numero + "está disponível";
        }
    }
}