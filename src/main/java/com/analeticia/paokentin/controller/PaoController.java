package com.analeticia.paokentin.controller;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.analeticia.paokentin.model.entity.Fornada;
import com.analeticia.paokentin.model.entity.Pao;
import com.analeticia.paokentin.model.repository.RepositoryFacade;

@RestController
@RequestMapping("/paes")
@CrossOrigin(value="http://127.0.0.1:5500",allowCredentials = "true")
public class PaoController {

	@Autowired
	private RepositoryFacade gerenciador;

	@GetMapping("")
	public ResponseEntity<List<Pao>> buscarTodosPaes() {
		return ResponseEntity.ok(gerenciador.readAllPao());
	}

	@PostMapping
	public ResponseEntity<Pao> adicionarNovoPao(@RequestBody Pao item) {
		try {
			gerenciador.create(item);
			return ResponseEntity.ok(item);
		} catch (SQLException e) {
			System.err.println("Erro ao cadastrar pão: " + e.getMessage());
			return ResponseEntity.internalServerError().build();
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<Pao> obterDetalhePao(@PathVariable Integer id) {
		Pao item = gerenciador.readPao(id);
		if (item == null) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(item);
	}

	@PostMapping("/fornadas/{paoId}")
	public ResponseEntity<Fornada> criarNovaFornada(@PathVariable Integer paoId) {
		try {
			// Verificar se o pão existe
			Pao item = this.gerenciador.readPao(paoId);
			if (item == null) {
				return ResponseEntity.badRequest().build();
			}
			
			var novoLote = new Fornada();
			novoLote.setProdutoId(paoId);
			int tempoEmMinutos = item.getDuracaoMinutos();
			LocalDateTime agora = LocalDateTime.now();
			novoLote.setMomentoInicio(agora);
			novoLote.setMomentoFim(agora.plusMinutes(tempoEmMinutos));
			gerenciador.create(novoLote);
			
			// Retornar a fornada criada
			return ResponseEntity.ok(novoLote);
		} catch (SQLException e) {
			// Log do erro para debug
			System.err.println("Erro ao cadastrar fornada: " + e.getMessage());
			return ResponseEntity.internalServerError().build();
		}
	}

	@GetMapping("/fornadas")
	public ResponseEntity<List<Fornada>> buscarTodasFornadas() {
		return ResponseEntity.ok(gerenciador.readAllFornada());
	}
}
