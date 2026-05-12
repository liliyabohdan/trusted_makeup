package IA;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Login extends Window{
    private JPanel mainPanel;
    protected JTextField tfLogin;
    protected JTextField tfPassword;
    private JRadioButton rbtnUser;
    private JRadioButton rbtnAdmin;
    private JButton btnCancel;
    protected JButton btnOk;
    private JButton btnRegister;
    private JLabel lLogin;
    private JLabel lPassword;
    private JPanel btnPanel;
    private JPanel tPanel;
    private JLabel lType;

    protected static String LOGIN;


    private Connection connection=null;
    Window window;
    public Login() {
        $$$setupUI$$$();
        window = new Window();
        window.setContentPane(mainPanel);
        window.setVisible(true);
        window.setTitle("Login");

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                window.dispose();
            }
        });



        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Registration();
                window.dispose();
            }
        });

        rbtnUser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnOk.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        logUser();
                        new Main();
                        window.dispose();
                    }

                });
            }
        });
        rbtnAdmin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnOk.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        logAdmin();
                        new EditMain();
                        window.dispose();
                    }

                });
            }
        });

    }

    public void logUser(){
        String login = tfLogin.getText();
        LOGIN =  tfLogin.getText();
        String password=String.valueOf(tfPassword.getText());
        user=getUser(login, password);

    }

    public void logAdmin(){
        String login = tfLogin.getText();
        String password=String.valueOf(tfPassword.getText());
        admin=getAdmin(login, password);
    }
    User user;
    Admin admin;
    private User getUser(String login, String password){
        User user = null;
        ConnectionSettings settings= new ConnectionSettings();
        try {
            connection = DriverManager.getConnection(settings.url,settings.user, settings.pwd);

            PreparedStatement statement = connection.prepareStatement("SELECT p_login, p_password " +
                    "FROM person WHERE p_login=? AND p_password=?");
            //column names correspond to the database table
            statement.setString(1, login);
            statement.setString(2, password);
            ResultSet resultSet= statement.executeQuery();

            if(resultSet.next()){
                user= new User();
                user.login=resultSet.getString("p_login");
                LOGIN=resultSet.getString("p_login");
                user.password=resultSet.getString("p_password");
                JOptionPane.showMessageDialog(btnOk,"You have successfully logged in");

            }
            else {
                JOptionPane.showMessageDialog(btnOk,"Wrong Username & Password");
            }
            statement.close();
            connection.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return user;
    }
    private Admin getAdmin(String login, String password){
        Admin admin = null;
        ConnectionSettings settings= new ConnectionSettings();
        try {
            connection = DriverManager.getConnection(settings.url,settings.user, settings.pwd);

            PreparedStatement statement = connection.prepareStatement("SELECT p_login, p_password FROM person WHERE p_login=? AND p_password=?");//Very important in the query used column names from the database table
            statement.setString(1, login);
            statement.setString(2, password);
            ResultSet resultSet= statement.executeQuery();

            if(resultSet.next()){
                admin= new Admin();
                admin.login=resultSet.getString("p_login");
                admin.password=resultSet.getString("p_password");
                JOptionPane.showMessageDialog(btnOk,"You have successfully logged in");

            }
            else {
                JOptionPane.showMessageDialog(btnOk,"Wrong Username & Password");
            }
            statement.close();
            connection.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }


        return admin;
    }

    public static String getLOGIN() {
        return LOGIN;
    }

    private void $$$setupUI$$$() {
        JButton jButton;
        JButton jButton2;
        JButton jButton3;
        JPanel jPanel;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JTextField jTextField;
        JTextField jTextField2;
        JLabel jLabel;
        JLabel jLabel2;
        JLabel jLabel3;
        JPanel jPanel2;
        JPanel jPanel3;
        this.mainPanel = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(2, 1, new Insets(10, 10, 10, 10), -1, -1, false, false));
        this.tPanel = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(3, 5, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel3.add((Component)jPanel2, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.lLogin = jLabel3 = new JLabel();
        jLabel3.setText("Login");
        jPanel2.add((Component)jLabel3, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.lPassword = jLabel2 = new JLabel();
        jLabel2.setText("Password");
        jPanel2.add((Component)jLabel2, new GridConstraints(1, 0, 1, 2, 8, 0, 0, 0, null, null, null));
        this.lType = jLabel = new JLabel();
        jLabel.setText("Choose one");
        jPanel2.add((Component)jLabel, new GridConstraints(2, 0, 1, 3, 8, 0, 0, 0, null, null, null));
        this.tfLogin = jTextField2 = new JTextField();
        jTextField2.setText("");
        jPanel2.add((Component)jTextField2, new GridConstraints(0, 1, 1, 4, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.tfPassword = jTextField = new JTextField();
        jTextField.setText("");
        jPanel2.add((Component)jTextField, new GridConstraints(1, 2, 1, 3, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.rbtnUser = jRadioButton2 = new JRadioButton();
        jRadioButton2.setText("User");
        jPanel2.add((Component)jRadioButton2, new GridConstraints(2, 3, 1, 1, 8, 0, 3, 0, null, null, null));
        this.rbtnAdmin = jRadioButton = new JRadioButton();
        jRadioButton.setText("Admin");
        jPanel2.add((Component)jRadioButton, new GridConstraints(2, 4, 1, 1, 8, 0, 3, 0, null, null, null));
        this.btnPanel = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 3, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel3.add((Component)jPanel, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.btnCancel = jButton3 = new JButton();
        jButton3.setText("Cancel");
        jPanel.add((Component)jButton3, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnOk = jButton2 = new JButton();
        jButton2.setText("Ok");
        jPanel.add((Component)jButton2, new GridConstraints(0, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnRegister = jButton = new JButton();
        jButton.setText("Register");
        jPanel.add((Component)jButton, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton2);
        buttonGroup.add(jRadioButton);
    }

    public JComponent $$$getRootComponent$$$() {
        return this.mainPanel;
    }
}
