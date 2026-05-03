package lib.Vivarium;

import java.util.ArrayList;
import java.util.Scanner;


public class Livro {
	private static int gerarId=1;
	
	private int id;
	String nome;
	String volume;
	String autor;
	String editora;
	
	
	
	public int getId() { //como id é privado, necessario esse método para acessar as informações dele.
		return id;
	}
	
	Livro(String nome, String volume, String autor, String editora){
		this.id = gerarId++; //id é estatico.
		this.nome = nome;
		this.volume = volume;
		this.autor = autor;
		this.editora = editora;
	}
	
	public String toString() {//faz o print de arraylist de forma formatada.
		return "Id: "+ id +"\nTitulo: " + nome + "\nVolume: " + volume + "\nAutor: " + autor + "\nEditora: " + editora+"\n-----------------------\n";
	}

	public static Livro cadastrarLivro(Scanner teclado){ //Método cadastrarLivro
		teclado.nextLine();
		System.out.print("Titulo: ");
		String titulo = teclado.nextLine();
		System.out.print("Volume: ");
		String volume = teclado.nextLine();
		System.out.print("Autor: ");
		String autor = teclado.nextLine();
		System.out.print("Editora: ");
		String editora = teclado.nextLine();
		return new Livro(titulo,volume,autor,editora); //Passa os parametros para cadastrar um novo livro. Como id não é passado por scanner, nao adicionamos ele aqui
	}
	
	public static void ConsultarTodos(ArrayList<Livro> biblioteca) {//método de imprimir todos os livros
		for(Livro l : biblioteca) {//em python seria for livro in biblioteca print(livro)
			System.out.println(l);
		}
	}
	
	public static void ConsultarId(ArrayList<Livro> biblioteca, Scanner teclado) {
		boolean encontrado = false;
		teclado.nextLine();
		System.out.print("Infrome o Id de busca: ");
		int idBusca = teclado.nextInt();
		for(Livro l : biblioteca) {
			if(idBusca == l.getId()) {
				System.out.print(l);
				encontrado=true;
				break;
			}
		}
		if(!encontrado) {
			System.out.println("Id não localizado");
		}
	}
	
	public static void ConsultarAutor(ArrayList<Livro> biblioteca, Scanner teclado) {
		teclado.nextLine();
		System.out.print("Infrome o autor de busca: ");
		String autorBusca=teclado.next();
		for(Livro l : biblioteca) {
			if(autorBusca.equals(l.autor)) {
				System.out.print(l);
			}
		}
	}
		
	
}
	
