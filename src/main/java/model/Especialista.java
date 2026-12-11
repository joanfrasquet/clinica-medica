package model;

import java.util.Objects;

public class Especialista {
    private int id;
    private String nom;
    private String especialitat;

    public Especialista(String nom, String especialitat) {
        validarText(nom, "El nombre no puede estar vacío");
        validarText(especialitat, "La especialidad no puede estar vacía");
        this.nom = nom.trim();
        this.especialitat = especialitat.trim();
    }

    public Especialista(int id, String nom, String especialitat) {
        this(nom, especialitat);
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

    public String getEspecialitat() {
        return especialitat;
    }

    @Override
    public String toString() {
        return "Nombre: " + nom + " | Especialidad: " + especialitat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Especialista especialista)) {
            return false;
        }
        return Objects.equals(nom, especialista.nom)
                && Objects.equals(especialitat, especialista.especialitat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom, especialitat);
    }
}
