public class Bicicleta extends Veiculo{

    protected int passageiro;
    TabelaTaxaVeiculoLeve taxaVeiculoLeve = new TabelaTaxaVeiculoLeve();
    public Bicicleta(double distancia, TabelaTaxaVeiculoLeve taxaVeiculoLeve){
        super(distancia);

        this.passageiro = 1;
        this.taxaVeiculoLeve = taxaVeiculoLeve;
    }


    @Override
    protected Double calcularCombustivel() {
        return 0.0;
    }

    @Override
    protected double calcularTransporte() {
        return taxaVeiculoLeve.obterPorPassageiro(passageiro) - 0.2;
    }
}
