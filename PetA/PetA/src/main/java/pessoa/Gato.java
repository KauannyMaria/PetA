package pessoa;

import jakarta.persistence.*;

/**
 * 🐱 Classe Gato
 */
@Entity
@Table(name = "gato")
@DiscriminatorValue("GATO")
public class Gato extends Animal {
    public Gato() {
    }

    public Gato(String nome, int idade, String raca) {
        super(nome, idade, raca);
    }

    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }
}