package ödev4;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;

public class form1 extends JFrame {
    private JPanel panel;
    private JSpinner s1;
    private JSpinner s2;
    private JTable table1;
    private JTable table2;
    private JTable table3;
    private JScrollPane scrollPane1;
    private JScrollPane ScrollPane2;
    private JScrollPane ScrollPane3;

    DefaultTableModel matrisModel1 = new DefaultTableModel();
    DefaultTableModel matrisModel2 = new DefaultTableModel();
    DefaultTableModel matrisModel3 = new DefaultTableModel();
    SpinnerNumberModel spinner1 = new SpinnerNumberModel(0, 0, 1000, 1);
    SpinnerNumberModel spinner2 = new SpinnerNumberModel(0, 0, 1000, 1);


    form1(){
        add(panel);
        setSize(500,500);
        setTitle("ödev4-matris-Vefa YILDIZ-23410051042");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        table1.setTableHeader(null);
        table2.setTableHeader(null);
        table3.setTableHeader(null);

        s1.setModel(spinner1);
        s2.setModel(spinner2);

        ChangeListener matrisListener = new ChangeListener(){
            @Override
            public void stateChanged(ChangeEvent e) {
                int sayi1 =(int) s1.getValue();
                int sayi2 = (int) s2.getValue();

                matrisModel1.setRowCount(sayi1);
                matrisModel1.setColumnCount(sayi2);
                matrisModel2.setRowCount(sayi1);
                matrisModel2.setColumnCount(sayi2);
                matrisModel3.setRowCount(sayi1);
                matrisModel3.setColumnCount(sayi2);
                table1.setModel(matrisModel1);
                table2.setModel(matrisModel2);
                table3.setModel(matrisModel3);

                int [][] m1 = matris.rastgele(sayi1,sayi2);
                for (int i = 0; i < sayi1; i++) {
                    for (int j = 0; j < sayi2; j++) {
                        matrisModel1.setValueAt(m1[i][j], i,j);
                    }
                }
                int [][] m2 = matris.rastgele(sayi1,sayi2);
                for (int i = 0; i < sayi1; i++) {
                    for (int j = 0; j < sayi2; j++) {
                        matrisModel2.setValueAt(m2[i][j], i,j);
                    }
                }

                for (int i = 0; i < sayi1; i++) {
                    for (int j = 0; j < sayi2; j++) {
                        int mToplam = (int)matrisModel1.getValueAt(i,j)+(int)matrisModel2.getValueAt(i,j);
                        matrisModel3.setValueAt(mToplam,i,j);
                    }
                }
            }

        };
        s1.addChangeListener(matrisListener);
        s2.addChangeListener(matrisListener);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                form1 frame = new form1();
                frame.setVisible(true);
            }
        });
    }
}
