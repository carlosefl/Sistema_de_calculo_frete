import java.util.List;
import java.util.ArrayList;
public static void main(String[] args) {


    TabelaTaxaVeiculoLeve taxaVeiculoLeve = new TabelaTaxaVeiculoLeve();
    TabelaTaxaVeiculoPesado taxaVeiculoPesado = new TabelaTaxaVeiculoPesado();

    Veiculo carro = new Carro(3,2,taxaVeiculoLeve);
    Veiculo caminhao = new Caminhao(25,50,taxaVeiculoPesado);
    Veiculo bicicleta = new Bicicleta(20,taxaVeiculoLeve);

    List<Veiculo> veiculos = new ArrayList<>();
    veiculos.add(carro);
    veiculos.add(caminhao);
    veiculos.add(bicicleta);

    Double precoTotal = 0D;
    for (Veiculo veiculo : veiculos) {
        precoTotal += veiculo.obterValorTotal();
    }

    System.out.println("Preço total: "
            + precoTotal);
}