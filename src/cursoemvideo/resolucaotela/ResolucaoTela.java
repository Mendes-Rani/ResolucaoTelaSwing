package cursoemvideo.resolucaotela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResolucaoTela {
    private JPanel painelMenu;
    private JButton btnClick;
    private JLabel lblResolution;

    public ResolucaoTela() {
        btnClick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();

                int width = dimension.width;
                int heigh = dimension.height;
                lblResolution.setText(width + " X " + heigh + "px");

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Resolucao Tela");
        frame.setContentPane(new ResolucaoTela().painelMenu);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
