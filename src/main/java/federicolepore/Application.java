package federicolepore;

import federicolepore.dao.EventoDAO;
import federicolepore.entities.EventType;
import federicolepore.entities.Evento;
import federicolepore.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4w16d2-gestioneeventi");

    public static void main(String[] args) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EventoDAO eventoDao = new EventoDAO(entityManager);

        Evento e1 = new Evento("compleanno", LocalDate.of(2026, 9, 25), "Sarà il mio compleanno", EventType.PRIVATO, 20);
        Evento e2 = new Evento("compleanno", LocalDate.of(2026, 5, 3), "Sarà il compleanno di Chiara", EventType.PRIVATO, 20);
        Evento e3 = new Evento("comunione", LocalDate.of(2026, 6, 21), "Comunione di Edo", EventType.PRIVATO, 20);

        eventoDao.saveEvento(e1);
        eventoDao.saveEvento(e2);
        eventoDao.saveEvento(e3);

        try {
            Evento eFromDb = eventoDao.getById(2);
            System.out.println(eFromDb);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            eventoDao.delete(2);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }

        entityManager.close();
        entityManagerFactory.close();

    }
}
