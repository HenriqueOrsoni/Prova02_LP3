package Pck_Persistencia;

import java.sql.CallableStatement; // chama procedures
import java.sql.ResultSet; // armazena resultados
import java.sql.SQLException; // trata erros do banco
import java.util.ArrayList; // lista de objetos
import Pck_DAO.ConexaoMySql; // conexão
import Pck_Model.ItemModel; // model item

public class ItemPersistencia {
 CallableStatement oCall; // objeto para procedure
 ConexaoMySql oConectar=new ConexaoMySql(); // conexão
 ResultSet oResultSet; // resultado das consultas
 private static final String login="root"; // usuário
 private static final String senha="mysql4@11"; // senha

 // insere item usando procedure
 public void inserirItem(ItemModel objItem) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_INS_ITEM_04(?,?,?)}");
 oCall.setInt(1,objItem.getA02_codigo());
 oCall.setInt(2,objItem.getA03_codigo());
 oCall.setInt(3,objItem.getA04_quantidade_item());
 oCall.execute();
 oCall.close();
 }

 // atualiza quantidade do item usando procedure
 public void atualizarItem(ItemModel objItem) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_UPD_ITEM_04(?,?,?,?)}");
 oCall.setInt(1,objItem.getA04_codigo());
 oCall.setInt(2,objItem.getA02_codigo());
 oCall.setInt(3,objItem.getA03_codigo());
 oCall.setInt(4,objItem.getA04_quantidade_item());
 oCall.execute();
 oCall.close();
 }

 // exclui item usando procedure
 public void excluirItem(int a04_codigo,int a02_codigo,int a03_codigo) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_DEL_ITEM_04(?,?,?)}");
 oCall.setInt(1,a04_codigo);
 oCall.setInt(2,a02_codigo);
 oCall.setInt(3,a03_codigo);
 oCall.execute();
 oCall.close();
 }

 // consulta itens de um pedido
 public ArrayList<ItemModel> listarItensPedido(int codigoPedido) throws SQLException {
 ArrayList<ItemModel> lista=new ArrayList<>();
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_SEL_ITEM_PEDIDO_04(?)}");
 oCall.setInt(1,codigoPedido);
 oResultSet=oCall.executeQuery();
 while(oResultSet.next()){
 ItemModel objItem=new ItemModel();
 objItem.setA04_codigo(oResultSet.getInt("A04_codigo"));
 objItem.setA02_codigo(oResultSet.getInt("A02_codigo"));
 objItem.setA03_codigo(oResultSet.getInt("A03_codigo"));
 objItem.setA04_quantidade_item(oResultSet.getInt("A04_quantidade_item"));
 objItem.setA04_valor_item(oResultSet.getDouble("A04_valor_item"));
 objItem.setA03_nome(oResultSet.getString("A03_nome"));
 lista.add(objItem);
 }
 oResultSet.close();
 oCall.close();
 return lista;
 }
}
