package IA;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EditMain {
    private DefaultComboBoxModel zoneModel;
    private DefaultComboBoxModel brandModel;
    private DefaultComboBoxModel typeModel;
    private DefaultComboBoxModel MUAModel;
    private JTable table1;
    private JPanel pMain;
    private JPanel pTable;
    private JPanel pEdit;
    private JTextField tfID;
    private JTextField tfName;
    private JTextField tfDesc;
    private JTextField tfPrice;
    private JTextField tfType;
    private JTextField tfMUA;
    private JButton btnEnter;
    private JButton btnClear;
    private JButton btnLogout;
    private JLabel lID;
    private JLabel lName;
    private JLabel lDesc;
    private JLabel lPrice;
    private JLabel lType;
    private JLabel lMUA;
    private JTextField tfBrand;
    private JTextField tfZone;
    private JLabel Zone;
    private JButton btnDelete;
    private JComboBox cbZone;
    private JComboBox cbBrand;
    private JComboBox cbMUA;
    private JComboBox cbType;
    private Window window;
    DefaultTableModel model;
private int zone;
    public EditMain(){
        $$$setupUI$$$();
        table1.setFocusable(true);
        tfID.setEditable(false);
        zoneModel = new DefaultComboBoxModel();
        getZones();
        brandModel = new DefaultComboBoxModel();
        getBrands();
        MUAModel = new DefaultComboBoxModel();
        getMUAs();
        typeModel = new DefaultComboBoxModel();
        getTypes();
        Window window = new Window();
        window.setContentPane(pMain);
        String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                "FROM Product " +
                "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                "JOIN table_type ON Product.type_product = table_type.id_type " +
                "JOIN table_mua ON Product.mua=id_mua " +
                "JOIN table_brand ON Product.brand=id_brand";
        cbZone.setModel(zoneModel);
        cbBrand.setModel(brandModel);
        cbMUA.setModel(MUAModel);
        cbType.setModel(typeModel);
        SeeProducts(sql);
        window.setVisible(true);
        JOptionPane.showMessageDialog(null, "Select a product entry and press Enter key to edit");

        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Login();
                window.dispose();
            }
        });


        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tfType.setText("");
                tfPrice.setText("");
                tfBrand.setText("");
                tfMUA.setText("");
                tfDesc.setText("");
                tfID.setText("");
                tfName.setText("");
            }
        });

        //gets ID of the selected product, so far braceses workerd
        table1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int viewRowIndex = table1.getSelectedRow();
                    if (viewRowIndex >= 0) { // Check if a row is actually selected
                        // Convert the view index to model index in case the table is sorted or filtered
                        int modelRowIndex = table1.convertRowIndexToModel(viewRowIndex);
                        // Assuming the ID is in the first column, fetch the value
                        Object idValue = table1.getModel().getValueAt(modelRowIndex, 0);

                        btnDelete.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (idValue != null) {
                                    DeleteProduct(idValue.toString());
                                    SeeProducts(sql);
                                    JOptionPane.showMessageDialog(null, "The product has been removed from the database");
                                } else {
                                    JOptionPane.showMessageDialog(null, "Select a product to remove");
                                }
                            }
                        });
                    }

                }
            }
        });
        table1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int viewRowIndex = table1.getSelectedRow();
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (viewRowIndex >= 0) { // Check if a row is actually selected
                        int modelRowIndex = table1.convertRowIndexToModel(viewRowIndex);
                        Object idValue = table1.getModel().getValueAt(modelRowIndex, 0);
                        Object name = table1.getModel().getValueAt(modelRowIndex, 1); // Name
                        Object desc = table1.getModel().getValueAt(modelRowIndex, 2); // Description
                        Object price = table1.getModel().getValueAt(modelRowIndex, 3); // Price
                        Object type = table1.getModel().getValueAt(modelRowIndex, 4);
                        Object mua = table1.getModel().getValueAt(modelRowIndex, 5);
                        Object brand = table1.getModel().getValueAt(modelRowIndex, 6);
                        Object zone = table1.getModel().getValueAt(modelRowIndex, 7); //
                        // Set the text fields
                        tfID.setText(idValue.toString());
                        tfName.setText(name.toString());
                        tfDesc.setText(desc.toString());
                        tfPrice.setText(price.toString());
                        tfType.setText(type.toString());
                        tfMUA.setText(mua.toString());
                        tfBrand.setText(brand.toString());

                        // Set the correct zone in the JComboBox
                        for (int i = 0; i < cbZone.getModel().getSize(); i++) {
                            if (cbZone.getItemAt(i).toString().equals(zone.toString())) {
                                cbZone.setSelectedIndex(i);
                                break;
                            }
                        }

                        e.consume(); // Prevent the default behavior of the Enter key in the table
                    }
                }
            }
            });

        btnEnter.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                            int viewRowIndex = table1.getSelectedRow();
                            if (viewRowIndex != -1) { // Check if a row is selected
                                int modelRowIndex = table1.convertRowIndexToModel(viewRowIndex);
                                Object idValue = table1.getModel().getValueAt(modelRowIndex, 0);
                                if (idValue != null) {
                                    try {
                                        updateExistingProduct(Integer.parseInt(idValue.toString()));
                                        JOptionPane.showMessageDialog(null, "Product updated successfully.");
                                    } catch (NumberFormatException ex) {
                                        JOptionPane.showMessageDialog(null, "Make sure you selected a product.");
                                    }
                                }
                            }
                                // Logic to add a new product goes here
                            else addNewProduct();
                            SeeProducts(sql);
                }
            });

    }

    private void addNewProduct() {
        ConnectionSettings settings = new ConnectionSettings();
        String sqlInsert = "INSERT INTO Product (name_product, description, price, type_product, mua, brand, zone) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
             PreparedStatement pstmt = conn.prepareStatement(sqlInsert)) {

            // Set parameters for the insert statement from text fields
            pstmt.setString(1, tfName.getText());
            pstmt.setString(2, tfDesc.getText());
            pstmt.setDouble(3, Double.parseDouble(tfPrice.getText()));

            Type selectedType = (Type) cbType.getSelectedItem();
            if (selectedType != null) {
                pstmt.setInt(4, selectedType.getId_type()); // Correctly using the Type's ID
            } else {
                JOptionPane.showMessageDialog(null, "Please select a valid type.");
                return;
            }

            MUA selectedMUA = (MUA) cbMUA.getSelectedItem();
            if (selectedMUA != null) {
                pstmt.setInt(5, selectedMUA.getId_mua()); // Correctly using the MUA's ID
            } else {
                JOptionPane.showMessageDialog(null, "Please select a valid MUA.");
                return;
            }


            Brand selectedBrand = (Brand) cbBrand.getSelectedItem();
            if (selectedBrand != null) {
                pstmt.setInt(6, selectedBrand.getId_brand()); // Correctly using the Brand's ID
            } else {
                JOptionPane.showMessageDialog(null, "Please select a valid brand.");
                return;
            }


            // Cast the selected item to Zone and get the id_zone value
            Zone selectedZone = (Zone) cbZone.getSelectedItem();
            if (selectedZone != null) {
                pstmt.setInt(7, selectedZone.getId_zone()); // Correctly using the Zone's ID
            } else {
                JOptionPane.showMessageDialog(null, "Please select a valid zone.");
                return; // Exit the method to avoid executing the insert with invalid data
            }




            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Product added successfully!");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error adding product: " + ex.getMessage());
        }
    }

    private void updateExistingProduct(int productId) {
        ConnectionSettings settings = new ConnectionSettings();

        // SQL update statements for each table
        String sqlUpdateType = "UPDATE table_type SET type_name = ? " +
                "WHERE id_type = (SELECT type_product FROM Product WHERE id_product = ?)";
        String sqlUpdateMUA = "UPDATE table_mua SET name_mua = ? " +
                "WHERE id_mua = (SELECT mua FROM Product WHERE id_product = ?)";
        String sqlUpdateBrand = "UPDATE table_brand SET name_brand = ? " +
                "WHERE id_brand = (SELECT brand FROM Product WHERE id_product = ?)";
        String sqlUpdateProduct = "UPDATE Product SET name_product = ?, description = ?, price = ?, " +
                "type_product = (SELECT id_type FROM table_type WHERE type_name = ?), " +
                "mua = (SELECT id_mua FROM table_mua WHERE name_mua = ?), " +
                "brand = (SELECT id_brand FROM table_brand WHERE name_brand = ?), " +
                "zone = ? WHERE id_product = ?";

        try (Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd)) {
            conn.setAutoCommit(false); // Start transaction

            // Update table_type
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdateType)) {
                pstmt.setString(1, tfType.getText());
                pstmt.setInt(2, productId);
                pstmt.executeUpdate();
            }

            // Update table_mua
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdateMUA)) {
                pstmt.setString(1, tfMUA.getText());
                pstmt.setInt(2, productId);
                pstmt.executeUpdate();
            }

            // Update table_brand
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdateBrand)) {
                pstmt.setString(1, tfBrand.getText());
                pstmt.setInt(2, productId);
                pstmt.executeUpdate();
            }

            // Finally, update the Product table
            try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdateProduct)) {
                Zone selectedZone;
                selectedZone = (Zone) cbZone.getSelectedItem();
                pstmt.setString(1, tfName.getText());
                pstmt.setString(2, tfDesc.getText());
                pstmt.setDouble(3, Double.parseDouble(tfPrice.getText()));
                pstmt.setString(4, tfType.getText()); // Assuming this is the type name to look up its ID
                pstmt.setString(5, tfMUA.getText()); // Assuming this is the MUA name to look up its ID
                pstmt.setString(6, tfBrand.getText()); // Assuming this is the brand name to look up its ID
                pstmt.setInt(7, selectedZone.getId_zone()); // Directly setting the zone ID
                pstmt.setInt(8, productId);
                pstmt.executeUpdate();
            }

            conn.commit(); // Commit the transaction
            JOptionPane.showMessageDialog(null, "Product updated successfully!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }



    public void DeleteProduct(String idValue){
        ConnectionSettings settings = new ConnectionSettings();
        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            PreparedStatement ps = conn.prepareStatement("DELETE FROM Product WHERE id_product=?");
            ps.setInt(1, Integer.parseInt(idValue));
            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception throwables) {
            throwables.printStackTrace();
        }
    }
    public void getZones(){
        ConnectionSettings settings = new ConnectionSettings();

        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();
            ResultSet rsta= sta.executeQuery("SELECT id_zone, name_zone FROM table_zone");

            while(rsta.next()) {
                zoneModel.addElement(new Zone(rsta.getInt("id_zone"), rsta.getString("name_zone")));
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public void getBrands(){
        ConnectionSettings settings = new ConnectionSettings();

        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();
            ResultSet rsta= sta.executeQuery("SELECT id_brand, name_brand FROM table_brand");

            while(rsta.next()) {
                brandModel.addElement(new Brand(rsta.getInt("id_brand"), rsta.getString("name_brand")));
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public void getTypes(){
        ConnectionSettings settings = new ConnectionSettings();

        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();
            ResultSet rsta= sta.executeQuery("SELECT id_type, type_name FROM table_type");

            while(rsta.next()) {
                typeModel.addElement(new Type(rsta.getInt("id_type"), rsta.getString("type_name")));
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public void getMUAs(){
        ConnectionSettings settings = new ConnectionSettings();

        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement sta= conn.createStatement();
            ResultSet rsta= sta.executeQuery("SELECT id_mua, name_mua FROM table_mua");

            while(rsta.next()) {
                MUAModel.addElement(new MUA(rsta.getInt("id_mua"), rsta.getString("name_mua")));
            }
            conn.close();
        }
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public void SeeProducts(String sql){
        model = new DefaultTableModel();
        table1.setModel(model);
        ConnectionSettings settings = new ConnectionSettings();
        try {
            Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            Statement stm = conn.createStatement();
            PreparedStatement statement= conn.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            ResultSetMetaData resultsMeta = resultSet.getMetaData();
            DefaultTableModel model = (DefaultTableModel) table1.getModel();
            int c = resultsMeta.getColumnCount();
            String[] cName=new String[c];
            for(int i=0;i<c;i++) {
                cName[i] = resultsMeta.getColumnName(i + 1);
            }
            model.setColumnIdentifiers(cName);
            String id_product, name_product, description, price, type_product, mua, brand, zone;
            while (resultSet.next()){

                id_product=resultSet.getString(1);
                name_product=resultSet.getString(2);
                description=resultSet.getString(3);
                price=resultSet.getString(4);
                type_product= resultSet.getString(5);
                mua=resultSet.getString(6);
                brand=resultSet.getString(7);
                zone=resultSet.getString(8);
                String[] r = {id_product, name_product, description, price, type_product, mua, brand, zone};
                model.addRow(r);
            }

            for (int i = 0; i < table1.getColumnCount(); i++) {
                TableColumn column = table1.getColumnModel().getColumn(i);
                if (i == 0 || i == 3) {
                    column.setPreferredWidth(15); // smaller width for specific columns
                }
                if (i==1 || i==2){
                    column.setPreferredWidth(300); // bigger width for specific columns
                }else {
                    column.setPreferredWidth(80);
                }
            }
            applyTextAreaRenderer();


            resultSet.close();
            stm.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        //table visual formatting
        table1.setShowGrid(true);
        table1.setGridColor(Color.BLACK);
        table1.setRowSelectionAllowed(true);
        table1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);


    }
    public void applyTextAreaRenderer() { //making multiple lines for the description of the products
        table1.getColumnModel().getColumn(2).setCellRenderer(new TextAreaRenderer());
        table1.setRowHeight(60);
    }

    private void $$$setupUI$$$() {
        JButton jButton;
        JButton jButton2;
        JButton jButton3;
        JButton jButton4;
        JComboBox jComboBox;
        JComboBox jComboBox2;
        JComboBox jComboBox3;
        JComboBox jComboBox4;
        JLabel jLabel;
        JTextField jTextField;
        JLabel jLabel2;
        JLabel jLabel3;
        JLabel jLabel4;
        JTextField jTextField2;
        JLabel jLabel5;
        JTextField jTextField3;
        JLabel jLabel6;
        JTextField jTextField4;
        JLabel jLabel7;
        JPanel jPanel;
        JTable jTable;
        JPanel jPanel2;
        JPanel jPanel3;
        this.pMain = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(7, 2, new Insets(10, 10, 10, 10), -1, -1, false, false));
        this.pTable = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 1, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel3.add((Component)jPanel2, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        JScrollPane jScrollPane = new JScrollPane();
        jPanel2.add((Component)jScrollPane, new GridConstraints(0, 0, 1, 1, 0, 3, 7, 7, null, null, null));
        this.table1 = jTable = new JTable();
        jScrollPane.setViewportView(jTable);
        this.pEdit = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel3.add((Component)jPanel, new GridConstraints(1, 0, 6, 1, 0, 3, 3, 3, null, null, null));
        JPanel jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(8, 2, new Insets(0, 0, 0, 0), -1, -1, false, false));
        jPanel.add((Component)jPanel4, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.lID = jLabel7 = new JLabel();
        jLabel7.setText("ID");
        jPanel4.add((Component)jLabel7, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfID = jTextField4 = new JTextField();
        jPanel4.add((Component)jTextField4, new GridConstraints(0, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.lName = jLabel6 = new JLabel();
        jLabel6.setText("Name");
        jPanel4.add((Component)jLabel6, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfName = jTextField3 = new JTextField();
        jPanel4.add((Component)jTextField3, new GridConstraints(1, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.lDesc = jLabel5 = new JLabel();
        jLabel5.setText("Description");
        jPanel4.add((Component)jLabel5, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfDesc = jTextField2 = new JTextField();
        jPanel4.add((Component)jTextField2, new GridConstraints(2, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        this.lPrice = jLabel4 = new JLabel();
        jLabel4.setText("Price, USD");
        jPanel4.add((Component)jLabel4, new GridConstraints(3, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.lType = jLabel3 = new JLabel();
        jLabel3.setText("Type");
        jPanel4.add((Component)jLabel3, new GridConstraints(4, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.lMUA = jLabel2 = new JLabel();
        jLabel2.setText("MUA");
        jPanel4.add((Component)jLabel2, new GridConstraints(5, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfPrice = jTextField = new JTextField();
        jPanel4.add((Component)jTextField, new GridConstraints(3, 1, 1, 1, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        JLabel jLabel8 = new JLabel();
        jLabel8.setText("Brand");
        jPanel4.add((Component)jLabel8, new GridConstraints(6, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.Zone = jLabel = new JLabel();
        jLabel.setText("Zone");
        jPanel4.add((Component)jLabel, new GridConstraints(7, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.cbZone = jComboBox4 = new JComboBox();
        jPanel4.add(jComboBox4, new GridConstraints(7, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.cbBrand = jComboBox3 = new JComboBox();
        jPanel4.add(jComboBox3, new GridConstraints(6, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.cbMUA = jComboBox2 = new JComboBox();
        jPanel4.add(jComboBox2, new GridConstraints(5, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.cbType = jComboBox = new JComboBox();
        jPanel4.add(jComboBox, new GridConstraints(4, 1, 1, 1, 8, 1, 2, 0, null, null, null));
        this.btnEnter = jButton4 = new JButton();
        jButton4.setText("Enter");
        jPanel3.add((Component)jButton4, new GridConstraints(1, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnLogout = jButton3 = new JButton();
        jButton3.setText("Logout");
        jPanel3.add((Component)jButton3, new GridConstraints(4, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnClear = jButton2 = new JButton();
        jButton2.setText("Clear");
        jPanel3.add((Component)jButton2, new GridConstraints(2, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnDelete = jButton = new JButton();
        jButton.setText("Delete");
        jPanel3.add((Component)jButton, new GridConstraints(3, 1, 1, 1, 0, 1, 3, 0, null, null, null));
    }

    public JComponent $$$getRootComponent$$$() {
        return this.pMain;
    }
}
