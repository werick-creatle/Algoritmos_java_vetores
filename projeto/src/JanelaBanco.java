import java.awt.Color;
import java.text.ParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.text.MaskFormatter;

public class JanelaBanco extends JFrame {
    private JLabel lbId, lbNome, lbTelefone, lbEmail, lbCnpj, lbEndereco;
    private JTextField tfId, tfNome, tfTelefone, tfEmail;
    private JFormattedTextField tfCnpj;
    private MaskFormatter mskCnpj;
    private JTextArea taEndereco;
    private JButton btSalvar, btExcluir, btLimpar;

    public JanelaBanco() {

        inicializarComponentes();
        definirEventos();
    }

    private void inicializarComponentes() {
        // lbId
        lbId = new JLabel("ID:");
        lbId.setBounds(10, 10, 30, 30);
        lbId.setForeground(Color.blue);

        // tfId
        tfId = new JTextField();
        tfId.setBounds(70, 10, 50, 30);
        tfId.setHorizontalAlignment(SwingConstants.CENTER);
        tfId.setEditable(false);

        // lbCnpj
        lbCnpj = new JLabel("CNPJ:");
        lbCnpj.setBounds(140,10,50,30);
        lbCnpj.setForeground(Color.blue);

        // mskCnpj
        try {
            mskCnpj = new MaskFormatter("##.###.###/####-##");
            mskCnpj.setPlaceholderCharacter('_');
        } catch (ParseException e) {
            e.printStackTrace();
        }

        // tfCnpj
        tfCnpj = new JFormattedTextField(mskCnpj);
        tfCnpj.setBounds(200,10,150,30);
        tfCnpj.setHorizontalAlignment(SwingConstants.CENTER);

        // lbNome
        lbNome = new JLabel("Nome:");
        lbNome.setBounds(10, 50, 50, 30);
        lbNome.setForeground(Color.blue);

        // tfNome
        tfNome = new JTextField();
        tfNome.setBounds(70, 50, 280, 30);

        // lbEmail
        lbEmail = new JLabel("E-mail:");
        lbEmail.setBounds(10, 90, 50, 30);
        lbEmail.setForeground(Color.blue);

        // tfEmail
        tfEmail = new JTextField();
        tfEmail.setBounds(70, 90, 280, 30);


        // lbTelefone
        lbTelefone = new JLabel("Tel.:");
        lbTelefone.setBounds(10, 130, 100, 30);
        lbTelefone.setForeground(Color.blue);

        // tfTelefone
        tfTelefone = new JTextField();
        tfTelefone.setBounds(70, 130, 280, 30);
        //alinhar escrita no centro
        tfTelefone.setHorizontalAlignment(SwingConstants.CENTER);

        // lbEndereco
        lbEndereco = new JLabel("End.:");
        lbEndereco.setBounds(10,170,50,30);
        lbEndereco.setForeground(Color.blue);

        // taEndereco
        taEndereco = new JTextArea();
        taEndereco.setBounds(70,170,280,30);
        taEndereco.setBorder(BorderFactory.createLineBorder(Color.gray));

        btSalvar = new JButton("Salvar");
        btSalvar.setBounds(70,210, 80, 30);

        btExcluir = new JButton("Excluir");
        btExcluir.setBounds(170,210, 80, 30);

        btLimpar = new JButton("Limpar");
        btLimpar.setBounds(270,210, 80, 30);



        // adicionando
        getContentPane().setLayout(null);
        getContentPane().add(lbId);
        getContentPane().add(tfId);
        getContentPane().add(lbCnpj);
        getContentPane().add(lbNome);
        getContentPane().add(tfNome);
        getContentPane().add(lbEmail);
        getContentPane().add(tfEmail);
        getContentPane().add(lbTelefone);
        getContentPane().add(tfTelefone);
        getContentPane().add(lbEndereco);
        getContentPane().add(tfCnpj);
        getContentPane().add(taEndereco);
        getContentPane().add(btSalvar);
        getContentPane().add(btExcluir);
        getContentPane().add(btLimpar);

        // frame
        setBounds(100, 100, 400, 400);
        setTitle("Cadastro de Banco de Sangue");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.white);
        setVisible(true);
    }

    private void definirEventos() {

    }
}

