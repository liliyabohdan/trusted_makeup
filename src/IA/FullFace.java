package IA;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class FullFace {
    private DefaultComboBoxModel l;
    private DefaultComboBoxModel e;
    private DefaultComboBoxModel f;
    private JPanel pMain;
    private JPanel pTable;
    private JPanel pEdit;
    private JPanel pButtons;
    private JTable table1;
    private JButton btnBack;
    private JButton btnAdd;
    private JButton btnRemove;
    private JComboBox cbEye;
    private JComboBox cbFace;
    private JComboBox cbLips;
    private JTextField tfName;
    private JLabel lEye;
    private JLabel lFace;
    private JLabel lLips;
    private JLabel lName;
    DefaultTableModel model;
    private Window window;

    private Face face;
    private Lips lips;
    private Eyes eyes;
    String LOGIN;

    int addThisLID;
    int addThisFID;
    int addThisEID;

    public FullFace(){
        $$$setupUI$$$();
        LOGIN=Login.getLOGIN();
        window = new Window();
        window.setContentPane(pMain);
        window.setTitle("Full Face sets");
        GetLipP();
        GetEyeP();
        GetFaceP();
        cbEye.setModel(e);
        cbLips.setModel(l);
        cbFace.setModel(f);
        DataToTable();
        window.setVisible(true);

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Main();
                window.dispose();
            }
        });

        table1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int viewRowIndex = table1.getSelectedRow();
                    if (viewRowIndex >= 0) { // Check if a row is actually selected
                        // Convert the view index to model index in case the table is sorted or filtered
                        int modelRowIndex = table1.convertRowIndexToModel(viewRowIndex);
                        // Assuming the ID is in the first column, fetch the value
                        Object idValue = table1.getModel().getValueAt(modelRowIndex, 1);
                        Object name_ff=table1.getModel().getValueAt(modelRowIndex,0);


                        btnRemove.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (idValue != null) {
                                    try {
                                        RemoveProduct(idValue.toString(), name_ff.toString(), LOGIN);
                                        JOptionPane.showMessageDialog(null, "The FullFace set has been removed");
                                    } catch (SQLException ex) {
                                        ex.printStackTrace(); // Consider showing an error message to the user
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Select a product to all set");
                                }
                            }
                        });


                    }

                }
            }
        });

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name_ff=tfName.getText();
                if ((name_ff != null) || (addThisLID != 0) || (addThisFID != 0) || (addThisEID != 0)) {
                    try {
                        AddProduct(name_ff, addThisLID, addThisEID, addThisFID, LOGIN);
                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                    JOptionPane.showMessageDialog(null, "The FullFace set has been added");
                } else {
                    JOptionPane.showMessageDialog(null, "Select 3 products and name a new set");
                }
            }
        });
    }

