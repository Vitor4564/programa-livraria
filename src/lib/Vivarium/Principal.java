package lib.Vivarium;

import java.util.Scanner;
import java.util.ArrayList;

public class Principal {
	public static void main (String[] args) {
		Scanner teclado = new Scanner(System.in); // Criação do Scanner
		
		System.out.println("Bem-vindo(a) à VivariumLib"); // Mensagem de boas vindas
		
		ArrayList<Livro> biblioteca = new ArrayList<>(); // Criação de um array que ira listar todos os livros
		MenuGeral: while(true) { //Criação de loop do menu
			System.out.println("1 - Cadastrar\n2 - Consultar\n3 - Remover\n4 - Sair"); //Mensagem de menu
			System.out.print("Opção: ");
			int opcao= teclado.nextInt();//Recebe a opção de menu
			
			switch(opcao){//Identifica e direciona para opção selecionada
			case 1:
				biblioteca.add(Livro.CadastrarLivro(teclado)); //Chama o método cadastrarLivro
				break;
			case 2:
				MenuConsulta: while(true) {
					System.out.println("1 - Consultar todos\n2 - Consultar por ID\n3 - Consultar por autor\n4 - Sair"); //Menu de consulta
					System.out.print("Opção: ");
					teclado.nextLine();
					int opcaoConsulta= teclado.nextInt();
					teclado.nextLine();
					switch(opcaoConsulta) {
					case 1:
						Livro.ConsultarTodos(biblioteca); //chama o método e passa op array como parâmetro
						break;
					case 2:
						Livro.ConsultarId(biblioteca, teclado);
						break;
					case 3:
						Livro.ConsultarAutor(biblioteca, teclado);
						break;
					case 4:
						break MenuConsulta; //Sai do meno de consulta
					}
				}
				break;
			case 3:
				Livro.RemoverLivro(biblioteca, teclado);
				break;
			case 4:
				break MenuGeral;
			default:
				System.out.println("Opção inválida!");
				break;
			}
		}
		System.out.println("Sistema encerrado");
	}
}