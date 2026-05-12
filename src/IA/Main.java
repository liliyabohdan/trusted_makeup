package IA;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    private DefaultTableModel model;
    private JPanel mainPanel;
    private JPanel pFilters;
    private JPanel pButtons;
    private JPanel pTable;
    private JButton btnAddToFavorite;
    private JButton btnRemoveFromFavorite;
    private JButton btnLogOut;
    private JRadioButton rbtnAscending;
    private JTextField tfPrice;
    private JRadioButton rbtnLips;
    private JRadioButton rbtnEyes;
    private JRadioButton rbtnFace;
    private JRadioButton rbtnDescending;
    private JTable table1;
    private javax.swing.JScrollPane JScrollPane;
    private JButton btnEnter;
    private JButton btnClear;
    private JButton btnView;
    private JButton btnff;

    private Window window;
    private String sql;
    private String addFav;



    public Main(){
        $$$setupUI$$$();
        window = new Window();
        window.setContentPane(mainPanel);
        window.setVisible(true);
        window.setTitle("Choose your products");
        String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                "FROM Product " +
                "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                "JOIN table_type ON Product.type_product = table_type.id_type " +
                "JOIN table_mua ON Product.mua=id_mua " +
                "JOIN table_brand ON Product.brand=id_brand";
        SeeProducts(sql);


        btnLogOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Login();
                window.dispose();
            }
        });


        rbtnAscending.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Ascending();
                rbtnAscending.setSelected(false);
            }
        });
        rbtnDescending.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Descending();
                rbtnDescending.setSelected(false);
            }
        });

        btnEnter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String priceMax = tfPrice.getText();
                try {
                    int maxPrice = Integer.parseInt(priceMax);
                    String sql = "SELECT id_product, name_product, description, price, table_type.type_name, " +
                            "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                            "FROM Product " +
                            "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                            "JOIN table_type ON Product.type_product = table_type.id_type " +
                            "JOIN table_mua ON Product.mua=id_mua " +
                            "JOIN table_brand ON Product.brand=id_brand " +
                            "WHERE price BETWEEN 0 and " + maxPrice;
                    SeeProducts(sql);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number for max price.");
                }
            }
        });
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                        "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                        "FROM Product " +
                        "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                        "JOIN table_type ON Product.type_product = table_type.id_type " +
                        "JOIN table_mua ON Product.mua=id_mua " +
                        "JOIN table_brand ON Product.brand=id_brand ";
                SeeProducts(sql);
                tfPrice.setText("");
            }
        });

        //gets ID of the selected product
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

                        btnAddToFavorite.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {

                                if (idValue != null) {
                                    try {
                                        AddProduct(idValue.toString(), Login.getLOGIN()); // Pass idValue and LOGIN directly
                                    } catch (SQLException ex) {
                                        throw new RuntimeException(ex);
                                    }
                                    JOptionPane.showMessageDialog(btnAddToFavorite, "The product has been added");

                                }
                                else {
                                    JOptionPane.showMessageDialog(btnAddToFavorite, "Select the product");
                                }
                            }
                        });

                        btnRemoveFromFavorite.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                if (idValue != null) {
                                    try {
                                        RemoveProduct(idValue.toString(), Login.getLOGIN());
                                        JOptionPane.showMessageDialog(null, "The product has been removed from favorites");
                                        String refreshSql = constructFavProductsQuery();
                                        if (refreshSql != null) SeeProducts(refreshSql);
                                        else SeeProducts("SELECT id_product, name_product, description, price, table_type.type_name, table_mua.name_mua, table_brand.name_brand, table_zone.name_zone FROM Product JOIN table_zone ON Product.zone=table_zone.id_zone JOIN table_type ON Product.type_product = table_type.id_type JOIN table_mua ON Product.mua=id_mua JOIN table_brand ON Product.brand=id_brand");
                                    } catch (SQLException ex) {
                                        ex.printStackTrace();
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(null, "Select a product to remove");
                                }
                            }
                        });
                    }

                }
            }
        });

        rbtnLips.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                        "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                        "FROM Product " +
                        "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                        "JOIN table_type ON Product.type_product = table_type.id_type " +
                        "JOIN table_mua ON Product.mua=id_mua " +
                        "JOIN table_brand ON Product.brand=id_brand " +
                        " WHERE table_zone.name_zone='Lips' ";
                SeeProducts(sql);
            }
        });

        rbtnEyes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                        "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                        "FROM Product " +
                        "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                        "JOIN table_type ON Product.type_product = table_type.id_type " +
                        "JOIN table_mua ON Product.mua=id_mua " +
                        "JOIN table_brand ON Product.brand=id_brand " +
                        " WHERE table_zone.name_zone='Eyes' ";
                SeeProducts(sql);
            }
        });

        rbtnFace.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                        "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                        "FROM Product " +
                        "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                        "JOIN table_type ON Product.type_product = table_type.id_type " +
                        "JOIN table_mua ON Product.mua=id_mua " +
                        "JOIN table_brand ON Product.brand=id_brand " +
                        " WHERE table_zone.name_zone='Face' ";
                SeeProducts(sql);
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql = constructFavProductsQuery();
                if (sql != null){
                    SeeProducts(sql);
                } else {
                    JOptionPane.showMessageDialog(null, "No favorite products found or unable to construct query.");
                }
            }
        });

        btnff.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new FullFace();
                window.dispose();
            }
        });
    }
    public void RemoveProduct(String idValue, String LOGIN) throws SQLException {
        Connection connection = null;
        ConnectionSettings settings = new ConnectionSettings();
        try {
            connection = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            String selectQuery = "SELECT p_id, p_fav FROM Person WHERE p_login = ?";
            PreparedStatement selectStmt = connection.prepareStatement(selectQuery);
            selectStmt.setString(1, LOGIN);
            ResultSet rs = selectStmt.executeQuery();

            if (rs.next()) {
                int pId = rs.getInt("p_id");
                String currentFav = rs.getString("p_fav");
                // Assuming idValue is not null and is correctly formatted
                String newFav = Arrays.stream(currentFav.split(","))
                        .filter(id -> !id.equals(idValue))  // Remove the matching ID
                        .collect(Collectors.joining(","));  // Rejoin remaining IDs

                String updateQuery = "UPDATE Person SET p_fav = ? WHERE p_id = ?";
                PreparedStatement updateStmt = connection.prepareStatement(updateQuery);
                updateStmt.setString(1, newFav);
                updateStmt.setInt(2, pId);
                updateStmt.executeUpdate();
                updateStmt.close();
            }

            selectStmt.close();
        } catch (SQLException e) {
            e.printStackTrace(); // Consider more robust exception handling
        } finally {
            if (connection != null) connection.close();
        }
    }
    public String constructFavProductsQuery() {
        String pFav = ""; // Placeholder for p_fav string
        ConnectionSettings settings = new ConnectionSettings();
        try (Connection conn = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
             PreparedStatement stmt = conn.prepareStatement("SELECT p_fav FROM Person WHERE p_login = ?")) {
            stmt.setString(1, Login.getLOGIN());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                pFav = rs.getString("p_fav");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        if (pFav.isEmpty()) return null;
        List<String> productIds = Arrays.asList(pFav.split(","));
        String joinedProductIds = String.join(",", productIds);



        // Assuming p_fav contains comma-separated product IDs
        return "SELECT id_product, name_product, description, price, table_type.type_name, " +
                "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                "FROM Product " +
                "JOIN table_zone ON Product.zone = table_zone.id_zone " +
                "JOIN table_type ON Product.type_product = table_type.id_type " +
                "JOIN table_mua ON Product.mua = id_mua " +
                "JOIN table_brand ON Product.brand = id_brand " +
                "WHERE id_product IN (" + joinedProductIds + ")";
    }
    public void Ascending(){
        String sql="SELECT id_product, name_product, description, price, table_type.type_name, " +
                "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                "FROM Product " +
                "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                "JOIN table_type ON Product.type_product = table_type.id_type " +
                "JOIN table_mua ON Product.mua=id_mua " +
                "JOIN table_brand ON Product.brand=id_brand " +
                " ORDER BY price ASC";
        SeeProducts(sql);
    }
    public void Descending(){
        String sql ="SELECT id_product, name_product, description, price, table_type.type_name, " +
                "table_mua.name_mua, table_brand.name_brand, table_zone.name_zone " +
                "FROM Product " +
                "JOIN table_zone ON Product.zone=table_zone.id_zone " +
                "JOIN table_type ON Product.type_product = table_type.id_type " +
                "JOIN table_mua ON Product.mua=id_mua " +
                "JOIN table_brand ON Product.brand=id_brand " +
                " ORDER BY price DESC";
        SeeProducts(sql);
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

    public void AddProduct(String idValue, String LOGIN) throws SQLException {
        Connection connection=null;
        ConnectionSettings settings= new ConnectionSettings();
        try {
            connection = DriverManager.getConnection(settings.url, settings.user, settings.pwd);
            String selectQuery = "SELECT p_id FROM Person WHERE p_login = ?";
            PreparedStatement selectStmt = connection.prepareStatement(selectQuery);
            selectStmt.setString(1, LOGIN);
            ResultSet rs = selectStmt.executeQuery();

            if (rs.next()) {
                int pId = rs.getInt("p_id");
                String addFavQ = "UPDATE Person SET p_fav = CONCAT(p_fav, ?) WHERE p_id = ?";
                PreparedStatement updateStmt = connection.prepareStatement(addFavQ);
                updateStmt.setString(1, idValue + ","); // Assuming you want to append idValue with a comma
                updateStmt.setInt(2, pId);
                updateStmt.executeUpdate();
                updateStmt.close();
            }

            selectStmt.close();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (connection != null) connection.close();
        }


    }

    private void $$$setupUI$$$() {
        JTable jTable;
        JScrollPane jScrollPane;
        JPanel jPanel;
        JButton jButton;
        JButton jButton2;
        JButton jButton3;
        JButton jButton4;
        JButton jButton5;
        JPanel jPanel2;
        JButton jButton6;
        JButton jButton7;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JRadioButton jRadioButton3;
        JRadioButton jRadioButton4;
        JTextField jTextField;
        JRadioButton jRadioButton5;
        JPanel jPanel3;
        JPanel jPanel4;
        this.mainPanel = jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayoutManager(3, 1, new Insets(10, 10, 10, 10), -1, -1, false, false));
        this.pFilters = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridLayoutManager(4, 6, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel4.add((Component)jPanel3, new GridConstraints(0, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        JLabel jLabel = new JLabel();
        jLabel.setText("Filters");
        jPanel3.add((Component)jLabel, new GridConstraints(0, 0, 1, 2, 8, 0, 0, 0, null, null, null));
        Spacer spacer = new Spacer();
        jPanel3.add((Component)spacer, new GridConstraints(1, 1, 1, 1, 0, 2, 1, 6, null, null, null));
        JLabel jLabel2 = new JLabel();
        jLabel2.setText("Order");
        jPanel3.add((Component)jLabel2, new GridConstraints(1, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.rbtnAscending = jRadioButton5 = new JRadioButton();
        jRadioButton5.setText("Ascending");
        jPanel3.add((Component)jRadioButton5, new GridConstraints(1, 2, 1, 2, 8, 0, 3, 0, null, null, null));
        JLabel jLabel3 = new JLabel();
        jLabel3.setText("Price (max)");
        jPanel3.add((Component)jLabel3, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.tfPrice = jTextField = new JTextField();
        jPanel3.add((Component)jTextField, new GridConstraints(2, 2, 1, 3, 8, 1, 6, 0, null, new Dimension(150, -1), null));
        JLabel jLabel4 = new JLabel();
        jLabel4.setText("Zone");
        jPanel3.add((Component)jLabel4, new GridConstraints(3, 0, 1, 1, 8, 0, 0, 0, null, null, null));
        this.rbtnLips = jRadioButton4 = new JRadioButton();
        jRadioButton4.setText("Lips");
        jPanel3.add((Component)jRadioButton4, new GridConstraints(3, 2, 1, 1, 8, 0, 3, 0, null, null, null));
        this.rbtnEyes = jRadioButton3 = new JRadioButton();
        jRadioButton3.setText("Eyes");
        jPanel3.add((Component)jRadioButton3, new GridConstraints(3, 3, 1, 2, 8, 0, 3, 0, null, null, null));
        this.rbtnFace = jRadioButton2 = new JRadioButton();
        jRadioButton2.setText("Face");
        jPanel3.add((Component)jRadioButton2, new GridConstraints(3, 5, 1, 1, 8, 0, 3, 0, null, null, null));
        this.rbtnDescending = jRadioButton = new JRadioButton();
        jRadioButton.setText("Descending");
        jPanel3.add((Component)jRadioButton, new GridConstraints(1, 4, 1, 1, 8, 0, 3, 0, null, null, null));
        this.btnEnter = jButton7 = new JButton();
        jButton7.setText("Enter");
        jPanel3.add((Component)jButton7, new GridConstraints(2, 5, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnClear = jButton6 = new JButton();
        jButton6.setText("Clear all");
        jPanel3.add((Component)jButton6, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        this.pButtons = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridLayoutManager(1, 5, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel4.add((Component)jPanel2, new GridConstraints(2, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.btnAddToFavorite = jButton5 = new JButton();
        jButton5.setText("Add to favorite");
        jPanel2.add((Component)jButton5, new GridConstraints(0, 1, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnRemoveFromFavorite = jButton4 = new JButton();
        jButton4.setText("Remove from favorite");
        jPanel2.add((Component)jButton4, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnLogOut = jButton3 = new JButton();
        jButton3.setText("Log out");
        jPanel2.add((Component)jButton3, new GridConstraints(0, 4, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnView = jButton2 = new JButton();
        jButton2.setText("View favorites");
        jPanel2.add((Component)jButton2, new GridConstraints(0, 3, 1, 1, 0, 1, 3, 0, null, null, null));
        this.btnff = jButton = new JButton();
        jButton.setText("Create Full Face");
        jPanel2.add((Component)jButton, new GridConstraints(0, 0, 1, 1, 0, 1, 3, 0, null, null, null));
        this.pTable = jPanel = new JPanel();
        jPanel.setLayout(new GridLayoutManager(1, 1, new Insets(10, 10, 10, 10), -1, -1, false, false));
        jPanel4.add((Component)jPanel, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 3, null, null, null));
        this.JScrollPane = jScrollPane = new JScrollPane();
        jPanel.add((Component)jScrollPane, new GridConstraints(0, 0, 1, 1, 0, 3, 7, 7, null, null, null));
        this.table1 = jTable = new JTable();
        jScrollPane.setViewportView(jTable);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton4);
        buttonGroup.add(jRadioButton3);
        buttonGroup.add(jRadioButton2);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton5);
        buttonGroup.add(jRadioButton);
    }

    public JComponent $$$getRootComponent$$$() {
        return this.mainPanel;
    }
}
