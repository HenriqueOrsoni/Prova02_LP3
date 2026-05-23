package Pck_Controller;

import org.springframework.stereotype.Controller; // controller web
import org.springframework.ui.Model; // envia dados ao HTML
import org.springframework.web.bind.annotation.GetMapping; // rota GET
import org.springframework.web.bind.annotation.PathVariable; // valor da URL
import org.springframework.web.bind.annotation.PostMapping; // rota POST
import Pck_Model.ProdutoModel; // model produto
import Pck_Persistencia.ProdutoPersistencia; // persistência produto

@Controller
public class ProdutoController {
 ProdutoPersistencia oPersistencia=new ProdutoPersistencia(); // acesso ao banco

 // abre formulário de produto
 @GetMapping("/produtos/novo")
 public String novo(Model model){
 model.addAttribute("produto",new ProdutoModel());
 return "produto-form";
 }

 // salva novo produto
 @PostMapping("/produtos/salvar")
 public String salvar(ProdutoModel produto) throws Exception{
 oPersistencia.inserirProduto(produto);
 return "redirect:/produtos/listar";
 }

 // lista produtos
 @GetMapping("/produtos/listar")
 public String listar(Model model) throws Exception{
 model.addAttribute("produtos",oPersistencia.listarProduto());
 return "produto-lista";
 }

 // abre edição de produto
 @GetMapping("/produtos/editar/{codigo}")
 public String editar(@PathVariable int codigo,Model model) throws Exception{
 model.addAttribute("produto",oPersistencia.consultarProduto(codigo));
 return "produto-editar";
 }

 // atualiza produto
 @PostMapping("/produtos/atualizar")
 public String atualizar(ProdutoModel produto) throws Exception{
 oPersistencia.atualizarProduto(produto);
 return "redirect:/produtos/listar";
 }

 // exclui produto
 @GetMapping("/produtos/excluir/{codigo}")
 public String excluir(@PathVariable int codigo) throws Exception{
 oPersistencia.excluirProduto(codigo);
 return "redirect:/produtos/listar";
 }
}
