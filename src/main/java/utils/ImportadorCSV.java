package utils;

import dao.EspecialistaDAO;
import dao.PacientDAO;
import model.Especialista;
import model.Pacient;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ImportadorCSV {
    private final EspecialistaDAO especialistaDAO;
    private final PacientDAO pacientDAO;

    public ImportadorCSV(EspecialistaDAO especialistaDAO, PacientDAO pacientDAO) {
        this.especialistaDAO = especialistaDAO;
        this.pacientDAO = pacientDAO;
    }

    public ResultatImportacio importar(Path rutaCSV) throws IOException {
        List<String[]> files = llegirFiles(rutaCSV);

        Set<Especialista> especialistes = files.stream()
                .map(this::crearEspecialista)
                .collect(Collectors.toCollection(HashSet::new));

        Set<Pacient> pacients = files.stream()
                .map(this::crearPacient)
                .collect(Collectors.toCollection(HashSet::new));

        int especialistesInserits = especialistes.stream()
                .mapToInt(this::inserirEspecialista)
                .sum();

        int pacientsInserits = pacients.stream()
                .mapToInt(this::inserirPacient)
                .sum();

        return new ResultatImportacio(files.size(), especialistesInserits, pacientsInserits);
    }

    private List<String[]> llegirFiles(Path rutaCSV) throws IOException {
        List<String[]> files = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV.toFile()))) {
            br.readLine();
            String linia;
            while ((linia = br.readLine()) != null) {
                String[] camps = linia.split(",", -1);
                if (camps.length != 6) {
                    throw new IOException("La línea no tiene 6 campos: " + linia);
                }
                files.add(camps);
            }
        }
        return files;
    }

    private Especialista crearEspecialista(String[] camps) {
        return new Especialista(camps[0], camps[1]);
    }

    private Pacient crearPacient(String[] camps) {
        return new Pacient(camps[3], camps[4], Integer.parseInt(camps[5].trim()));
    }

    private int inserirEspecialista(Especialista especialista) {
        try {
            return especialistaDAO.inserirSiNoExisteix(especialista) ? 1 : 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private int inserirPacient(Pacient pacient) {
        try {
            return pacientDAO.inserirSiNoExisteix(pacient) ? 1 : 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
