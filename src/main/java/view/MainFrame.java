package view;

import dao.EspecialistaDAO;
import dao.PacientDAO;
import model.Especialista;
import model.Pacient;
import utils.ImportadorCSV;
import utils.ResultatImportacio;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class MainFrame extends JFrame {
    private final JTextArea textArea;
    private final EspecialistaDAO especialistaDAO;
    private final PacientDAO pacientDAO;
    private final ImportadorCSV importadorCSV;

    public MainFrame() {
        especialistaDAO = new EspecialistaDAO();
        pacientDAO = new PacientDAO();
        importadorCSV = new ImportadorCSV(especialistaDAO, pacientDAO);
        textArea = new JTextArea();

        configurarFinestra();
        crearBaseDeDades();
    }

    private void configurarFinestra() {
        setTitle("Clínica médica");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton btnImportar = new JButton("Importar CSV");
        JButton btnEspecialistes = new JButton("Listar especialistas");
        JButton btnPacients = new JButton("Listar pacientes");

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.add(btnImportar);
        panelSuperior.add(btnEspecialistes);
        panelSuperior.add(btnPacients);

        textArea.setEditable(false);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        btnImportar.addActionListener(e -> importarCSV());
        btnEspecialistes.addActionListener(e -> llistarEspecialistes());
        btnPacients.addActionListener(e -> llistarPacients());
    }

    private void crearBaseDeDades() {
        try {
            especialistaDAO.crearTaula();
            pacientDAO.crearTaula();
        } catch (SQLException e) {
            mostrarError("No se han podido crear las tablas: " + e.getMessage());
        }
    }

    private void importarCSV() {
        try {
            ResultatImportacio resultat = importadorCSV.importar(Path.of("src", "main", "java", "consultesMediques.csv"));
            JOptionPane.showMessageDialog(this,
                    "Líneas leídas: " + resultat.getLiniesLlegides() + "\n"
                            + "Especialistas insertados: " + resultat.getEspecialistesInserits() + "\n"
                            + "Pacientes insertados: " + resultat.getPacientsInserits());
        } catch (IOException | RuntimeException e) {
            mostrarError("Error al importar el CSV: " + e.getMessage());
        }
    }

    private void llistarEspecialistes() {
        try {
            List<Especialista> especialistes = especialistaDAO.llistar();
            String text = especialistes.stream()
                    .map(Especialista::toString)
                    .collect(Collectors.joining("\n"));
            textArea.setText(text.isBlank() ? "No hay especialistas guardados." : text);
        } catch (SQLException | RuntimeException e) {
            mostrarError("Error al intentar listar a los especialistas: " + e.getMessage());
        }
    }

    private void llistarPacients() {
        try {
            List<Pacient> pacients = pacientDAO.llistar();
            String text = pacients.stream()
                    .map(Pacient::toString)
                    .collect(Collectors.joining("\n"));
            textArea.setText(text.isBlank() ? "No hay pacientes guardados." : text);
        } catch (SQLException | RuntimeException e) {
            mostrarError("Error al listar pacientes: " + e.getMessage());
        }
    }

    private void mostrarError(String missatge) {
        JOptionPane.showMessageDialog(this, missatge, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
