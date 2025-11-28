package br.cadastro.produtos.app;

import java.util.Scanner;

import br.cadastro.produtos.interfaces.IService;
import br.cadastro.produtos.model.Produto;
import br.cadastro.produtos.service.ProdutoService;

public class Cadastro {
	
	private static Scanner scan = new Scanner(System.in);
	private static IService<Produto> produtoService = new ProdutoService(); 
	
	public static void main(String[] args) {
		
		boolean var = false;
		
		do {
			exibirMenu();
			
			try {				
				int opcao = scan.nextInt();
				scan.nextLine();
				
				switch(opcao) {
				
				case 1 -> {			
					
					try {
						Produto produto = lerProduto();			
						produtoService.cadastrar(produto);				
						System.out.println("Produto " + produto.getNome() + " cadastrado com sucesso!");
						
					}catch(IllegalArgumentException e) {
						System.out.println("Erro de validação: " + e.getMessage());
					}				
				}	
				
				case 0 -> {
					System.out.println("Saindo do programa...");
					var = true;
				}
				
				default -> System.out.println("Informe um número válido.\n");
				
			  }				
			}catch(java.util.InputMismatchException e) {	
				System.out.println("ERRO: Escolha uma opção válida.\n");
				scan.nextLine();
				
				var = false;
				
		}//Final do catch

		}while(!var);
		
		System.out.println("Programa encerrado!");
	}
	
	public static void exibirMenu() {
		System.out.println("------ CADASTRO DE PRODUTOS ------\n");
		
		System.out.println("Escolha Uma das Opções Abaixo: \n");
		
		System.out.println("[1] - Cadastrar Produto");
		System.out.println("[0] - Sair");
	}
	
	//-------------------------------------------------------------------
	
	public static Produto lerProduto() {
		
		System.out.println("Informe o nome do produto: ");
		String produtoNome = scan.nextLine();
		
		System.out.println("Informe o preço do produto: ");
		double precoProduto = scan.nextDouble();
		scan.nextLine();
		
		return new Produto(produtoNome, precoProduto);
	}
}