public void AddProduct(String name_ff, int addThisLID, int addThisEID, int addThisFID, String LOGIN) throws SQLException {
    Connection connection = null;
    ConnectionSettings settings = new ConnectionSettings();
    try {
        connection = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
        String selectQuery = "SELECT p_id FROM Person WHERE p_login = ?";
        PreparedStatement selectStmt = connection.prepareStatement(selectQuery);
        selectStmt.setString(1, LOGIN);
        ResultSet rs = selectStmt.executeQuery();
        //now we have user_id

        if (rs.next()) {
            int userId = rs.getInt("p_id");

            String updateQuery = "INSERT INTO FullFace (name_ff,user_id,product_id ) VALUES (?,?,?)";
            PreparedStatement updateStmt = connection.prepareStatement(updateQuery);
            updateStmt.setString(1, name_ff);
            updateStmt.setString(2, String.valueOf(userId));
            updateStmt.setString(3, String.valueOf(addThisLID));
            updateStmt.executeUpdate();

            updateQuery = "INSERT INTO FullFace (name_ff,user_id,product_id ) VALUES (?,?,?)";
            updateStmt = connection.prepareStatement(updateQuery);
            updateStmt.setString(1, name_ff);
            updateStmt.setString(2, String.valueOf(userId));
            updateStmt.setString(3, String.valueOf(addThisEID));
            updateStmt.executeUpdate();

            updateQuery = "INSERT INTO FullFace (name_ff,user_id,product_id ) VALUES (?,?,?)";
            updateStmt = connection.prepareStatement(updateQuery);
            updateStmt.setString(1, name_ff);
            updateStmt.setString(2, String.valueOf(userId));
            updateStmt.setString(3, String.valueOf(addThisFID));
            updateStmt.executeUpdate();
            updateStmt.close();

            DataToTable();
        }
        selectStmt.close();
    } catch (SQLException e) {
        e.printStackTrace(); // Consider more robust exception handling
    } finally {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
    public void RemoveProduct(String idValue, String name_ff, String LOGIN) throws SQLException {
        Connection connection = null;
        ConnectionSettings settings = new ConnectionSettings();
        try {
            connection = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            String selectQuery = "SELECT p_id FROM Person WHERE p_login = ?";
            PreparedStatement selectStmt = connection.prepareStatement(selectQuery);
            selectStmt.setString(1, LOGIN);
            ResultSet rs = selectStmt.executeQuery();
            //now we have user_id

            if (rs.next()) {
                int userId = rs.getInt("p_id");
                String updateQuery = "DELETE FROM FullFace WHERE name_ff = ? AND user_id = ?";
                PreparedStatement updateStmt = connection.prepareStatement(updateQuery);
                updateStmt.setString(1, name_ff);
                updateStmt.setString(2, String.valueOf(userId));
                updateStmt.executeUpdate();
                updateStmt.close();
                DataToTable();
            }

            selectStmt.close();
        } catch (SQLException e) {
            e.printStackTrace(); // Consider more robust exception handling
        } finally {
            if (connection != null) connection.close();
        }
    }



    public void GetLipP(){
        ConnectionSettings settings = new ConnectionSettings();
        l =new DefaultComboBoxModel();
        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();

            ResultSet rsta_lip = sta.executeQuery("SELECT id_product, name_product, description, price, table_type.type_name, table_mua.name_mua, table_brand.name_brand\n" +
                    "FROM Product\n" +
                    "JOIN table_type ON Product.type_product = table_type.id_type\n" +
                    "JOIN table_mua ON Product.mua = table_mua.id_mua\n" +
                    "JOIN table_brand ON Product.brand = table_brand.id_brand\n" +
                    "WHERE Product.zone = 1;\n");


            while(rsta_lip.next()){
                Lips lipProduct=new Lips(rsta_lip.getInt("id_product"), rsta_lip.getString("name_product"),
                        rsta_lip.getString("description"),
                        rsta_lip.getInt("price"), rsta_lip.getString("type_name"),
                        rsta_lip.getString("name_mua"),rsta_lip.getString("name_brand"));
                l.addElement(lipProduct.getName());
                addThisLID=lipProduct.getID();
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public void GetEyeP(){
        ConnectionSettings settings = new ConnectionSettings();
        e =new DefaultComboBoxModel();
        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();

            ResultSet rsta_eye = sta.executeQuery("SELECT id_product, name_product, description, price, table_type.type_name, table_mua.name_mua, table_brand.name_brand\n" +
                    "FROM Product\n" +
                    "JOIN table_type ON Product.type_product = table_type.id_type\n" +
                    "JOIN table_mua ON Product.mua = table_mua.id_mua\n" +
                    "JOIN table_brand ON Product.brand = table_brand.id_brand\n" +
                    "WHERE Product.zone = 2;\n");

            while(rsta_eye.next()){
                Eyes eyeProduct=new Eyes(rsta_eye.getInt("id_product"),
                        rsta_eye.getString("name_product"), rsta_eye.getString("description"),
                        rsta_eye.getInt("price"), rsta_eye.getString("type_name"),
                        rsta_eye.getString("name_mua"),rsta_eye.getString("name_brand"));
                e.addElement(eyeProduct.getName());
                 addThisEID=eyeProduct.getID();
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public void GetFaceP(){
        ConnectionSettings settings = new ConnectionSettings();
        f =new DefaultComboBoxModel();
        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();

            ResultSet rsta_face = sta.executeQuery("SELECT id_product, name_product, description, price, table_type.type_name, table_mua.name_mua, table_brand.name_brand\n" +
                    "FROM Product\n" +
                    "JOIN table_type ON Product.type_product = table_type.id_type\n" +
                    "JOIN table_mua ON Product.mua = table_mua.id_mua\n" +
                    "JOIN table_brand ON Product.brand = table_brand.id_brand\n" +
                    "WHERE Product.zone = 3;\n");

            while(rsta_face.next()){
                Face faceProduct = new Face(rsta_face.getInt("id_product"), rsta_face.getString("name_product"), rsta_face.getString("description"),rsta_face.getInt("price"), rsta_face.getString("type_name"), rsta_face.getString("name_mua"),rsta_face.getString("name_brand"));
                f.addElement(faceProduct.getName());
                addThisFID=faceProduct.getID();
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
    private void DataToTable() {
        model = new DefaultTableModel();
        table1.setModel(model);
        Connection connection = null;
        ConnectionSettings settings = new ConnectionSettings();
        try {
            connection = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            String selectQuery = "SELECT p_id FROM Person WHERE p_login = ?";
            PreparedStatement selectStmt = connection.prepareStatement(selectQuery);
            selectStmt.setString(1, LOGIN);
            ResultSet rs = selectStmt.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("p_id"); // Assuming p_id is an integer

                String sql = "SELECT name_ff, product_id, Product.name_product " +
                        "FROM FullFace " +
                        "JOIN Product ON FullFace.product_id = Product.id_product WHERE user_id=?";
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setInt(1, userId); // Set the user_id parameter
                ResultSet resultSet = statement.executeQuery();
                ResultSetMetaData resultsMeta = resultSet.getMetaData();
                int c = resultsMeta.getColumnCount();
                String[] cName = new String[c];
                for (int i = 0; i < c; i++) {
                    cName[i] = resultsMeta.getColumnName(i + 1);
                }
                model.setColumnIdentifiers(cName);

                while (resultSet.next()) {
                    Object[] row = new Object[c];
                    for (int i = 0; i < c; i++) {
                        row[i] = resultSet.getObject(i + 1);
                    }
                    model.addRow(row);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Consider more robust exception handling
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // Table visual formatting
        table1.setShowGrid(true);
        table1.setGridColor(Color.BLACK);
        table1.setRowSelectionAllowed(true);
        table1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void $$$setupUI$$$() {
        JButton jButton;
        JButton jButton2;
        JButton jButton3;
        JPanel jPanel;
        JTextField jTextField;
        JLabel jLabel;
        JLabel jLabel2;
        JComboBox jComboBox;
        JComboBox jComboBox2;
        JLabel jLabel3;
        JComboBox jComboBox3;
        JLabel jLabel4;
        JPanel jPanel2;
        JTable jTable;
        JPanel jPanel3;
        JPanel jPanel4;
        this.pMain = jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(2, 2, new Insets(10, 10, 10, 10), -1, -1, false, false));
        this.pTable = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(1, 1, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel4.add((Component)jPanel3, new GridConstraints(0, 1, 2, 1, 0, 3, 3, 3, null, null, null));
        JScrollPane jScrollPane = new JScrollPane();
        jPanel3.add((Component)jScrollPane, new GridConstraints(0, 0, 1, 1, 0, 3, 7, 7, null, null, null));
        this.table1 = jTable = new JTable();
        jScrollPane.setViewportView(jTable);
        this.pEdit = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(4, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel4.add((Component)jPanel2, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.lEye = jLabel4 = new JLabel();
        jLabel4.setText("Eye product");
        jPanel2.add((Component)jLabel4, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.cbEye = jComboBox3 = new JComboBox();
        jPanel2.add(jComboBox3, new GridConstraints(1, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.lFace = jLabel3 = new JLabel();
        jLabel3.setText("Face product");
        jPanel2.add((Component)jLabel3, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.cbFace = jComboBox2 = new JComboBox();
        jPanel2.add(jComboBox2, new GridConstraints(2, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.cbLips = jComboBox = new JComboBox();
        jPanel2.add(jComboBox, new GridConstraints(3, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.lLips = jLabel2 = new JLabel();
        jLabel2.setText("Lip product");
        jPanel2.add((Component)jLabel2, new GridConstraints(3, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.lName = jLabel = new JLabel();
        jLabel.setText("Full Face name");
        jPanel2.add((Component)jLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfName = jTextField = new JTextField();
        jPanel2.add((Component)jTextField, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.pButtons = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(3, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel4.add((Component)jPanel, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.btnBack = jButton3 = new JButton();
        jButton3.setText("Back");
        jPanel.add((Component)jButton3, new GridConstraints(2, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnAdd = jButton2 = new JButton();
        jButton2.setText("Add");
        jPanel.add((Component)jButton2, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnRemove = jButton = new JButton();
        jButton.setText("Remove");
        jPanel.add((Component)jButton, new GridConstraints(1, 0, 1, 1, 0, 1, 3, 0, null, null, null));
    }

    public JComponent $$$getRootComponent$$$() {
        return this.pMain;
    }
}
