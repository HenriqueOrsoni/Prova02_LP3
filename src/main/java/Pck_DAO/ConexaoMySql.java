package Pck_DAO;

import java.sql.Connection; // representa conexão
import java.sql.DriverManager; // abre conexão
import java.sql.SQLException; // trata erros do banco

public class ConexaoMySql {
 Connection oConexao; // conexão aberta

 // abre conexão com o banco testespring
 public Connection getConexao(String login,String senha) throws SQLException {
 oConexao=DriverManager.getConnection("jdbc:mysql://localhost:3306/testespring",login,senha);
 return oConexao;
 }

 // fecha conexão aberta
 public void desconectar() {
 try{
 if(oConexao!=null){ oConexao.close(); }
 }catch(Exception erro){
 erro.printStackTrace();
 }
 }
}
