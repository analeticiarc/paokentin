package com.analeticia.paokentin.model.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.analeticia.paokentin.model.entity.Pao;

public final class PaoDAO implements RepositorioGenerico<Pao, Integer> {
	public PaoDAO() {
	}

	@Override
	public void create(Pao item) {
		String comando = "INSERT INTO pao (nome, descricao, tempo_preparo, cor) VALUES (?, ?, ?, ?)";
		try {
			PreparedStatement statement = ConnectionManager.getCurrentConnection().prepareStatement(comando);
			statement.setString(1, item.getTitulo());
			statement.setString(2, item.getDetalhes());
			statement.setInt(3, item.getDuracaoMinutos());
			statement.setString(4, item.getCategoria());
			statement.execute();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public void update(Pao item) {
		try {
			String comando = "UPDATE pao SET nome = ?, descricao = ?, tempo_preparo = ?, cor = ? WHERE id = ?";
			var statement = ConnectionManager.getCurrentConnection().prepareStatement(comando);
			statement.setString(1, item.getTitulo());
			statement.setString(2, item.getDetalhes());
			statement.setInt(3, item.getDuracaoMinutos());
			statement.setString(4, item.getCategoria());
			statement.setInt(5, item.getCodigo());
			statement.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public Pao read(Integer identificador) {
		try {
			String comando = "SELECT * FROM pao WHERE id = ?";
			var statement = ConnectionManager.getCurrentConnection().prepareStatement(comando);
			statement.setInt(1, identificador);
			try (ResultSet resultados = statement.executeQuery()) {
				if (resultados.next()) {
					return converterResultadoParaPao(resultados);
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return null;
	}

	@Override
	public void delete(Integer identificador) {
		try {
			String comando = "DELETE FROM pao WHERE id = ?";
			var statement = ConnectionManager.getCurrentConnection().prepareStatement(comando);
			statement.setInt(1, identificador);
			statement.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public List<Pao> readAll() {
		String comando = "select * from pao";

		List<Pao> listaDePaes = new ArrayList<>();

		try {
			PreparedStatement statement = ConnectionManager.getCurrentConnection().prepareStatement(comando);
			ResultSet resultados = statement.executeQuery();
			Pao itemAtual = null;

			while (resultados.next()) {
				itemAtual = new Pao();
				itemAtual.setCodigo(resultados.getInt("id"));
				itemAtual.setTitulo(resultados.getString("nome"));
				itemAtual.setDetalhes(resultados.getString("descricao"));
				itemAtual.setDuracaoMinutos(resultados.getInt("tempo_preparo"));
				itemAtual.setCategoria(resultados.getString("cor"));

				listaDePaes.add(itemAtual);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return listaDePaes;
	}

	private Pao converterResultadoParaPao(ResultSet resultados) throws SQLException {
		Pao item = new Pao();
		item.setCodigo(resultados.getInt("id"));
		item.setTitulo(resultados.getString("nome"));
		item.setDetalhes(resultados.getString("descricao"));
		item.setDuracaoMinutos(resultados.getInt("tempo_preparo"));
		item.setCategoria(resultados.getString("cor"));
		return item;
	}
}
