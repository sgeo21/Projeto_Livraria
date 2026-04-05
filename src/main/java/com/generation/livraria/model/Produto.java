package com.generation.livraria.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {
	
	// criação dos atributos da classe produto
		// primeiro atributo id, com autoincremento
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;

		// segundo atributo titulo, do tipo String, com anotação de validação NotBlank
		@NotBlank(message = "O atributo titulo é obrigatório!")
		private String titulo;
		
		//terceiro atributo autor
		@NotBlank(message = "O atributo Autor é obrigatório!")
		private String autor;

		//quarto atributo descricao, do tipo String, com anotação de validação
		// NotBlank e Size
		@Column(length = 1000)
		@NotBlank(message = "O atributo descrição é obrigatório!")
		@Size(min = 5, max = 1000, message = "A descrição deve conter no mínimo 5 e no máximo 1000 caracteres")
		private String descricao;
		
		// quinto atributo preco, do tipo BigDecimal
		@NotNull(message = "Preço é obrigatório")
		@Positive(message = "Preço deve ser positivo")
		private BigDecimal preco;

		// sexto atributo foto, do tipo string para inclusão de link
		@NotBlank(message = "O atributo foto é obrigatório!")
		private String foto;
		
		//O sétimo atributo será categoria qeu será adicionado aqui no relacionamento das tabelas
		@ManyToOne //define a ligação, muitos produtos para uma categoria
		@JsonIgnoreProperties("categoria") 
		private Categoria categoria;
		
		//getters and setters

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTitulo() {
			return titulo;
		}

		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}

		public String getAutor() {
			return autor;
		}

		public void setAutor(String autor) {
			this.autor = autor;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public BigDecimal getPreco() {
			return preco;
		}

		public void setPreco(BigDecimal preco) {
			this.preco = preco;
		}

		public String getFoto() {
			return foto;
		}

		public void setFoto(String foto) {
			this.foto = foto;
		}

		public Categoria getCategoria() {
			return categoria;
		}

		public void setCategoria(Categoria categoria) {
			this.categoria = categoria;
		}
		

}
