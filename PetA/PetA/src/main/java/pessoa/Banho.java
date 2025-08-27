package pessoa;

import jakarta.persistence.*;

/**
 * 🛁 Classe Banho
 */
@Entity
@Table(name = "servico_banho")
public class Banho implements Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private static final double PRECO = 50.0;
    private static final String NOME = "Banho";

    public Banho() {
    }

    @Override
    public String getNome() { return NOME; }
    
    @Override
    public double getPreco() { return PRECO; }
    
    @Override
    public void executarServico(Animal animal) {
        System.out.println(">>> Executando o serviço de '" + NOME + "' no pet " + animal.getNome() + ". Ele está limpinho!");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}