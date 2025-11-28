package br.cadastro.produtos.infra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

	private static final String URL = "jdbc:mysql://localhost:3306/cadastro";
	private static final String USUARIO = "root";
	private static final String SENHA = "Paulo0106**";
	

	
	public static Connection getConnection() {
		try {			
			return DriverManager.getConnection(URL, USUARIO, SENHA);
			
		} catch (SQLException e) {		
			throw new RuntimeException("ERRO: Falha ao conectar com o banco de dados.");			
		}
	}
	

}
