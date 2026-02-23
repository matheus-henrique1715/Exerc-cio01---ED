package view;
import javax.swing.JOptionPane;
import controller.controle;
public class Principal {

	public static void main(String[] args)
	{
		controle Controle = new controle();
		int n, soma = 0;
		n = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));
		System.out.println(Controle.soma(n, soma));
		
	}
		


}
