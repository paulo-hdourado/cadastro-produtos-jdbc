package br.cadastro.produtos.interfaces;

import java.util.List;

public interface IService<T> {

	void cadastrar(T param);
	void atualizar(T param);
	void excluir(int id);
	List<T> listar();
}
