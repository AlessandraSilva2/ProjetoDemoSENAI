package com.example.demo.controller;

import com.example.demo.model.Evento;
import com.example.demo.repository.EventoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EventoController {

    private final EventoRepository eventoRepository;

    public EventoController(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    // Mostrar lista de eventos
    @GetMapping("/eventos")
    public String listarEventos(Model model) {
        model.addAttribute("eventos", eventoRepository.findAll());
        return "eventos"; // template eventos.html
    }

    // Mostrar formulário de cadastro
    @GetMapping("/eventos/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("evento", new Evento());
        model.addAttribute("acao", "Cadastrar"); // indica ação no formulário
        return "cadastrar-evento";
    }

    // Salvar evento
    @PostMapping("/eventos")
    public String salvarEvento(Evento evento) {
        eventoRepository.save(evento);
        return "redirect:/eventos";
    }

    // Mostrar formulário de edição
    @GetMapping("/eventos/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable("id") Long id, Model model) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento inválido Id:" + id));
        model.addAttribute("evento", evento);
        model.addAttribute("acao", "Atualizar"); // indica ação no formulário
        return "cadastrar-evento";
    }

    // Atualizar evento
    @PostMapping("/eventos/{id}")
    public String atualizarEvento(@PathVariable("id") Long id, Evento eventoAtualizado) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento inválido Id:" + id));

        evento.setNome(eventoAtualizado.getNome());
        evento.setData(eventoAtualizado.getData());
        evento.setLocal(eventoAtualizado.getLocal());

        eventoRepository.save(evento);
        return "redirect:/eventos";
    }

    // Excluir evento
    @GetMapping("/eventos/excluir/{id}")
    public String excluirEvento(@PathVariable("id") Long id) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento inválido Id:" + id));
        eventoRepository.delete(evento);
        return "redirect:/eventos";
    }
}
