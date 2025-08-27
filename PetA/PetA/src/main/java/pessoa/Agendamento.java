package pessoa;

import jakarta.persistence.*;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * 🗓️ Classe Agendamento
 * Conecta Cliente, Animal e Serviço.
 */
@Entity
@Table(name = "agendamento")
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
    
    @ManyToOne
    @JoinColumn(name = "animal_id")
    private Animal animal;
    
    @ManyToOne
    @JoinColumn(name = "banho_id")
    private Banho banho;
    
    @ManyToOne
    @JoinColumn(name = "tosa_id")
    private Tosa tosa;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_agendamento")
    private Date data;

    public Agendamento() {
    }

    public Agendamento(Cliente cliente, Animal animal, Banho banho, Date data) {
        this.cliente = cliente;
        this.animal = animal;
        this.banho = banho;
        this.data = data;
    }

    public Agendamento(Cliente cliente, Animal animal, Tosa tosa, Date data) {
        this.cliente = cliente;
        this.animal = animal;
        this.tosa = tosa;
        this.data = data;
    }

    public void imprimirRecibo() {
        SimpleDateFormat formatadorData = new SimpleDateFormat("dd/MM/yyyy 'às' HH:mm");
        System.out.println("\n===== RECIBO DE AGENDAMENTO =====");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Animal: " + animal.getNome() + " (" + animal.getRaca() + ")");
        
        if (banho != null) {
            System.out.println("Serviço: " + banho.getNome());
            System.out.printf("Valor: R$ %.2f\n", banho.getPreco());
        } else if (tosa != null) {
            System.out.println("Serviço: " + tosa.getNome());
            System.out.printf("Valor: R$ %.2f\n", tosa.getPreco());
        }
        
        System.out.println("Data: " + formatadorData.format(this.data));
        System.out.println("===============================");
    }

    public Servico getServico() {
        if (banho != null) {
            return banho;
        } else if (tosa != null) {
            return tosa;
        }
        return null;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }
    public Banho getBanho() { return banho; }
    public void setBanho(Banho banho) { this.banho = banho; }
    public Tosa getTosa() { return tosa; }
    public void setTosa(Tosa tosa) { this.tosa = tosa; }
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
}