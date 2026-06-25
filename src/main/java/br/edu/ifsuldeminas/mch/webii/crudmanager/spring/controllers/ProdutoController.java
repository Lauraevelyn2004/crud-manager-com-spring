package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Produto;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Categoria;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ProdutoRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.CategoriaRepository;
import jakarta.validation.Valid;

@Controller
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping("/produtos")
    public String listarProdutos(
            @RequestParam(value = "busca", required = false) String busca, 
            Model model) {
        
        List<Produto> produtos;
        
        if (busca != null && !busca.trim().isEmpty()) {
            Double valorBusca = null;
            try {
                // Tenta converter o texto digitado para número (preço), aceitando vírgula ou ponto
                valorBusca = Double.parseDouble(busca.replace(",", "."));
            } catch (NumberFormatException e) {
                // Se der erro, significa que é apenas texto comum, o que é perfeitamente normal
            }

            // Decide qual método do repositório chamar com base na conversão
            if (valorBusca != null) {
                produtos = produtoRepository.findByNomeContainingIgnoreCaseOrCategoriaNomeContainingIgnoreCaseOrPreco(busca, busca, valorBusca);
            } else {
                produtos = produtoRepository.findByNomeContainingIgnoreCaseOrCategoriaNomeContainingIgnoreCase(busca, busca);
            }
        } else {
            produtos = produtoRepository.findAll();
        }
        
        model.addAttribute("produtos", produtos);
        return "produtos";
    }

    @GetMapping("/produtos/form")
    public String produtoForm(@ModelAttribute("produto") Produto produto, Model model) {
        List<Categoria> categorias = categoriaRepository.findAll();
        model.addAttribute("todasCategorias", categorias);
        return "produto_form";
    }

    @PostMapping("/produtos/save")
    public String salvarProduto(@ModelAttribute("produto") @Valid Produto produto, BindingResult errors, Model model, RedirectAttributes redirectAttributes) {
        if (errors.hasErrors()) {
            List<Categoria> categorias = categoriaRepository.findAll();
            model.addAttribute("todasCategorias", categorias);
            return "produto_form";
        }
        produtoRepository.save(produto);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Produto salvo com sucesso!");
        return "redirect:/produtos";
    }

    @GetMapping("/produtos/{id}")
    public String atualizarProduto(@PathVariable("id") Integer id, Model model) {
        Optional<Produto> prodOpt = produtoRepository.findById(id);
        Produto produto = prodOpt.orElse(null);
        List<Categoria> categorias = categoriaRepository.findAll();
        
        model.addAttribute("produto", produto);
        model.addAttribute("todasCategorias", categorias);
        return "produto_form";
    }

    @GetMapping("/produtos/delete/{id}")
    public String excluirProduto(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        Optional<Produto> prodOpt = produtoRepository.findById(id);
        if (prodOpt.isPresent()) {
            produtoRepository.delete(prodOpt.get());
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Produto excluído com sucesso!");
        } else {
            redirectAttributes.addFlashAttribute("mensagemErro", "Produto não encontrado.");
        }
        return "redirect:/produtos";
    }
}