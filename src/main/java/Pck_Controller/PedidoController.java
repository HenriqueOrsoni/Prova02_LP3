package Pck_Controller;

import org.springframework.stereotype.Controller; // controller web
import org.springframework.ui.Model; // envia dados ao HTML
import org.springframework.web.bind.annotation.GetMapping; // rota GET
import org.springframework.web.bind.annotation.PathVariable; // valor da URL
import org.springframework.web.bind.annotation.PostMapping; // rota POST
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // para mensagens flash
import Pck_Model.ItemModel; // model item
import Pck_Model.PedidoModel; // model pedido
import Pck_Persistencia.ClientePersistencia; // lista clientes
import Pck_Persistencia.ItemPersistencia; // persistência item
import Pck_Persistencia.PedidoPersistencia; // persistência pedido
import Pck_Persistencia.ProdutoPersistencia; // lista produtos

@Controller
public class PedidoController {
 PedidoPersistencia pedidoPersistencia=new PedidoPersistencia(); // pedidos
 ClientePersistencia clientePersistencia=new ClientePersistencia(); // clientes
 ProdutoPersistencia produtoPersistencia=new ProdutoPersistencia(); // produtos
 ItemPersistencia itemPersistencia=new ItemPersistencia(); // itens

 // abre formulário de pedido
 @GetMapping("/pedidos/novo")
 public String novo(Model model) throws Exception{
 model.addAttribute("pedido",new PedidoModel());
 model.addAttribute("clientes",clientePersistencia.listarCliente());
 return "pedido-form";
 }

 // salva pedido
 @PostMapping("/pedidos/salvar")
 public String salvar(PedidoModel pedido) throws Exception{
 pedidoPersistencia.inserirPedido(pedido);
 return "redirect:/pedidos/listar";
 }

 // lista pedidos
 @GetMapping("/pedidos/listar")
 public String listar(Model model) throws Exception{
 model.addAttribute("pedidos",pedidoPersistencia.listarPedido());
 return "pedido-lista";
 }

 // mostra detalhes do pedido e seus itens
 @GetMapping("/pedidos/detalhe/{codigo}")
 public String detalhe(@PathVariable int codigo,Model model) throws Exception{
 model.addAttribute("pedido",pedidoPersistencia.consultarPedido(codigo));
 model.addAttribute("itens",itemPersistencia.listarItensPedido(codigo));
 model.addAttribute("produtos",produtoPersistencia.listarProduto());
 model.addAttribute("item",new ItemModel());
 return "pedido-detalhe";
 }

 // adiciona item ao pedido
 @PostMapping("/itens/salvar")
 public String salvarItem(ItemModel item, RedirectAttributes redirectAttributes) throws Exception {
     try {
         itemPersistencia.inserirItem(item);
     } catch (Exception e) {
         String cleanMessage = e.getMessage();
         // Se for SQLException, tentamos obter apenas o texto do SIGNAL
         if (e instanceof java.sql.SQLException) {
             cleanMessage = e.getMessage();
             // Mensagens do MariaDB costumam vir no formato: (conn=XX) Message
             if (cleanMessage.contains(": ")) {
                 cleanMessage = cleanMessage.substring(cleanMessage.lastIndexOf(": ") + 2);
             }
         }
         redirectAttributes.addFlashAttribute("error", "Não foi possível adicionar o item: " + cleanMessage);
     }
     return "redirect:/pedidos/detalhe/"+item.getA02_codigo();
 }

 // exclui item do pedido
 @GetMapping("/itens/excluir/{a04}/{a02}/{a03}")
 public String excluirItem(@PathVariable int a04,@PathVariable int a02,@PathVariable int a03) throws Exception{
 itemPersistencia.excluirItem(a04,a02,a03);
 return "redirect:/pedidos/detalhe/"+a02;
 }

 // exclui pedido
 @GetMapping("/pedidos/excluir/{codigo}")
 public String excluirPedido(@PathVariable int codigo) throws Exception{
 pedidoPersistencia.excluirPedido(codigo);
 return "redirect:/pedidos/listar";
 }
}
