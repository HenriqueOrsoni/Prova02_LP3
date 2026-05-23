package Pck_Persistencia;

import java.sql.CallableStatement; // chama procedures
import java.sql.Date; // converte LocalDate
import java.sql.ResultSet; // armazena resultados
import java.sql.SQLException; // trata erros do banco
import java.util.ArrayList; // lista de objetos
import Pck_DAO.ConexaoMySql; // conexão
import Pck_Model.PedidoModel; // model pedido

public class PedidoPersistencia {
 CallableStatement oCall; // objeto para procedure
 ConexaoMySql oConectar=new ConexaoMySql(); // conexão
 ResultSet oResultSet; // resultado das consultas
 private static final String login="root"; // usuário
 private static final String senha="mysql4@11"; // senha

 // insere pedido usando procedure
 public void inserirPedido(PedidoModel objPedido) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_INS_PEDIDO_02(?,?)}");
 oCall.setDate(1,Date.valueOf(objPedido.getA02_data()));
 oCall.setInt(2,objPedido.getA01_codigo());
 oCall.execute();
 oCall.close();
 }

 // atualiza pedido usando procedure
 public void atualizarPedido(PedidoModel objPedido) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_UPD_PEDIDO_02(?,?,?)}");
 oCall.setInt(1,objPedido.getA02_codigo());
 oCall.setDate(2,Date.valueOf(objPedido.getA02_data()));
 oCall.setInt(3,objPedido.getA01_codigo());
 oCall.execute();
 oCall.close();
 }

 // exclui pedido usando procedure
 public void excluirPedido(int codigo) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_DEL_PEDIDO_02(?)}");
 oCall.setInt(1,codigo);
 oCall.execute();
 oCall.close();
 }

 // consulta pedido por código
 public PedidoModel consultarPedido(int codigo) throws SQLException {
 PedidoModel objPedido=new PedidoModel();
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_SEL_PEDIDO_ID_02(?)}");
 oCall.setInt(1,codigo);
 oResultSet=oCall.executeQuery();
 if(oResultSet.next()){
 objPedido.setA02_codigo(oResultSet.getInt("A02_codigo"));
 objPedido.setA02_data(oResultSet.getDate("A02_data").toLocalDate());
 objPedido.setA02_valor_total(oResultSet.getDouble("A02_valor_total"));
 objPedido.setA01_codigo(oResultSet.getInt("A01_codigo"));
 objPedido.setA01_nome(oResultSet.getString("A01_nome"));
 }
 oResultSet.close();
 oCall.close();
 return objPedido;
 }

 // consulta todos os pedidos
 public ArrayList<PedidoModel> listarPedido() throws SQLException {
 ArrayList<PedidoModel> lista=new ArrayList<>();
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_SEL_PEDIDO_02()}");
 oResultSet=oCall.executeQuery();
 while(oResultSet.next()){
 PedidoModel objPedido=new PedidoModel();
 objPedido.setA02_codigo(oResultSet.getInt("A02_codigo"));
 objPedido.setA02_data(oResultSet.getDate("A02_data").toLocalDate());
 objPedido.setA02_valor_total(oResultSet.getDouble("A02_valor_total"));
 objPedido.setA01_codigo(oResultSet.getInt("A01_codigo"));
 objPedido.setA01_nome(oResultSet.getString("A01_nome"));
 lista.add(objPedido);
 }
 oResultSet.close();
 oCall.close();
 return lista;
 }
}
