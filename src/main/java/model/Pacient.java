package model;

import java.util.Objects;

public class Pacient {
    private int id;
    private String nom;
    private String sip;
    private int edat;

    public Pacient(String nom, String sip, int edat) {
        validarText(nom, "El nombre no puede estar vacío");
        validarText(sip, "El SIP no puede estar vacío");
        if (edat < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.nom = nom.trim();
        this.sip = sip.trim();
        this.edat = edat;
    }

    public Pacient(int id, String nom, String sip, int edat) {
        this(nom, sip, edat);
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo");
        }
        this.id = id;
    }

    private void validarText(String valor, String missatge) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(missatge);
        }
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getSip() {
        return sip;
    }

    public int getEdat() {
        return edat;
    }

    @Override
    public String toString() {
        return "Nombre: " + nom + " | SIP: " + sip + " | Edad: " + edat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Pacient pacient)) {
            return false;
        }
        return Objects.equals(sip, pacient.sip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sip);
    }
}
