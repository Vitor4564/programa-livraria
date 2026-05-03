package lib.Vivarium;

import java.util.Scanner;
import java.util.ArrayList;

public class Principal {
	public static void main (String[] args) {
		Scanner teclado = new Scanner(System.in); // Criação do Scanner
		
		System.out.println("Bem-vindo(a) à VivariumLib"); // Mensagem de boas vindas
		
		ArrayList<Livro> biblioteca = new ArrayList<>(); // Criação de um array que ira listar todos os livros
		while(true) { //Criação de loop do menu
			System.out.println("1 - Cadastrar\n2 - Consultar\n3 - Remover"); //Mensagem de menu
			System.out.print("Opção: ");
			int opcao= teclado.nextInt();//Recebe a opção de menu
			
			switch(opcao){//Identifica e direciona para opção selecionada
			case 1:
				biblioteca.add(Livro.cadastrarLivro(teclado)); //Chama o método cadastrarLivro
				break;
			case 2:
				while(true) {
					System.out.println("1 - Consultar todos\n2 - Consultar por ID\n3 - Consultar por autor"); //Menu de consulta
					System.out.print("Opção: ");
					int opcaoConsulta= teclado.nextInt();
					switch(opcaoConsulta) {
					case 1:
						Livro.ConsultarTodos(biblioteca);
						break;
					case 2:
						Livro.ConsultarId(biblioteca, teclado);
						break;
					case 3:
						Livro.ConsultarAutor(biblioteca, teclado);
						break;
					}
					
				}
			case 3:
				System.out.println("3");
				break;
			default:
				System.out.println("Opção inválida!");
			}
		}
	}
}