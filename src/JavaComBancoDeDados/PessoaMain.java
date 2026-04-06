package JavaComBancoDeDados;

import java.util.Scanner;

public class PessoaMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			
			System.out.println("Informe seu nome: ");
			String nome = sc.nextLine();
			
			System.out.println("Informe sua idade: ");
			int idade = sc.nextInt();
			
			Pessoa p = new Pessoa(nome, idade);
			
			PessoaDAO pDAO = new PessoaDAO();
			pDAO.inserir(p);
			
		} catch (Exception e) {
			System.out.println("Erro no banco de dados: " + e.getMessage());
		}

	}

}
