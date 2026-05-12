package IA;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.sql.SQLIntegrityConstraintViolationException;

public class Registration extends Component {
    private JPanel panel1;
    private JPanel mainPanel;
    private JPanel fieldsPanel;
    private JPanel btnPanel;
    private JButton btnOk;
    private JButton btnClear;
    private JButton btnCancel;
    private JTextField tfName;
    private JTextField tfSurname;
    private JTextField tfLogin;
    private JTextField tfPassword;
    private JLabel lPassword;
    private JLabel lLogin;
    private JLabel lSurname;
    private JLabel lName;
    private JRadioButton rbtnUser;
    private JRadioButton rbtnAdmin;
    private JLabel lType;
    private Window window;
    //constructor
    public Registration(){
        $$$setupUI$$$();
        window = new Window();
        window.setContentPane(mainPanel);
        window.setVisible(true);
        window.setTitle("Registration");

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Login();
                window.dispose();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tfName.setText("");
                tfSurname.setText("");
                tfLogin.setText("");
                tfPassword.setText("");
            }
        });

        rbtnUser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnOk.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        registerUser();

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
                        registerAdmin();

                    }

                });
            }
        });


    }

    private void registerUser(){
        String name=tfName.getText();
        String surname=tfSurname.getText();
        String login =tfLogin.getText();
        String password =tfPassword.getText();
        if(name.isEmpty()||surname.isEmpty()||login.isEmpty()||password.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Try again", JOptionPane.ERROR_MESSAGE);
            return;
        }
        user=addUserToDatabase(name,surname,login, password);
        if(user != null){
            new Login();
            window.dispose();
        }
    }

    private void registerAdmin(){
        String name=tfName.getText();
        String surname=tfSurname.getText();
        String login =tfLogin.getText();
        String password =tfPassword.getText();
        if(name.isEmpty()||surname.isEmpty()||login.isEmpty()||password.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Try again", JOptionPane.ERROR_MESSAGE);
            return;
        }
        admin=addAdminToDatabase(name,surname,login, password);
        if(admin != null){
            new Login();
            window.dispose();
        }
    }

    public User user;
    public Admin admin;
    public User addUserToDatabase(String name, String surname, String login, String password){
        User user=null;
        ConnectionSettings settings = new ConnectionSettings();
        try{
            Connection conn= DriverManager.getConnection(settings.url,settings.user,settings.pwd);
            Statement stm= conn.createStatement();
            String sql="INSERT INTO person(p_name, p_surname, p_login, p_password, p_type)"+"VALUES (?,?,?,?,'u')";   //Very important in the query used column names from the database table
            PreparedStatement statement= conn.prepareStatement(sql);
            statement.setString(1, name);
            statement.setString(2, surname);
            statement.setString(3, login);
            statement.setString(4, password);
            int addRows= statement.executeUpdate();
            if(addRows>0    ){
                user= new User();
                user.name=name;
                user.surname=surname;
                user.login=login;
                user.password=password;
                JOptionPane.showMessageDialog(mainPanel,  "Success");
            }
            stm.close();
            conn.close();
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(mainPanel, "This username is already taken. Please choose another.", "Registration failed", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return user;
    }

    public Admin addAdminToDatabase(String name, String surname, String login, String password){
        Admin admin=null;
        ConnectionSettings settings = new ConnectionSettings();
        try{
            Connection conn= DriverManager.getConnection(settings.url,settings.user,settings.pwd);
            Statement stm= conn.createStatement();
            String sql="INSERT INTO person(p_name, p_surname, p_login, p_password, p_type)"+"VALUES (?,?,?,?,'a')";
            PreparedStatement statement= conn.prepareStatement(sql);
            statement.setString(1, name);
            statement.setString(2, surname);
            statement.setString(3, login);
            statement.setString(4, password);
            int addRows= statement.executeUpdate();
            if(addRows>0    ){
                admin= new Admin();
                admin.name=name;
                admin.surname=surname;
                admin.login=login;
                admin.password=password;
                JOptionPane.showMessageDialog(mainPanel,  "Success");
            }
            stm.close();
            conn.close();
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(mainPanel, "This username is already taken. Please choose another.", "Registration failed", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return admin;
    }

    private void $$$setupUI$$$() {
        JButton jButton;
        JButton jButton2;
        JButton jButton3;
        JPanel jPanel;
        JLabel jLabel;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JTextField jTextField;
        JLabel jLabel2;
        JTextField jTextField2;
        JLabel jLabel3;
        JTextField jTextField3;
        JLabel jLabel4;
        JTextField jTextField4;
        JLabel jLabel5;
        JPanel jPanel2;
        JPanel jPanel3;
        JPanel jPanel4;
        this.panel1 = jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        this.mainPanel = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(2, 1, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel4.add((Component)jPanel3, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.fieldsPanel = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(5, 3, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel3.add((Component)jPanel2, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.lName = jLabel5 = new JLabel();
        jLabel5.setText("Name");
        jPanel2.add((Component)jLabel5, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfName = jTextField4 = new JTextField();
        jPanel2.add((Component)jTextField4, new GridConstraints(0, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.lSurname = jLabel4 = new JLabel();
        jLabel4.setText("Surname");
        jPanel2.add((Component)jLabel4, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfSurname = jTextField3 = new JTextField();
        jPanel2.add((Component)jTextField3, new GridConstraints(1, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.lLogin = jLabel3 = new JLabel();
        jLabel3.setText("Login");
        jPanel2.add((Component)jLabel3, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfLogin = jTextField2 = new JTextField();
        jTextField2.setText("");
        jPanel2.add((Component)jTextField2, new GridConstraints(2, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.lPassword = jLabel2 = new JLabel();
        jLabel2.setText("Password");
        jPanel2.add((Component)jLabel2, new GridConstraints(3, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfPassword = jTextField = new JTextField();
        jPanel2.add((Component)jTextField, new GridConstraints(3, 1, 1, 2, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.rbtnUser = jRadioButton2 = new JRadioButton();
        jRadioButton2.setText("User");
        jPanel2.add((Component)jRadioButton2, new GridConstraints(4, 1, 1, 1, 8, 0, 3, 0, null, null, null));
        this.rbtnAdmin = jRadioButton = new JRadioButton();
        jRadioButton.setText("Admin");
        jPanel2.add((Component)jRadioButton, new GridConstraints(4, 2, 1, 1, 8, 0, 3, 0, null, null, null));
        this.lType = jLabel = new JLabel();
        jLabel.setText("Choose one");
        jPanel2.add((Component)jLabel, new GridConstraints(4, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.btnPanel = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 3, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel3.add((Component)jPanel, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.btnOk = jButton3 = new JButton();
        jButton3.setText("Ok");
        jPanel.add((Component)jButton3, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnClear = jButton2 = new JButton();
        jButton2.setText("Clear");
        jPanel.add((Component)jButton2, new GridConstraints(0, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnCancel = jButton = new JButton();
        jButton.setText("Cancel");
        jPanel.add((Component)jButton, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton2);
        buttonGroup.add(jRadioButton);
    }

    public JComponent $$$getRootComponent$$$() {
        return this.panel1;
    }
}
