package com.analeticia.paokentin.model.entity;

import java.time.LocalDateTime;

public class Fornada {
  private Integer numero;
  private Integer produtoId;
  private LocalDateTime momentoInicio;
  private LocalDateTime momentoFim;
  private Pao itemProduzido;

  public Pao getItemProduzido() {
    return itemProduzido;
  }

  public void setItemProduzido(Pao itemProduzido) {
    this.itemProduzido = itemProduzido;
  }

  public LocalDateTime getMomentoFim() {
    return momentoFim;
  }

  public void setMomentoFim(LocalDateTime momentoFim) {
    this.momentoFim = momentoFim;
  }

  public Fornada(Integer numero, Integer produtoId, LocalDateTime momentoInicio, LocalDateTime momentoFim, Pao itemProduzido) {
    this.numero = numero;
    this.produtoId = produtoId;
    this.momentoInicio = momentoInicio;
    this.momentoFim = momentoFim;
    this.itemProduzido = itemProduzido;
  }

  public Fornada() {
  }

  public Integer getNumero() {
    return numero;
  }

  public void setNumero(Integer numero) {
    this.numero = numero;
  }

  public Integer getProdutoId() {
    return produtoId;
  }

  public void setProdutoId(Integer produtoId) {
    this.produtoId = produtoId;
  }

  public LocalDateTime getMomentoInicio() {
    return momentoInicio;
  }

  public void setMomentoInicio(LocalDateTime momentoInicio) {
    this.momentoInicio = momentoInicio;
  }
}
