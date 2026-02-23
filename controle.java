package controller;

public class controle {
	public controle() {
		super();
	}
	public int soma(int n, int soma)
	{
		if (n >= 0)
		{
			soma = n + soma(n - 1, soma); //decrementa - 1 do valor recebido
			return soma;
		}
		else // condição de parada: n < 0
		{
			return 0;
		}
	}

}
