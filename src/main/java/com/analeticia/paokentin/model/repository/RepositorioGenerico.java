package com.analeticia.paokentin.model.repository;

import java.sql.SQLException;
import java.util.List;

public interface RepositorioGenerico <Objeto, Identificador>{
	public void create(Objeto objeto) throws SQLException;
	public void update(Objeto objeto);
	public Objeto read(Identificador chave);
	public void delete(Identificador chave);
	public List<Objeto> readAll();
}

