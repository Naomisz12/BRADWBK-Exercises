package Aula03.Aula03.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Aula03.Aula03.Model.Postagem;

@RestController
@RequestMapping("/posts")
public class PostagemController {

  private List<Postagem> posts = new ArrayList<>();
  private Long contadorId = 1L;

  @GetMapping
  public List<Postagem> listar() {
    return posts;
  }

  @GetMapping("/{id}")
  public ResponseEntity<Postagem> buscar(@PathVariable Long id) {
    return posts.stream()
        .filter(p -> p.getId().equals(id))
        .findFirst()
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Postagem> criar(@RequestBody Postagem postagem) {
    postagem.setId(contadorId++);
    postagem.setDataCriacao(LocalDateTime.now());
    posts.add(postagem);
    return ResponseEntity.status(201).body(postagem);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Postagem> atualizar(@PathVariable Long id, @RequestBody Postagem novaPostagem) {
    for (Postagem p : posts) {
      if (p.getId().equals(id)) {
        p.setTitulo(novaPostagem.getTitulo());
        p.setConteudo(novaPostagem.getConteudo());
        return ResponseEntity.ok(p);
      }
    }
    return ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Map<String, String>> deletar(@PathVariable Long id) {
    boolean removido = posts.removeIf(p -> p.getId().equals(id));
    if (removido) {
      Map<String, String> resp = new HashMap<>();
      resp.put("mensagem", "Postagem deletada com sucesso");
      return ResponseEntity.ok(resp);
    }
    return ResponseEntity.notFound().build();
  }
}
