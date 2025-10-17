package com.example.demo.controller;

import com.example.demo.model.Coordenador;
import com.example.demo.repository.CoordenadorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CoordenadorController {

    private final CoordenadorRepository coordenadorRepository;

    public CoordenadorController(CoordenadorRepository coordenadorRepository) {
        this.coordenadorRepository = coordenadorRepository;
    }

    // Mostrar lista de coordenadores
    @GetMapping("/coordenadores")
    public String listarCoordenadores(Model model) {
        model.addAttribute("coordenadores", coordenadorRepository.findAll());
        return "coordenadores"; // template coordenadores.html
    }

    // Mostrar formulário de cadastro
    @GetMapping("/coordenadores/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("coordenador", new Coordenador());
        model.addAttribute("acao", "Cadastrar"); // indica ação no formulário
        return "cadastrar-coordenador";
    }

    // Salvar coordenador
    @PostMapping("/coordenadores")
    public String salvarCoordenador(Coordenador coordenador) {
        coordenadorRepository.save(coordenador);
        return "redirect:/coordenadores";
    }

    // Mostrar formulário de edição
    @GetMapping("/coordenadores/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable("id") Long id, Model model) {
        Coordenador coordenador = coordenadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Coordenador inválido Id:" + id));
        model.addAttribute("coordenador", coordenador);
        model.addAttribute("acao", "Atualizar"); // indica ação no formulário
        return "cadastrar-coordenador";
    }

    // Atualizar coordenador
    @PostMapping("/coordenadores/{id}")
    public String atualizarCoordenador(@PathVariable("id") Long id, Coordenador coordenadorAtualizado) {
        Coordenador coordenador = coordenadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Coordenador inválido Id:" + id));

        coordenador.setNome(coordenadorAtualizado.getNome());
        coordenador.setSetor(coordenadorAtualizado.getSetor());
        coordenador.setEmail(coordenadorAtualizado.getEmail());

        coordenadorRepository.save(coordenador);
        return "redirect:/coordenadores";
    }

    // Excluir coordenador
    @GetMapping("/coordenadores/excluir/{id}")
    public String excluirCoordenador(@PathVariable("id") Long id) {
        Coordenador coordenador = coordenadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Coordenador inválido Id:" + id));
        coordenadorRepository.delete(coordenador);
        return "redirect:/coordenadores";
    }
}
