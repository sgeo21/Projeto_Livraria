package com.generation.livraria.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.generation.livraria.Repository.CategoriaRepository;
import com.generation.livraria.Repository.ProdutoRepository;
import com.generation.livraria.model.Produto;

import jakarta.validation.Valid;

@RestController // para permitir edições do frontend
	@RequestMapping("/produtos") // mapeamento da url")
	@CrossOrigin(origins = "*", allowedHeaders = "*")
	public class ProdutoController {

		@Autowired // autonomia para o spring fazer a injeção de dependência
		private ProdutoRepository produtoRepository;

		@Autowired
		private CategoriaRepository categoriaRepository;

		@GetMapping // lista todos os produtos
		public ResponseEntity<List<Produto>> getAll() {
			return ResponseEntity.ok(produtoRepository.findAll());
		}

		@GetMapping("/{id}") // get mapping é uma saída quando procura pelo id
		public ResponseEntity<Produto> getById(@PathVariable Long id) {
			return produtoRepository.findById(id).map(resposta -> ResponseEntity.ok(resposta))
					.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
		}

		@GetMapping("/titulo/{titulo}") // listar por titulo
		public ResponseEntity<List<Produto>> getAllByTitulo(@PathVariable String titulo) {
			return ResponseEntity.ok(produtoRepository.findAllByTituloContainingIgnoreCase(titulo));
		}


		@PostMapping // criar produto com conexão com a categoria
		public ResponseEntity<Produto> post(@Valid @RequestBody Produto produto) {
			if (categoriaRepository.existsById(produto.getCategoria().getId())) { //checa a categoria e o produto
				produto.setId(null); // para garantir que o produto será novo
				return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
			}
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A categoria não existe!", null);
		}

		@PutMapping // atualizar produto
		public ResponseEntity<Produto> put(@Valid @RequestBody Produto produto) {

			if (categoriaRepository.existsById(produto.getId())) {
				if (produtoRepository.existsById(produto.getCategoria().getId())) {// checa a categoria e o produto

					produto.setId(null); // para garantir que o produto será novo
					return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
				}
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A categoria não existe!", null);
			}

			return ResponseEntity.notFound().build();
		}

		@ResponseStatus(HttpStatus.NO_CONTENT) // deletar produto
		@DeleteMapping("/{id}")
		public void delete(@PathVariable Long id) {
			Optional<Produto> produto = produtoRepository.findById(id);
			if (produto.isEmpty())
				throw new ResponseStatusException(HttpStatus.NOT_FOUND);
			produtoRepository.deleteById(id);
		}
}