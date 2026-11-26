import java.awt.*;
import javax.swing.*;

public class App {
    public static void main(String[] args)
    {
        JFrame janela = new JFrame("Calculadora");

        //Painel do display
        final JPanel display = new JPanel();
        JLabel lblTexto = new JLabel(" ");
        lblTexto.setFont(new Font("Times New Roman", Font.PLAIN, 30));
        display.setBorder(BorderFactory.createLineBorder(Color.black));
        display.add(lblTexto);

        //Painel do teclado operador
        final JPanel tecladoOperador = new JPanel();
        tecladoOperador.setLayout(new GridLayout(5,1,5,5));
        JButton[] operadores =
        {
            new JButton("+"),
            new JButton("-"),
            new JButton("*"),
            new JButton("/"),
            new JButton("="),
        };

        for(JButton button : operadores)
        {
            button.addActionListener(e ->
                    lblTexto.setText(lblTexto.getText().concat(button.getText())));

            tecladoOperador.add(button);
        };

        //Painel do teclado numérico
        final JPanel tecladoNumerico = new JPanel();
        tecladoNumerico.setLayout(new GridLayout(5, 3, 5, 5));
        JButton[] botoes =
        {
            new JButton("CE"),
            new JButton("C"),
            new JButton("<-"),

            new JButton("7"),
            new JButton("8"),
            new JButton("9"),

            new JButton("4"),
            new JButton("5"),
            new JButton("6"),

            new JButton("1"),
            new JButton("2"),
            new JButton("3"),

            new JButton("%"),
            new JButton("0"),
            new JButton("."),
        };

        for(JButton button : botoes)
        {
            button.addActionListener(e ->
            {
                if (button.getText().equals("CE"))
                {
                    lblTexto.setText(" ");
                }
                else
                {
                    lblTexto.setText(lblTexto.getText().concat(button.getText()));
                }
            });

            tecladoNumerico.add(button);
        }

        janela.add(display, BorderLayout.PAGE_START);
        janela.add(tecladoOperador, BorderLayout.EAST);
        janela.add(tecladoNumerico);
        janela.setSize(240, 320);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);


        // Torna a janela visível
        janela.setVisible(true);

    }

    //public String calculo(String aCalcular)
    //{

    //}
}