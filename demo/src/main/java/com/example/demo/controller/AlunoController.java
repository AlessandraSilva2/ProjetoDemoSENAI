package com.example.demo.controller;

import com.example.demo.model.Aluno;
import com.example.demo.repository.AlunoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlunoController {

    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    // Mostrar lista de alunos
    @GetMapping("/alunos")
    public String listarAlunos(Model model) {
        model.addAttribute("alunos", alunoRepository.findAll());
        return "alunos"; // template alunos.html
    }

    // Mostrar formulário de cadastro
    @GetMapping("/alunos/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("aluno", new Aluno());
        model.addAttribute("acao", "Cadastrar"); // indica ação no formulário
        return "cadastrar-aluno";
    }

    // Salvar aluno
    @PostMapping("/alunos")
    public String salvarAluno(Aluno aluno) {
        alunoRepository.save(aluno);
        return "redirect:/alunos";
    }

    // Mostrar formulário de edição
    @GetMapping("/alunos/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable("id") Long id, Model model) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aluno inválido Id:" + id));
        model.addAttribute("aluno", aluno);
        model.addAttribute("acao", "Atualizar"); // indica ação no formulário
        return "cadastrar-aluno";
    }

    // Atualizar aluno
    @PostMapping("/alunos/{id}")
    public String atualizarAluno(@PathVariable("id") Long id, Aluno alunoAtualizado) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aluno inválido Id:" + id));

        aluno.setNome(alunoAtualizado.getNome());
        aluno.setMatricula(alunoAtualizado.getMatricula());
        aluno.setEmail(alunoAtualizado.getEmail());

        alunoRepository.save(aluno);
        return "redirect:/alunos";
    }

    // Excluir aluno
    @GetMapping("/alunos/excluir/{id}")
    public String excluirAluno(@PathVariable("id") Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aluno inválido Id:" + id));
        alunoRepository.delete(aluno);
        return "redirect:/alunos";
    }
}
