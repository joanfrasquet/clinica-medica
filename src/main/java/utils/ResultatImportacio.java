package utils;

public class ResultatImportacio {
    private final int liniesLlegides;
    private final int especialistesInserits;
    private final int pacientsInserits;

    public ResultatImportacio(int liniesLlegides, int especialistesInserits, int pacientsInserits) {
        this.liniesLlegides = liniesLlegides;
        this.especialistesInserits = especialistesInserits;
        this.pacientsInserits = pacientsInserits;
    }

    public int getLiniesLlegides() {
        return liniesLlegides;
    }

    public int getEspecialistesInserits() {
        return especialistesInserits;
    }

    public int getPacientsInserits() {
        return pacientsInserits;
    }
}
