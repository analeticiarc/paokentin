package com.analeticia.paokentin.model.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {

	private static final String ENDERECO_BD = "jdbc:mysql://localhost:3307/paokentin";
	private static final String USUARIO = "paokentinuser";
	// Abaixo colocar a senha do banco de dados.
	private static final String SENHA = "paokentinpass";

	private static Connection conexaoAtual = null;

	static Connection getCurrentConnection() throws SQLException {
		if (conexaoAtual == null)
			try {
				Class.forName("com.mysql.jdbc.Driver");
				conexaoAtual = DriverManager.getConnection(ENDERECO_BD, USUARIO, SENHA);
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}

		return conexaoAtual;

	}

	static Connection getNewConnection() throws SQLException {
		return DriverManager.getConnection(ENDERECO_BD, USUARIO, SENHA);
	}
}
