import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTextField textTitulo;
    private JTextField textMensaje;
    private JButton btnInsertar;
    private JButton btnEliminar;
    private JButton btnCima;
    private JButton btnListar;
    private JTextArea txtListarTodos;
    private JPanel panel;
    private JButton btnLikes;
    private JButton btnRes;
    Pila pila1 = new Pila();

    public Ventana() {
        btnInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String titulo = textTitulo.getText();
                String mensaje = textMensaje.getText();
                Post obj = new Post(titulo, mensaje);
                pila1.push(obj);
                txtListarTodos.setText(pila1.listarTodos());

            }
        });
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Post eliminar = pila1.pop();
                    JOptionPane.showMessageDialog(null, "Se elimino:" + eliminar.toString());
                    txtListarTodos.setText(pila1.listarTodos());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }


            }
        });
        btnCima.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Post mostrar = pila1.peek();
                    txtListarTodos.setText("Cima: " + mostrar.toString());

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());

                }
            }
        });
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListarTodos.setText(pila1.listarTodos());
            }
        });

        btnLikes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListarTodos.setText(pila1.listarTodos());
                try {
                    pila1.peek().aumentarLikes();


                }catch (Exception ex ){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });

        btnRes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListarTodos.setText(pila1.listarTodos());
                try {
                    pila1.peek().restarLikes();


                }catch (Exception ex ){
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}



