package Pck_Persistencia;

import java.sql.CallableStatement; // chama procedures
import java.sql.ResultSet; // armazena resultados
import java.sql.SQLException; // trata erros do banco
import java.util.ArrayList; // lista de objetos
import Pck_DAO.ConexaoMySql; // conexão
import Pck_Model.ClienteModel; // model cliente

public class ClientePersistencia {
 CallableStatement oCall; // objeto para procedure
 ConexaoMySql oConectar=new ConexaoMySql(); // conexão
 ResultSet oResultSet; // resultado das consultas
 private static final String login="root"; // usuário
 private static final String senha="mysql4@11"; // senha

 // insere cliente usando procedure
 public void inserirCliente(ClienteModel objCliente) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_INS_CLIENTE_01(?,?,?,?,?)}");
 oCall.setString(1,objCliente.getA01_nome());
 oCall.setString(2,objCliente.getA01_endereco());
 oCall.setString(3,objCliente.getA01_telefone());
 oCall.setString(4,objCliente.getA01_cpf());
 oCall.setBigDecimal(5,java.math.BigDecimal.valueOf(objCliente.getA01_credito()));
 oCall.execute();
 oCall.close();
 }

 // atualiza cliente usando procedure
 public void atualizarCliente(ClienteModel objCliente) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_UPD_CLIENTE_01(?,?,?,?,?,?)}");
 oCall.setInt(1,objCliente.getA01_codigo());
 oCall.setString(2,objCliente.getA01_nome());
 oCall.setString(3,objCliente.getA01_endereco());
 oCall.setString(4,objCliente.getA01_telefone());
 oCall.setString(5,objCliente.getA01_cpf());
 oCall.setBigDecimal(6,java.math.BigDecimal.valueOf(objCliente.getA01_credito()));
 oCall.execute();
 oCall.close();
 }

 // exclui cliente usando procedure
 public void excluirCliente(int codigo) throws SQLException {
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_DEL_CLIENTE_01(?)}");
 oCall.setInt(1,codigo);
 oCall.execute();
 oCall.close();
 }

 // consulta cliente por código
 public ClienteModel consultarCliente(int codigo) throws SQLException {
 ClienteModel objCliente=new ClienteModel();
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_SEL_CLIENTE_ID_01(?)}");
 oCall.setInt(1,codigo);
 oResultSet=oCall.executeQuery();
 if(oResultSet.next()){
 objCliente.setA01_codigo(oResultSet.getInt("A01_codigo"));
 objCliente.setA01_nome(oResultSet.getString("A01_nome"));
 objCliente.setA01_endereco(oResultSet.getString("A01_endereco"));
 objCliente.setA01_telefone(oResultSet.getString("A01_telefone"));
 objCliente.setA01_cpf(oResultSet.getString("A01_cpf"));
 objCliente.setA01_credito(oResultSet.getDouble("A01_credito"));
 }
 oResultSet.close();
 oCall.close();
 return objCliente;
 }

 // consulta todos os clientes
 public ArrayList<ClienteModel> listarCliente() throws SQLException {
 ArrayList<ClienteModel> lista=new ArrayList<>();
 oCall=oConectar.getConexao(login,senha).prepareCall("{call PROC_SEL_CLIENTE_01()}");
 oResultSet=oCall.executeQuery();
 while(oResultSet.next()){
 ClienteModel objCliente=new ClienteModel();
 objCliente.setA01_codigo(oResultSet.getInt("A01_codigo"));
 objCliente.setA01_nome(oResultSet.getString("A01_nome"));
 objCliente.setA01_endereco(oResultSet.getString("A01_endereco"));
 objCliente.setA01_telefone(oResultSet.getString("A01_telefone"));
 objCliente.setA01_cpf(oResultSet.getString("A01_cpf"));
 objCliente.setA01_credito(oResultSet.getDouble("A01_credito"));
 lista.add(objCliente);
 }
 oResultSet.close();
 oCall.close();
 return lista;
 }
}
