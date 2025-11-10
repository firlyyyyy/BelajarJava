package guitodolist;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.AWTEventListener;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GUITodoList extends JFrame {
    
    private ArrayList<String> todos = new ArrayList<>();
    private JTextField taskField;
    private JTextArea taskArea;
    private JButton addButton, viewButton, deleteButton;
    
    public GUITodoList() {
        // SETUP JENDELA UTAMA
        setTitle("TODO List Sederhana");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // PANEL ATAS UNTUK INPUT DAN TOMBOL
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        
        taskField = new JTextField(20);
        addButton = new JButton("Tambah Tugas");
        viewButton = new JButton("Lihat Tugas");
        deleteButton = new JButton("Hapus Tugas");
        
        topPanel.add(new JLabel("Tugas: "));
        topPanel.add(taskField);
        topPanel.add(addButton);
        topPanel.add(viewButton);
        topPanel.add(deleteButton);
        
        // AREA TEKS UNTUK MENAMPILKAN DAFTAR TUGAS
        taskArea = new JTextArea();
        taskArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskArea);
        
        // TAMBAHKAN PANEL KE JENDELA
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        // EVENT LISTENERS UNTUK TOMBOL
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String task = taskField.getText().trim();
                if (!task.isEmpty()) {
                    todos.add(task);
                    taskField.setText("");
                    JOptionPane.showMessageDialog(null, "Tugas ditambahkan.");
                } else {
                    JOptionPane.showMessageDialog(null, "Masukkan tugas yang valid.");
                }
            }
        });
        
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (todos.isEmpty()) {
                    taskArea.setText("Tidak ada tugas.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < todos.size(); i++) {
                        sb.append((i + 1)).append(". ").append(todos.get(i)).append("\n");
                    }
                    taskArea.setText(sb.toString());
                }
            }
        });
        
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (todos.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Tidak ada tugas yang dihapus.");
                } else {
                    String input = JOptionPane.showInputDialog("Masukkan nomor tugas yang ingin dihapus:");
                    try {
                        int index = Integer.parseInt(input) - 1;
                        if (index >= 0 && index < todos.size()) {
                            todos.remove(index);
                            JOptionPane.showMessageDialog(null, "Tugas dihapus.");
                            viewButton.doClick(); // REFRESH DAFTAR
                        } else {
                            JOptionPane.showMessageDialog(null, "Nomor tugas tidak valid.");
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Masukkan angka yang valid.");
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GUITodoList gui = new GUITodoList();
            gui.setVisible(true);
        });
    }
    
}
