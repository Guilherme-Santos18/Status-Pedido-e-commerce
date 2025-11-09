package entities;

import entities.enums.StatusPedido;

public class Pedido {
	
	private String nome;
	private String descricao;
	private Integer codigo;
	private Double preco;
	private StatusPedido status;
	
	public Pedido() {
	}

	public Pedido(String nome, String descricao, Integer codigo, Double preco, StatusPedido status) {
		this.nome = nome;
		this.descricao = descricao;
		this.codigo = codigo;
		this.preco = preco;
		this.status = status;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}
	
	

	public StatusPedido getStatus() {
		return status;
	}

	public void setStatus(StatusPedido status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Pedido [nome=" + nome + ", descricao=" + descricao + ", codigo=" + codigo + ", preco=" + preco
				+ ", status=" + status + "]";
	}
	
	
	
	

}
