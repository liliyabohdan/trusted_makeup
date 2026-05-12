package IA;


import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.Component;

    public class TextAreaRenderer extends JTextArea implements TableCellRenderer {
        public TextAreaRenderer() {
            setLineWrap(true);
            setWrapStyleWord(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table1, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            setText((value == null) ? "" : value.toString());
            setSize(table1.getColumnModel().getColumn(column).getWidth(), getPreferredSize().height);
            if (table1.getRowHeight(row) < getPreferredSize().height) {
                table1.setRowHeight(row, getPreferredSize().height);
            }
            return this;
        }
    }

