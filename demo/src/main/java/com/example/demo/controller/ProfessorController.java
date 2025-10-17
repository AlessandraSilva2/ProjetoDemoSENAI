package com.example.demo.controller;

import com.example.demo.model.Professor;
import com.example.demo.repository.ProfessorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfessorController {

    private final ProfessorRepository professorRepository;

    public ProfessorController(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    // Mostrar lista de professores
    @GetMapping("/professores")
    public String listarProfessores(Model model) {
        model.addAttribute("professores", professorRepository.findAll());
        return "professores"; // template professores.html
    }

    // Mostrar formulário de cadastro
    @GetMapping("/professores/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("professor", new Professor());
        model.addAttribute("acao", "Cadastrar"); // indica ação no formulário
        return "cadastrar-professor";
    }

    // Salvar professor
    @PostMapping("/professores")
    public String salvarProfessor(Professor professor) {
        professorRepository.save(professor);
        return "redirect:/professores";
    }

    // Mostrar formulário de edição
    @GetMapping("/professores/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable("id") Long id, Model model) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido Id:" + id));
        model.addAttribute("professor", professor);
        model.addAttribute("acao", "Atualizar"); // indica ação no formulário
        return "cadastrar-professor";
    }

    // Atualizar professor
    @PostMapping("/professores/{id}")
    public String atualizarProfessor(@PathVariable("id") Long id, Professor professorAtualizado) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido Id:" + id));

        professor.setNome(professorAtualizado.getNome());
        professor.setDisciplina(professorAtualizado.getDisciplina());
        professor.setEmail(professorAtualizado.getEmail());

        professorRepository.save(professor);
        return "redirect:/professores";
    }

    // Excluir professor
    @GetMapping("/professores/excluir/{id}")
    public String excluirProfessor(@PathVariable("id") Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido Id:" + id));
        professorRepository.delete(professor);
        return "redirect:/professores";
    }
}
