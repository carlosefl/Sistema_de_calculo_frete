# 🚗 Sistema de Cálculo de Tarifas de Veículos

Desafio proposto pela FIAP

Este projeto em **Java** implementa um sistema para calcular tarifas de diferentes tipos de veículos (carro, caminhão e bicicleta) de acordo com a distância percorrida e a tabela de taxas associada.

O projeto utiliza o **padrão de projeto Strategy**, permitindo que diferentes regras de cálculo de tarifas sejam aplicadas sem alterar a lógica principal dos veículos.


---

## 📌 Funcionalidades
- Calcular o valor total da tarifa por veículo.
- Aplicar taxas diferentes para veículos **leves** e **pesados**.
- Adicionar facilmente novos tipos de veículos ou tabelas de taxas.
- Uso de **polimorfismo** para simplificar o código.

---

## 🏗️ Arquitetura (Strategy)

- **TabelaTaxa** → Interface que define o cálculo de tarifa por distância.
- **TabelaTaxaVeiculoLeve** → Implementa a taxa para veículos leves.
- **TabelaTaxaVeiculoPesado** → Implementa a taxa para veículos pesados.
- **Veiculo (abstrato)** → Classe base com atributos comuns (passageiros, distância, taxa).
- **Carro, Caminhao, Bicicleta** → Especializações de `Veiculo` que implementam suas regras específicas.

📊 Diagrama UML simplificado:

```
        TabelaTaxa (interface)
        /                \
TabelaTaxaVeiculoLeve   TabelaTaxaVeiculoPesado

       Veiculo (abstract)
        /    |     \
     Carro Caminhao Bicicleta
```

---

## ⚙️ Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/nome-do-repo.git
   cd nome-do-repo
   ```

2. Compile o projeto:
   ```bash
   javac *.java
   ```

3. Execute:
   ```bash
   java Main
   ```

---


## 🚀 Tecnologias utilizadas
- Java 17+
- Padrão Strategy
- Programação Orientada a Objetos (POO)

---


## 👨‍💻 Autor
Projeto desenvolvido por **Carlos Eduardo**.
