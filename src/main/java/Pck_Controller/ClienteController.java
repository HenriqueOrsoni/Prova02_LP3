package Pck_Controller;

import org.springframework.stereotype.Controller; // controller web
import org.springframework.ui.Model; // envia dados ao HTML
import org.springframework.web.bind.annotation.GetMapping; // rota GET
import org.springframework.web.bind.annotation.PathVariable; // valor da URL
import org.springframework.web.bind.annotation.PostMapping; // rota POST
import Pck_Model.ClienteModel; // model cliente
import Pck_Persistencia.ClientePersistencia; // persistência cliente

@Controller
public class ClienteController {
 ClientePersistencia oPersistencia=new ClientePersistencia(); // acesso ao banco

 // abre formulário de cliente
 @GetMapping("/clientes/novo")
 public String novo(Model model){
 model.addAttribute("cliente",new ClienteModel());
 return "cliente-form";
 }

 // salva novo cliente
 @PostMapping("/clientes/salvar")
 public String salvar(ClienteModel cliente) throws Exception{
 oPersistencia.inserirCliente(cliente);
 return "redirect:/clientes/listar";
 }

 // lista clientes
 @GetMapping("/clientes/listar")
 public String listar(Model model) throws Exception{
 model.addAttribute("clientes",oPersistencia.listarCliente());
 return "cliente-lista";
 }

 // abre edição de cliente
 @GetMapping("/clientes/editar/{codigo}")
 public String editar(@PathVariable int codigo,Model model) throws Exception{
 model.addAttribute("cliente",oPersistencia.consultarCliente(codigo));
 return "cliente-editar";
 }

 // atualiza cliente
 @PostMapping("/clientes/atualizar")
 public String atualizar(ClienteModel cliente) throws Exception{
 oPersistencia.atualizarCliente(cliente);
 return "redirect:/clientes/listar";
 }

 // exclui cliente
 @GetMapping("/clientes/excluir/{codigo}")
 public String excluir(@PathVariable int codigo) throws Exception{
 oPersistencia.excluirCliente(codigo);
 return "redirect:/clientes/listar";
 }
}
