public class Main {
    public static void main(String[] args) {
        Veiculo[] veiculos = new Veiculo[4];

        veiculos[0] = new Carro("Toyota", "Corolla", 4);
        veiculos[1] = new Moto("Honda", "CB500", 500);
        veiculos[2] = new Carro("Fiat", "Uno", 2);
        veiculos[3] = new Moto("Yamaha", "MT-03", 321);

        for (Veiculo v : veiculos) {
            System.out.println("=== Informações do Veículo ===");
            v.exibirInfo();
            System.out.println();
        }
    }
}
