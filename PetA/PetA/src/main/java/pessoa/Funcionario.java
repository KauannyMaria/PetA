package pessoa;

import jakarta.persistence.*;

/**
 * 👨‍💼 Classe Funcionario
 * Herda de Pessoa.
 */
@Entity
@Table(name = "funcionario")
@DiscriminatorValue("FUNCIONARIO")
public class Funcionario extends Pessoa {
    @Column(name = "cargo", length = 50)
    private String cargo;
    
    @Column(name = "salario")
    private double salario;

    public Funcionario() {
    }

    public Funcionario(String nome, String telefone, String cargo, double salario) {
        super(nome, telefone);
        this.cargo = cargo;
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}