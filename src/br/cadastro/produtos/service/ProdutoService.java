package br.cadastro.produtos.service;

import java.util.List;

import br.cadastro.produtos.dao.ProdutoDAO;
import br.cadastro.produtos.interfaces.IService;
import br.cadastro.produtos.model.Produto;

public class ProdutoService implements IService<Produto> {
	
	private ProdutoDAO dao = new ProdutoDAO();

	@Override
	public void cadastrar(Produto produto) {
		validar(produto);

		dao.salvar(produto);
		
	}

	@Override
	public void atualizar(Produto produto) {
		validar(produto);

	}

	@Override
	public void excluir(int id) {

	}

	@Override
	public List<Produto> listar() {
		return null;
	}

	private void validar(Produto produto) {

		// Verificar se o nome do produto é null
		if (produto.getNome() == null) {
			
			throw new IllegalArgumentException("ERRO: O nome do produto não pode ser nulo!");
		}

		// Verificar se o nome do produto está vazio
		if (produto.getNome().isBlank()) {

			throw new IllegalArgumentException("ERRO: O nome do produto não pode ser vazio!");
		}

		if (produto.getNome().length() > 100) {

			throw new IllegalArgumentException("ERRO: O nom excedeu o limite de 100 caracteres!");
		}

		if (produto.getPreco() <= 0) {
			throw new IllegalArgumentException("ERRO: O preço deve ser um valor positivo maior que zero!");
		}

	}

}
