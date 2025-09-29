public class Carro extends Veiculo {


    private int passageiro;
    TabelaTaxaVeiculoLeve taxaVeiculoLeve = new  TabelaTaxaVeiculoLeve();

    public Carro(int passageiro,double distancia ,  TabelaTaxaVeiculoLeve taxaVeiculoLeve){
        super(distancia);
        if(passageiro < 1 || passageiro > 4 ) {
           throw new IllegalArgumentException("Carro deve obrigatoriamente ter de 1 a 4 passageiros");
       }
       this.passageiro = passageiro;
       this.taxaVeiculoLeve = taxaVeiculoLeve;


    }
    @Override
    protected Double calcularCombustivel() {
        return taxaVeiculoLeve.obterPorDistanciaEmQuilometros(distancia);
    }

    @Override
    protected double calcularTransporte() {
        return taxaVeiculoLeve.obterPorPassageiro(passageiro);
    }
}
