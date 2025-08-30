package com.analeticia.paokentin.model.repository;

import java.sql.SQLException;
import java.util.List;

import com.analeticia.paokentin.model.entity.Fornada;
import com.analeticia.paokentin.model.entity.Pao;

public class FornadaDAO implements RepositorioGenerico<Fornada, Integer> {

  @Override
  public void create(Fornada lote) throws SQLException {
    var comando = "INSERT INTO fornada (pao_id, data_inicio, data_fim) VALUES (?, ?, ?)";
    var statement = ConnectionManager.getNewConnection().prepareStatement(comando);
    statement.setInt(1, lote.getProdutoId());
    statement.setObject(2, lote.getMomentoInicio());
    statement.setObject(3, lote.getMomentoFim());
    statement.execute();
  }

  @Override
  public void update(Fornada lote) {
    try {
      var comando = "UPDATE fornada SET pao_id = ?, data_inicio = ? WHERE id = ?";
      var statement = ConnectionManager.getNewConnection().prepareStatement(comando);
      statement.setInt(1, lote.getProdutoId());
      statement.setObject(2, lote.getMomentoInicio());
      statement.setInt(3, lote.getNumero());
      statement.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @Override
  public Fornada read(Integer identificador) {
    Fornada lote = null;
    try {
      var comando = "SELECT * FROM fornada WHERE id = ?";
      var statement = ConnectionManager.getNewConnection().prepareStatement(comando);
      statement.setInt(1, identificador);
      var resultados = statement.executeQuery();
      if (resultados.next()) {
        Integer produtoId = resultados.getInt("pao_id");
        com.analeticia.paokentin.model.entity.Pao itemProduzido = null;
        try {
          itemProduzido = new com.analeticia.paokentin.model.repository.PaoDAO().read(produtoId);
        } catch (Exception ex) {
          ex.printStackTrace();
        }
        lote = new Fornada(
            resultados.getInt("id"),
            produtoId,
            resultados.getTimestamp("data_inicio").toLocalDateTime(),
            resultados.getTimestamp("data_fim").toLocalDateTime(),
            itemProduzido);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return lote;
  }

  @Override
  public void delete(Integer identificador) {
    try {
      var comando = "DELETE FROM fornada WHERE id = ?";
      var statement = ConnectionManager.getNewConnection().prepareStatement(comando);
      statement.setInt(1, identificador);
      statement.executeUpdate();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Override
  public List<Fornada> readAll() {
    List<Fornada> colecao = new java.util.ArrayList<>();
    try {
      var conexao = ConnectionManager.getNewConnection();
      var comando = "SELECT * FROM fornada";
      try (var statement = conexao.prepareStatement(comando)) {
        var resultados = statement.executeQuery();
        while (resultados.next()) {
          Integer produtoId = resultados.getInt("pao_id");
          Pao itemProduzido = null;
          try {
            itemProduzido = new PaoDAO().read(produtoId);
          } catch (Exception ex) {
            ex.printStackTrace();
          }
          colecao.add(new Fornada(
              resultados.getInt("id"),
              produtoId,
              resultados.getTimestamp("data_inicio").toLocalDateTime(),
              resultados.getTimestamp("data_fim").toLocalDateTime(),
              itemProduzido));
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return colecao;
  }

}
