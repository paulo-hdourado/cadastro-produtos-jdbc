package br.cadastro.produtos.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.cadastro.produtos.infra.ConnectionFactory;
import br.cadastro.produtos.model.Produto;

public class ProdutoDAO {
	
	public void salvar(Produto produto) {
		
		String sql = "INSERT INTO `produtos` (nome, preco) VALUES (?, ?)";
			
		//Primeiro tenta conectar com o banco
		try (Connection connection = ConnectionFactory.getConnection();
			 PreparedStatement smt = connection.prepareStatement(sql);
			 ){
			
			 smt.setString(1, produto.getNome());
			 smt.setDouble(2, produto.getPreco());
			 
			 //Executa o comando no banco
			 smt.executeUpdate();
	
		} catch (SQLException e) {
		
			throw new RuntimeException("ERRO: Não foi possível salvar o produto no banco.", e);
		}
	}

}
