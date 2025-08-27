package pessoa;

import jakarta.persistence.*;

/**
 * 🐶 Classe Cachorro
 */
@Entity
@Table(name = "cachorro")
@DiscriminatorValue("CACHORRO")
public class Cachorro extends Animal {
    public Cachorro() {
    }

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade, raca);
    }

    @Override
    public void emitirSom() {
        System.out.println("Au Au!");
    }
}