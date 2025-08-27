package pessoa;

/**
 * 🚿 Interface Servico
 * Define o contrato para os serviços do petshop.
 */
public interface Servico {
    String getNome();
    double getPreco();
    void executarServico(Animal animal);
}