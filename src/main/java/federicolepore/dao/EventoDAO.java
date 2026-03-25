package federicolepore.dao;

import federicolepore.entities.Evento;
import federicolepore.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventoDAO {

    private final EntityManager entityManager;

    public EventoDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


    public void saveEvento(Evento newEvento) {
        // 1 - creare la transazione
        EntityTransaction transaction = this.entityManager.getTransaction();
        // 2 - parte la transazione
        transaction.begin();
        // 3 - aggiungiamo l'oggetto al PersistenceContext -> diventa managed
        entityManager.persist(newEvento);
        // 4 - commit dell'oggetto -> diventa una nuova riga della nostra tabella
        transaction.commit();

        System.out.println("L' evento " + newEvento.getTitolo() + " è stato aggiunto");

    }

    public Evento getById(long eventoId) {
        Evento e = entityManager.find(Evento.class, eventoId);
        if (e == null) throw new NotFoundException(eventoId);
        return e;
    }

    public void delete(long eventoId) {
        Evento e = this.getById(eventoId); //si ricicla il metodo per trovare l'id
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        entityManager.remove(e);
        transaction.commit();
        System.out.println("L'evento " + e.getTitolo() + " è stato rimosso");
    }


}
