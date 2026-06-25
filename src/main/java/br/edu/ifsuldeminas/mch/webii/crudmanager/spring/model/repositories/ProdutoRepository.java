package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
    
    // Busca inteligente: Nome do Produto OU Nome da Categoria (Ignorando maiúsculas/minúsculas)
    List<Produto> findByNomeContainingIgnoreCaseOrCategoriaNomeContainingIgnoreCase(String nomeProduto, String nomeCategoria);
    
    // Busca inteligente: Nome do Produto OU Nome da Categoria OU Preço exato
    List<Produto> findByNomeContainingIgnoreCaseOrCategoriaNomeContainingIgnoreCaseOrPreco(String nomeProduto, String nomeCategoria, Double preco);
}