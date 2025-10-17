package com.example.demo.controller;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Mostrar lista de clientes
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll());
        return "clientes"; // template clientes.html
    }

    // Mostrar formulário de cadastro
    @GetMapping("/clientes/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("acao", "Cadastrar"); // indica ação no formulário
        return "cadastrar-cliente";
    }

    // Salvar cliente
    @PostMapping("/clientes")
    public String salvarCliente(Cliente cliente) {
        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    // Mostrar formulário de edição
    @GetMapping("/clientes/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable("id") Long id, Model model) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente inválido Id:" + id));
        model.addAttribute("cliente", cliente);
        model.addAttribute("acao", "Atualizar"); // indica ação no formulário
        return "cadastrar-cliente";
    }

    // Atualizar cliente
    @PostMapping("/clientes/{id}")
    public String atualizarCliente(@PathVariable("id") Long id, Cliente clienteAtualizado) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente inválido Id:" + id));

        cliente.setNome(clienteAtualizado.getNome());
        cliente.setEmail(clienteAtualizado.getEmail());

        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    // Excluir cliente
    @GetMapping("/clientes/excluir/{id}")
    public String excluirCliente(@PathVariable("id") Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente inválido Id:" + id));
        clienteRepository.delete(cliente);
        return "redirect:/clientes";
    }
}
