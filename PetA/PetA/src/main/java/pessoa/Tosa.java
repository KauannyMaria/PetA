package pessoa;

import jakarta.persistence.*;

/**
 * ✂️ Classe Tosa
 */
@Entity
@Table(name = "servico_tosa")
public class Tosa implements Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private static final double PRECO = 75.0;
    private static final String NOME = "Tosa";

    public Tosa() {
    }

    @Override
    public String getNome() { return NOME; }
    
    @Override
    public double getPreco() { return PRECO; }
    
    @Override
    public void executarServico(Animal animal) {
        System.out.println(">>> Executando o serviço de '" + NOME + "' no pet " + animal.getNome() + ". Ele está com o pelo aparado!");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}