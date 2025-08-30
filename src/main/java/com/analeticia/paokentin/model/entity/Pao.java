
package com.analeticia.paokentin.model.entity;

public class Pao {
  private Integer codigo;
  private String titulo;
  private String detalhes;
  private Integer duracaoMinutos; // minutos
  private String categoria;

  public Pao() {}

  public Pao(Integer codigo, String titulo, String detalhes, Integer duracaoMinutos, String categoria) {
    this.codigo = codigo;
    this.titulo = titulo;
    this.detalhes = detalhes;
    this.duracaoMinutos = duracaoMinutos;
    this.categoria = categoria;
  }

  public Integer getCodigo() {
    return codigo;
  }

  public void setCodigo(Integer codigo) {
    this.codigo = codigo;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public String getDetalhes() {
    return detalhes;
  }

  public void setDetalhes(String detalhes) {
    this.detalhes = detalhes;
  }

  public Integer getDuracaoMinutos() {
    return duracaoMinutos;
  }

  public void setDuracaoMinutos(Integer duracaoMinutos) {
    this.duracaoMinutos = duracaoMinutos;
  }

  public String getCategoria() {
    return categoria;
  }

  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }
}
