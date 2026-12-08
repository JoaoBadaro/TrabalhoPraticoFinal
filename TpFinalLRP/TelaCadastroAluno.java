import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.*;

public class TelaCadastroAluno extends JFrame {
    private final JTextField txtNome = new JTextField(20);
    private final JTextField txtIdade = new JTextField();
    private final JTextField txtPeso = new JTextField();
    private final JTextField txtAltura = new JTextField();
    private final JTextField txtObjetivo = new JTextField();

    public TelaCadastroAluno() {
        super("Cadastro de Aluno - Academia");

        JPanel campos = new JPanel(new GridLayout(5, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        adicionarCampo(campos, "Nome:", txtNome);
        adicionarCampo(campos, "Idade:", txtIdade);
        adicionarCampo(campos, "Peso (kg):", txtPeso);
        adicionarCampo(campos, "Altura (m):", txtAltura);
        adicionarCampo(campos, "Objetivo:", txtObjetivo);

        JButton btnIncluir = new JButton("Incluir");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnApresentar = new JButton("Apresenta Dados");
        JButton btnSair = new JButton("Sair");

        btnIncluir.addActionListener(e -> incluir());
        btnLimpar.addActionListener(e -> limpar());
        btnApresentar.addActionListener(e -> apresentarDados());
        btnSair.addActionListener(e -> System.exit(0));

        JPanel botoes = new JPanel(new FlowLayout());
        botoes.add(btnIncluir);
        botoes.add(btnLimpar);
        botoes.add(btnApresentar);
        botoes.add(btnSair);

        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); // centraliza na tela
    }

    private void adicionarCampo(JPanel painel, String texto, JTextField campo) {
        painel.add(new JLabel(texto));
        painel.add(campo);
    }

    // Lê os campos da tela e monta o objeto Aluno
    private Aluno lerTela() {
        return new Aluno(
                txtNome.getText(),
                Integer.parseInt(txtIdade.getText().trim()),
                Float.parseFloat(txtPeso.getText().trim().replace(",", ".")),
                Float.parseFloat(txtAltura.getText().trim().replace(",", ".")),
                txtObjetivo.getText());
    }

    private void incluir() {
        try {
            new AlunoDAO().incluir(lerTela());
            JOptionPane.showMessageDialog(this, "Aluno incluído com sucesso!");
        } catch (NumberFormatException ex) {
            avisarNumeroInvalido();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro no banco: " + ex.getMessage());
        }
    }

    private void apresentarDados() {
        try {
            JOptionPane.showMessageDialog(this, lerTela().toJson(),
                    "Dados em JSON", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            avisarNumeroInvalido();
        }
    }

    private void limpar() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        txtNome.requestFocus();
    }

    private void avisarNumeroInvalido() {
        JOptionPane.showMessageDialog(this,
                "Preencha Idade com um número inteiro, e Peso e Altura com números.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCadastroAluno().setVisible(true));
    }
}
