package pessoa;

import jakarta.persistence.EntityManager;
import java.util.Date;

/**
 * Classe principal para testar o sistema do Petshop.
 */
public class PetshopSistema {

    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        
        try {
            em.getTransaction().begin();
            
            // 1. Criar vários clientes
            Cliente cliente1 = new Cliente("Maria Oliveira", "8998100-2030", "Av. Principal, 45, Picos");
            Cliente cliente2 = new Cliente("João Silva", "8998200-3040", "Rua das Flores, 123, Picos");
            Cliente cliente3 = new Cliente("Ana Santos", "8998300-4050", "Travessa da Paz, 67, Picos");
            
            em.persist(cliente1);
            em.persist(cliente2);
            em.persist(cliente3);

            // 2. Criar funcionários
            Funcionario func1 = new Funcionario("Carlos Barber", "8998400-5060", "Tosador", 2500.00);
            Funcionario func2 = new Funcionario("Paula Lima", "8998500-6070", "Banhista", 2200.00);
            Funcionario func3 = new Funcionario("Roberto Silva", "8998600-7080", "Gerente", 3500.00);
            
            em.persist(func1);
            em.persist(func2);
            em.persist(func3);

            // 3. Criar animais para cada cliente
            // Cliente 1 - Maria
            Animal cao1 = new Cachorro("Bolinha", 3, "Poodle");
            Animal gato1 = new Gato("Frajola", 5, "Vira-lata");
            
            cao1.setDono(cliente1);
            gato1.setDono(cliente1);
            em.persist(cao1);
            em.persist(gato1);
            cliente1.getAnimais().add(cao1);
            cliente1.getAnimais().add(gato1);

            // Cliente 2 - João
            Animal cao2 = new Cachorro("Rex", 4, "Pastor Alemão");
            Animal cao3 = new Cachorro("Luna", 2, "Labrador");
            
            cao2.setDono(cliente2);
            cao3.setDono(cliente2);
            em.persist(cao2);
            em.persist(cao3);
            cliente2.getAnimais().add(cao2);
            cliente2.getAnimais().add(cao3);

            // Cliente 3 - Ana
            Animal gato2 = new Gato("Mimi", 1, "Siamês");
            Animal cao4 = new Cachorro("Thor", 5, "Husky");
            
            gato2.setDono(cliente3);
            cao4.setDono(cliente3);
            em.persist(gato2);
            em.persist(cao4);
            cliente3.getAnimais().add(gato2);
            cliente3.getAnimais().add(cao4);

            // 4. Criar serviços
            Banho servicoBanho = new Banho();
            Tosa servicoTosa = new Tosa();
            Banho servicoBanho2 = new Banho();
            Tosa servicoTosa2 = new Tosa();
            
            em.persist(servicoBanho);
            em.persist(servicoTosa);
            em.persist(servicoBanho2);
            em.persist(servicoTosa2);

            // 5. Criar agendamentos para vários clientes
            System.out.println("--- Sistema de Agendamento do Petshop ---");
            
            // Agendamentos para Maria
            Agendamento ag1 = new Agendamento(cliente1, cao1, servicoBanho, new Date());
            Agendamento ag2 = new Agendamento(cliente1, gato1, servicoTosa, new Date(System.currentTimeMillis() + 3600000)); // 1 hora depois
            
            // Agendamentos para João
            Agendamento ag3 = new Agendamento(cliente2, cao2, servicoBanho2, new Date(System.currentTimeMillis() + 7200000)); // 2 horas depois
            Agendamento ag4 = new Agendamento(cliente2, cao3, servicoTosa2, new Date(System.currentTimeMillis() + 10800000)); // 3 horas depois
            
            // Agendamentos para Ana
            Agendamento ag5 = new Agendamento(cliente3, gato2, servicoBanho, new Date(System.currentTimeMillis() + 14400000)); // 4 horas depois
            Agendamento ag6 = new Agendamento(cliente3, cao4, servicoTosa, new Date(System.currentTimeMillis() + 18000000)); // 5 horas depois
            
            em.persist(ag1);
            em.persist(ag2);
            em.persist(ag3);
            em.persist(ag4);
            em.persist(ag5);
            em.persist(ag6);
            
            em.getTransaction().commit();
            
            // Imprimir todos os recibos
            System.out.println("\n=== RECIBOS DE AGENDAMENTO ===");
            ag1.imprimirRecibo();
            ag2.imprimirRecibo();
            ag3.imprimirRecibo();
            ag4.imprimirRecibo();
            ag5.imprimirRecibo();
            ag6.imprimirRecibo();
            
            // Executar serviços
            System.out.println("\n=== EXECUÇÃO DOS SERVIÇOS ===");
            servicoBanho.executarServico(cao1);
            servicoTosa.executarServico(gato1);
            servicoBanho2.executarServico(cao2);
            servicoTosa2.executarServico(cao3);
            servicoBanho.executarServico(gato2);
            servicoTosa.executarServico(cao4);
            
            // Mostrar informações dos funcionários
            System.out.println("\n=== FUNCIONÁRIOS DO PETSHOP ===");
            System.out.println("Funcionário: " + func1.getNome() + " - " + func1.getCargo() + " - Salário: R$ " + func1.getSalario());
            System.out.println("Funcionário: " + func2.getNome() + " - " + func2.getCargo() + " - Salário: R$ " + func2.getSalario());
            System.out.println("Funcionário: " + func3.getNome() + " - " + func3.getCargo() + " - Salário: R$ " + func3.getSalario());
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            JPAUtil.close();
        }
    }
}