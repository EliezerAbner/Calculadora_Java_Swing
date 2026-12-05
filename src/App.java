import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class App
{
    static ArrayList<String> displayString = new ArrayList<String>();
    static String operadorAnterior;

    static void main(String[] args)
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
            {
                if (button.getText().equals("="))
                {
                    //obtém o último caractere do lblTexto
                    String ultimoChar = lblTexto.getText().substring(lblTexto.getText().length() - 1);

                    //validação: remove o operador caso não esteja entre numerais
                    if (ultimoChar.equals("+") || ultimoChar.equals("-") || ultimoChar.equals("*") || ultimoChar.equals("/"))
                        displayString.removeLast();

                    //extrai o último numeral digitado pelo usuário
                    displayString.add(lblTexto.getText().substring(lblTexto.getText().indexOf(operadorAnterior) + 1));

                    System.out.println(displayString);
                    lblTexto.setText(separaOperadores(displayString));
                    displayString.clear();
                }
                else
                {
                    //obtém o último caractere do lblTexto
                    String ultimoChar = lblTexto.getText().substring(lblTexto.getText().length() - 1);

                    //validação: evita que o programa registre o operador caso o usuário clique mais de uma vez
                    if (ultimoChar.equals("+") || ultimoChar.equals("-") || ultimoChar.equals("*") || ultimoChar.equals("/"))
                        return;

                    lblTexto.setText(lblTexto.getText().concat(button.getText()));

                    if (displayString.isEmpty())
                    {
                        displayString.add(lblTexto.getText().replace(" ", "").replace(button.getText(), ""));
                    }
                    else
                    {
                        //extrai o último numeral digitado pelo usuário
                        displayString.add(lblTexto.getText().substring(lblTexto.getText().indexOf(operadorAnterior) + 1, lblTexto.getText().indexOf(button.getText())));
                    }

                    displayString.add(button.getText());
                    operadorAnterior = button.getText();
                }
            });

            tecladoOperador.add(button);
        }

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
                    displayString.clear();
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

    public static String separaOperadores(ArrayList<String> arrayCalculo)
    {
        ArrayList<Integer> ordenadorDeOperacoes = new ArrayList<Integer>();

        for (int i = 0; i < arrayCalculo.size(); i++)
        {
            if (arrayCalculo.get(i).equals("*") || arrayCalculo.get(i).equals("/"))
            {
                ordenadorDeOperacoes.add(i);
            }
            else if (arrayCalculo.get(i).equals("+") || arrayCalculo.get(i).equals("-"))
            {
                ordenadorDeOperacoes.add(i * 1000); //o index dos operadores ganha peso e serão jogados no final do array
            }
        }

        ordenadorDeOperacoes.sort(null);

        //retira o peso do index
        int teste = 50 * 2 - 5 + 10;
        for (int i = 0; i < ordenadorDeOperacoes.size(); i++)
        {
            if(ordenadorDeOperacoes.get(i) > 100)
            {
                ordenadorDeOperacoes.set(i, ordenadorDeOperacoes.get(i) / 1000);
            }
        }

        for (int i = 0; i < ordenadorDeOperacoes.size(); i++)
        {
            String num1 = arrayCalculo.get(ordenadorDeOperacoes.get(i) - 1);
            String num2 = arrayCalculo.get(ordenadorDeOperacoes.get(i) + 1);
            String operador = arrayCalculo.get(ordenadorDeOperacoes.get(i));
            int indexNum2 = ordenadorDeOperacoes.get(i) + 1;

            String resultado = calcular(Float.parseFloat(num1), Float.parseFloat(num2), operador);


            arrayCalculo.set(indexNum2, resultado);
            arrayCalculo.remove(num1);
            arrayCalculo.remove(operador);

            //removido o operador e num1, então o arrayCalculo sempre diminuirá dois espaços das operações a frente do operador atual
            for (int j = ordenadorDeOperacoes.indexOf(ordenadorDeOperacoes.get(i)); j < ordenadorDeOperacoes.size(); j++)
            {
                ordenadorDeOperacoes.set(j, ordenadorDeOperacoes.get(j) - 2);
            }
        }

        return arrayCalculo.getFirst();
    }

    public static String calcular(Float num1, Float num2, String operador)
    {
        float resultado = switch (operador) {
            case "*" -> num1 * num2;
            case "/" -> num1 / num2;
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            default -> 0;
        };

        return Float.toString(resultado);
    }
}