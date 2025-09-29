public class Caminhao extends Veiculo{

    protected double peso;
    TabelaTaxaVeiculoPesado taxaVeiculoPesado = new TabelaTaxaVeiculoPesado();

    public Caminhao(double distacia, double peso, TabelaTaxaVeiculoPesado taxaVeiculoPesado ){
        super(distacia);
        if (peso < 1 || peso > 300){
            throw new IllegalArgumentException("O peso deve ser no minimo 1 kg  e no maximo 300 kg");
        }
        this.peso = peso;
        this.taxaVeiculoPesado= taxaVeiculoPesado;
    }




    @Override
    protected Double calcularCombustivel() {
        if (distancia < 100){
            return taxaVeiculoPesado.obterPorDistanciaEmQuilometros(distancia) + 0.3;
        }
        return taxaVeiculoPesado.obterPorDistanciaEmQuilometros(distancia);
    }

    @Override
    protected double calcularTransporte() {
        if(peso < 50){
          return taxaVeiculoPesado.obterPorPesoEmQuilo(peso) + 0.2;
        }
       return taxaVeiculoPesado.obterPorPesoEmQuilo(peso);
    }
}
