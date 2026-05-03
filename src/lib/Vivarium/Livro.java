package lib.Vivarium;

import java.util.ArrayList;
import java.util.Scanner;

//Classe livro---------------
public class Livro {
	private static int gerarId=1;
	
	private int id;
	String nome;
	String volume;
	String autor;
	String editora;

//---------------------------------------------------------------------------------------------------------------

//Método get
//Como o id da classe livro é um atributo privado, é necessário esse método para acessar as informações dele
	public int getId() { 
		return id;
	}
//---------------------------------------------------------------------------------------------------------------

//Construtor do objeto livro. Nele é passado os atributos que serão recebidos pelo usuario
//O atributo Id não entra como parametro, já que ele não é recebido pelo usuario
	Livro(String nome, String volume, String autor, String editora){
		this.id = gerarId++; //id é estatico.
		this.nome = nome;
		this.volume = volume;
		this.autor = autor;
		this.editora = editora;
	}
//---------------------------------------------------------------------------------------------------------------

//toString é o método que o Java chama automaticamente ao se imprimir um objeto.
//Nele, por padrão, é impresso o endereço da memoria.
//Sendo assim, é necessário formata-lo para que seja impresso o que desejamos.
	public String toString() {//faz o print de objetos de forma formatada.
		return "Id: "+ id +"\nTitulo: " + nome + "\nVolume: " + volume + "\nAutor: " + autor + "\nEditora: " + editora+"\n-----------------------\n";
	}

//método CadastrarLivro
	public static Livro CadastrarLivro(Scanner teclado){ //Método cadastrarLivro
		teclado.nextLine(); //Necessário ser usado para receber uma string após ter recebido um inteiro
		System.out.print("Titulo: ");
		String titulo = teclado.nextLine();//Recebe o titulo do livro (nextLine premite usar espaços)
		System.out.print("Volume: ");
		String volume = teclado.nextLine();//Recebe o volume, recebe como string caso queira usar vol.n
		System.out.print("Autor: ");
		String autor = teclado.nextLine();//Recebe o nome do autor
		System.out.print("Editora: ");
		String editora = teclado.nextLine();//Recebe a editora
		return new Livro(titulo,volume,autor,editora); //retorna o comando para dentro do biblioteca.add. Assim, formando o comando para criar um novo objeto.
	}	
//---------------------------------------------------------------------------------------------------------------
	
//Método ConsultarTodos
//imprimir todos os livros cadastrados
//Recebe como parametro o arraylis biblioteca, para ter acesso aos objetos nele
//Usa o comando for para passar por todos os itens. Muito parecido com o for livro in biblioteca do python
//imprimi na tela todos os itens do arraylist
	public static void ConsultarTodos(ArrayList<Livro> biblioteca) {
		for(Livro l : biblioteca) {
			System.out.println(l);
		}
	}
//---------------------------------------------------------------------------------------------------------------
	
//Método ConsultarId
//Recebe como parametro o arraylist o scanner
//Como esse método é void, não retorna nada, necessario criar uma variável de controle. Para caso não for encontrado nenhum obejto (encontrado)
//recebe via teclado qual o id que sera procurado
//Faz comparação com o atributo id dos objetos dentro do arraylist
//Se encontrar, imprime na tela e trasnforma a variavel "encontrado" em true
//Se o id não for localizado, entra no if(!encontrado) e imprimi que o item não foi localizado
	public static void ConsultarId(ArrayList<Livro> biblioteca, Scanner teclado) {
		boolean encontrado = false;
		teclado.nextLine();
		System.out.print("Infrome o Id de busca: ");
		int idBusca = teclado.nextInt();
		for(Livro l : biblioteca) {
			if(idBusca == l.getId()) {
				System.out.print(l);
				encontrado=true;
				break; //como o id é unico, assim que ele for encontrado podemos encerrar o laço.
			}
		}
		if(!encontrado) {
			System.out.println("Id não localizado");
		}
	}
//---------------------------------------------------------------------------------------------------------------
	
//Método ConsultaAutor
//Recebe como parametro o arraylist o scanner
//Como esse método é void, não retorna nada, necessario criar uma variável de controle. Para caso não for encontrado nenhum obejto (encontrado)
//recebe via teclado qual o autor que sera procurado
//Necessario usar o medoto equals, pois se trata de uma comparação de objetos.
//Se encontrar, imprime na tela e trasnforma a variavel "encontrado" em true
//Se o autor não for localizado, entra no if(!encontrado) e imprimi que o item não foi localizado
	public static void ConsultarAutor(ArrayList<Livro> biblioteca, Scanner teclado) {
		boolean encontrado=false;
		System.out.print("Infrome o autor de busca: ");
		String autorBusca=teclado.next();
		for(Livro l : biblioteca) {
			if(autorBusca.equals(l.autor)) {//como se trata de uma comparação com um objeto, necessario usar esse método.
				System.out.print(l);
				encontrado=true;
			}
		}
		if(!encontrado) {
			System.out.println("Autor não localizado");
		}
	}
//---------------------------------------------------------------------------------------------------------------
	
//Método RemoverLivro
//Recebe como parametro o arraylist o scanner
//Recebe via teclado o id a ser excluido
//Compara com o id do objeto, pelo metodo getId
//Se o id for localizado, remove o objeto do arraylist e transforma o encontrado em true
	public static void RemoverLivro(ArrayList<Livro> biblioteca, Scanner teclado) {
		boolean encontrado=false;
		teclado.nextLine();
		System.out.print("Id a ser removido: ");
		int idBusca=teclado.nextInt();
		for(Livro l : biblioteca) {
			if(idBusca==l.getId()) {
				biblioteca.remove(l);
				encontrado=true;
			}
		}
		if(!encontrado) {
			System.out.println("Id não encontrado");
		}
	}
		
	
}
	
