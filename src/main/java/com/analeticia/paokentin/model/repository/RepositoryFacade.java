package com.analeticia.paokentin.model.repository;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.analeticia.paokentin.model.entity.Fornada;
import com.analeticia.paokentin.model.entity.Pao;

@Repository
public class RepositoryFacade {
	private RepositorioGenerico<Pao, Integer> gerenciadorPao = null;
	private RepositorioGenerico<Fornada, Integer> gerenciadorFornada = null;

	public RepositoryFacade() {
		this.gerenciadorPao = new PaoDAO();
		this.gerenciadorFornada = new FornadaDAO();
	}

	// Métodos para Pao
	public void create(Pao item) throws SQLException {
		this.gerenciadorPao.create(item);
	}

	public void update(Pao item) {
		this.gerenciadorPao.update(item);
	}

	public Pao readPao(int identificador) {
		return this.gerenciadorPao.read(identificador);
	}

	public void deletePao(int identificador) {
		this.gerenciadorPao.delete(identificador);
	}

	public List<Pao> readAllPao() {
		return this.gerenciadorPao.readAll();
	}

	// Métodos para Fornada
	public void create(Fornada lote) throws SQLException {
		this.gerenciadorFornada.create(lote);
	}

	public void update(Fornada lote) {
		this.gerenciadorFornada.update(lote);
	}

	public Fornada readFornada(int identificador) {
		return this.gerenciadorFornada.read(identificador);
	}

	public void deleteFornada(int identificador) {
		this.gerenciadorFornada.delete(identificador);
	}

	public List<Fornada> readAllFornada() {
		return this.gerenciadorFornada.readAll();
	}
}
