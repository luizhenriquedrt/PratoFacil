package Pck_View;

import PckControl.ControlCargo;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame{

    private JButton btnLogar = new JButton("LOGAR");
    private Font fontePadrao = new Font("Arial", Font.BOLD, 18);

    private JTextField txtLogin = new JTextField();
    private JPasswordField txtSenha = new JPasswordField();

    public TelaLogin(){

        setTitle("Tela Login - PratoFácil");
        setSize(700, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(new ImageIcon("logo/PratoFacil Logo.png").getImage());

        criarCampos();
        eventos();
    }

    private void criarCampos(){

        JLabel lblLogin = new JLabel("LOGIN");
        lblLogin.setBounds(200, 110, 100, 50);
        lblLogin.setFont(fontePadrao);
        add(lblLogin);

        txtLogin.setBounds(200, 150, 300, 50);
        add(txtLogin);

        JLabel lblSenha = new JLabel("SENHA");
        lblSenha.setBounds(200, 210, 100, 50);
        lblSenha.setFont(fontePadrao);
        add(lblSenha);

        txtSenha.setBounds(200, 250, 300, 50);
        add(txtSenha);

        btnLogar.setBounds(200, 325, 300, 50);
        add(btnLogar);

    }

    private void eventos(){
        btnLogar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String login = txtLogin.getText();
                String senha = new String(txtSenha.getPassword());

                if(login.trim().isEmpty() || senha.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Preencha os campos de Login e Senha para logar.");
                }

                if(validarLogin()) {
                    if (validarCargo().equals("Gerente")) {
                        new TelaGerente().setVisible(true);
                        dispose();
                    } else if (validarCargo().equals("Caixa")) {
                        new TelaCaixa().setVisible(true);
                        dispose();
                    } else {
                        new TelaCozinha().setVisible(true);
                        dispose();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Usuário e senha incorretos! Digite novamente.");
                }
            }
        });

    }

    private boolean validarLogin(){
        try{
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());
            ControlCargo oCargo = new ControlCargo();
            return oCargo.validarLogin(login, senha);
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao validar cargo: " + erro.getMessage());
            return false;
        }
    }

    private String validarCargo(){
        try {
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());
            ControlCargo oCargo = new ControlCargo();
            return oCargo.validarCargo(login, senha);
        } catch(Exception erro){
            JOptionPane.showMessageDialog(null, "Erro ao validar cargo: " + erro.getMessage());
        }
        return null;
    }



}
