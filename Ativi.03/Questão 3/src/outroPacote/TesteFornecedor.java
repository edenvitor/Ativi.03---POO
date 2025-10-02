import outroPacote.Fornecedor;

public class TesteFornecedor {
    public static void main(String[] args) {

        Fornecedor fornecedor = new Fornecedor(
            "João da Silva", 
            "Rua das Flores, 123", 
            "(11) 99999-8888", 
            10000.0, 
            2500.0
        );

        System.out.println("Nome: " + fornecedor.getNome());
        System.out.println("Endereço: " + fornecedor.getEndereco());
        System.out.println("Telefone: " + fornecedor.getTelefone());

        System.out.println("Crédito: R$ " + fornecedor.getValorCredito());
        System.out.println("Dívida: R$ " + fornecedor.getValorDivida());
        System.out.println("Saldo disponível: R$ " + fornecedor.obterSaldo());
    }
}
