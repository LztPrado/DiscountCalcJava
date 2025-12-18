
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        String textoValorCompra = JOptionPane.showInputDialog("Olá, digite o valor total da sua compra para checar os possíveis descontos");
        double valorCompra = Double.parseDouble(textoValorCompra);

        double desconto = 0;
        double valorDescontado = 0;
        double valorComDesconto = 0;


        if (valorCompra < 200) {
            desconto = 0.05; // 5%
            valorDescontado = valorCompra * desconto;
            valorComDesconto = valorCompra - valorDescontado;


            String mensagemFinal = "Sua compra é de: R$" + valorCompra + "\n" +
                    "Você receberá 5% de desconto.\n" +
                    "Valor do desconto: R$" + valorDescontado + "\n" +
                    "Seu valor final é: R$" + valorComDesconto;

            JOptionPane.showMessageDialog(null, mensagemFinal);

        }
        else if (valorCompra >= 200 && valorCompra < 300) {
                desconto = 0.10; // 10%
                valorDescontado = valorCompra * desconto;
                valorComDesconto = valorCompra - valorDescontado;


                String mensagemFinal = "Sua compra é de: R$" + valorCompra + "\n" +
                        "Você receberá 10% de desconto.\n" +
                        "Valor do desconto: R$" + valorDescontado + "\n" +
                        "Seu valor final é: R$" + valorComDesconto;

                JOptionPane.showMessageDialog(null, mensagemFinal);

        }
        else if (valorCompra >= 300) {
            desconto = 0.15; // 15%
            valorDescontado = valorCompra * desconto;
            valorComDesconto = valorCompra - valorDescontado;


            String mensagemFinal = "Sua compra é de: R$" + valorCompra + "\n" +
                    "Você receberá 15% de desconto.\n" +
                    "Valor do desconto: R$" + valorDescontado + "\n" +
                    "Seu valor final é: R$" + valorComDesconto;

            JOptionPane.showMessageDialog(null, mensagemFinal);
        }

    }

}





