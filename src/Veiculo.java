abstract class Veiculo {
    double distancia;

    public Veiculo(double distancia){

        if(distancia <1) throw  new IllegalArgumentException("Distância minima é de 1 km");
        this.distancia = distancia;

    }
    protected abstract Double calcularCombustivel();
    protected abstract double calcularTransporte();

    public double obterValorTotal(){
        return (calcularCombustivel() + calcularTransporte()) * distancia;
    }

}
