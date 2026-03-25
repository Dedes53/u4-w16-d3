package federicolepore.entities;


import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
@Table(name = "Eventi")

public class Evento {

    @Id //obbligatorio, per dire che sarà la primary key della tabella
    @GeneratedValue(strategy = GenerationType.IDENTITY) // per far gestire al db la creazione del valore di evento_id
    @Column(name = "evento_id")
    private long id;

    @Column(name = "titolo")
    private String titolo;

    @Column(name = "data_evento")
    private LocalDate dataEvento;

    @Column(name = "descrizione")
    private String descrizione;

    @Column(name = "tipo_evento")
    private EventType tipoEvento;

    @Column(name = "numero_massimo_partecipanti")
    private int numeroMassimoPartecipanti;

    // costruttori
    protected Evento() {
        //per JPA
    }

    public Evento(String titolo, LocalDate dataEvento, String descrizione, EventType tipoEvento, int numeroMassimoPartecipanti) {
        this.titolo = titolo;
        this.dataEvento = dataEvento;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
        this.numeroMassimoPartecipanti = numeroMassimoPartecipanti;
    }

    // getters
    public long getEvento_id() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public EventType getTipoEvento() {
        return tipoEvento;
    }

    public int getNumeroMassimoPartecipanti() {
        return numeroMassimoPartecipanti;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "id=" + id +
                ", name='" + titolo + '\'' +
                ", data='" + dataEvento + '\'' +
                ", descrizione='" + descrizione + '\'' +
                ", studentType=" + tipoEvento + '\'' +
                ", numero massimo di partecipanti= " + numeroMassimoPartecipanti +
                '}';
    }

}
