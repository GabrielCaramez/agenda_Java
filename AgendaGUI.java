package agenda_Java;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class AgendaGUI extends JFrame {
    private DefaultListModel<String> compromissosModel;
    private JList<String> compromissosList;
    private JTextField campoNome;
    private JTextField campoDescricao;
    private JTextField campoData;
    private JTextField campoHora;
    private JTextField campoDia;

    public AgendaGUI() {
        setTitle("Agenda Gráfica");
        setSize(420, 440);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Cores principais
        Color roxo = new Color(102, 0, 153);
        Color roxoClaro = new Color(153, 51, 255);
        Color branco = Color.WHITE;

        // Fonte personalizada
        Font fonteTitulo = new Font("Segoe UI", Font.BOLD, 20);
        Font fonteCampos = new Font("Segoe UI", Font.PLAIN, 14);

        compromissosModel = new DefaultListModel<>();
        compromissosList = new JList<>(compromissosModel);
        compromissosList.setFont(fonteCampos);
        compromissosList.setBackground(branco);
        compromissosList.setSelectionBackground(roxoClaro);
        compromissosList.setSelectionForeground(branco);

        campoNome = new JTextField();
        campoDescricao = new JTextField();
        campoData = new JTextField();
        campoHora = new JTextField();
        campoDia = new JTextField();

        JTextField[] campos = {campoNome, campoDescricao, campoData, campoHora, campoDia};
        for (JTextField campo : campos) {
            campo.setFont(fonteCampos);
            campo.setBackground(branco);
            campo.setBorder(BorderFactory.createLineBorder(roxoClaro, 2));
        }

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnRemover = new JButton("Remover");

        btnAdicionar.setBackground(roxo);
        btnAdicionar.setForeground(branco);
        btnAdicionar.setFont(fonteCampos);
        btnAdicionar.setFocusPainted(false);
        btnAdicionar.setBorder(BorderFactory.createLineBorder(roxoClaro, 2));

        btnRemover.setBackground(roxoClaro);
        btnRemover.setForeground(branco);
        btnRemover.setFont(fonteCampos);
        btnRemover.setFocusPainted(false);
        btnRemover.setBorder(BorderFactory.createLineBorder(roxo, 2));

        btnAdicionar.addActionListener(e -> adicionarCompromisso());
        btnRemover.addActionListener(e -> removerCompromisso());

        // Ajuste do painel de inserção para centralizar e alinhar melhor
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(branco);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título centralizado
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JLabel lblTitulo = new JLabel("Nova tarefa");
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(roxo);
        painelTopo.add(lblTitulo, gbc);

        // Campos alinhados à esquerda
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.gridwidth = 1; gbc.gridy++;
        painelTopo.add(new JLabel("Nome da Pessoa:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        campoNome.setPreferredSize(new Dimension(180, 28));
        painelTopo.add(campoNome, gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.anchor = GridBagConstraints.LINE_END;
        painelTopo.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        campoDescricao.setPreferredSize(new Dimension(180, 28));
        painelTopo.add(campoDescricao, gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.anchor = GridBagConstraints.LINE_END;
        painelTopo.add(new JLabel("Data (dd/mm/aaaa):"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        campoData.setPreferredSize(new Dimension(180, 28));
        painelTopo.add(campoData, gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.anchor = GridBagConstraints.LINE_END;
        painelTopo.add(new JLabel("Hora (hh:mm):"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        campoHora.setPreferredSize(new Dimension(180, 28));
        painelTopo.add(campoHora, gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.anchor = GridBagConstraints.LINE_END;
        painelTopo.add(new JLabel("Dia da Semana:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        campoDia.setPreferredSize(new Dimension(180, 28));
        painelTopo.add(campoDia, gbc);

        // Botão centralizado
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        painelTopo.add(btnAdicionar, gbc);

        JPanel painelBaixo = new JPanel(new BorderLayout());
        painelBaixo.setBackground(branco);
        painelBaixo.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 8));
        painelBaixo.add(btnRemover, BorderLayout.EAST);

        JScrollPane scroll = new JScrollPane(compromissosList);
        scroll.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(roxo, 2), "Compromissos", 0, 0, fonteCampos, roxo));
        scroll.setBackground(branco);

        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(painelBaixo, BorderLayout.SOUTH);

        getContentPane().setBackground(branco);
    }

    private void adicionarCompromisso() {
        String nome = campoNome.getText().trim();
        String descricao = campoDescricao.getText().trim();
        String data = campoData.getText().trim();
        String hora = campoHora.getText().trim();
        String dia = campoDia.getText().trim();

        if (!nome.isEmpty() && !descricao.isEmpty() && !data.isEmpty() && !hora.isEmpty() && !dia.isEmpty()) {
            String compromisso = String.format("Nome: %s | Desc: %s | Data: %s | Hora: %s | Dia: %s",
                    nome, descricao, data, hora, dia);
            compromissosModel.addElement(compromisso);
            campoNome.setText("");
            campoDescricao.setText("");
            campoData.setText("");
            campoHora.setText("");
            campoDia.setText("");
        }
    }

    private void removerCompromisso() {
        int index = compromissosList.getSelectedIndex();
        if (index != -1) {
            compromissosModel.remove(index);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AgendaGUI().setVisible(true));
    }
}
