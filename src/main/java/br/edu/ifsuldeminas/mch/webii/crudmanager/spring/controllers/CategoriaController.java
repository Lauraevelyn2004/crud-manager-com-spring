package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Categoria;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.CategoriaRepository;
import jakarta.validation.Valid;

@Controller
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping("/categorias")
    public String listarCategorias(Model model) {
        List<Categoria> categorias = categoriaRepository.findAll();
        model.addAttribute("categorias", categorias);
        return "categorias";
    }

    @GetMapping("/categorias/form")
    public String categoriaForm(@ModelAttribute("categoria") Categoria categoria) {
        return "categoria_form";
    }

    @PostMapping("/categorias/save")
    public String salvarCategoria(@ModelAttribute("categoria") @Valid Categoria categoria, BindingResult errors, RedirectAttributes redirectAttributes) {
        if (errors.hasErrors()) {
            return "categoria_form";
        }
        categoriaRepository.save(categoria);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Categoria salva com sucesso!");
        return "redirect:/categorias";
    }

    @GetMapping("/categorias/{id}")
    public String atualizarCategoria(@PathVariable("id") Integer id, Model model) {
        Optional<Categoria> catOpt = categoriaRepository.findById(id);
        Categoria categoria = catOpt.orElse(null);
        model.addAttribute("categoria", categoria);
        return "categoria_form";
    }

    @GetMapping("/categorias/delete/{id}")
    public String excluirCategoria(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            Optional<Categoria> catOpt = categoriaRepository.findById(id);
            if (catOpt.isPresent()) {
                categoriaRepository.delete(catOpt.get());
                redirectAttributes.addFlashAttribute("mensagemSucesso", "Categoria excluída com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("mensagemErro", "Categoria não encontrada.");
            }
        } catch (DataIntegrityViolationException e) {
            // Captura o erro de chave estrangeira se houver produtos vinculados
            redirectAttributes.addFlashAttribute("mensagemErro", "Não é possível excluir esta categoria pois existem produtos associados a ela!");
        }
        return "redirect:/categorias";
    }
}