package Pck_Model;

public class ClienteModel {
 private int a01_codigo; // chave primária
 private String a01_nome; // nome do cliente
 private String a01_endereco; // endereço do cliente
 private String a01_telefone; // telefone com 11 dígitos
 private String a01_cpf; // cpf com 11 dígitos
 private double a01_credito; // crédito disponível

 public int getA01_codigo(){ return a01_codigo; }
 public void setA01_codigo(int a01_codigo){
 if(a01_codigo<0){ throw new IllegalArgumentException("Código inválido"); }
 this.a01_codigo=a01_codigo;
 }

 public String getA01_nome(){ return a01_nome; }
 public void setA01_nome(String a01_nome){
 if(a01_nome==null || a01_nome.trim().isEmpty()){ throw new IllegalArgumentException("Nome obrigatório"); }
 if(a01_nome.length()>50){ throw new IllegalArgumentException("Nome máximo 50 caracteres"); }
 this.a01_nome=a01_nome.trim();
 }

 public String getA01_endereco(){ return a01_endereco; }
 public void setA01_endereco(String a01_endereco){
 if(a01_endereco==null || a01_endereco.trim().isEmpty()){ throw new IllegalArgumentException("Endereço obrigatório"); }
 if(a01_endereco.length()>50){ throw new IllegalArgumentException("Endereço máximo 50 caracteres"); }
 this.a01_endereco=a01_endereco.trim();
 }

 public String getA01_telefone(){ return a01_telefone; }
 public void setA01_telefone(String a01_telefone){
 if(a01_telefone==null || !a01_telefone.matches("\\d{11}")){ throw new IllegalArgumentException("Telefone deve ter 11 dígitos"); }
 this.a01_telefone=a01_telefone;
 }

 public String getA01_cpf(){ return a01_cpf; }
 public void setA01_cpf(String a01_cpf){
 if(a01_cpf==null || !a01_cpf.matches("\\d{11}")){ throw new IllegalArgumentException("CPF deve ter 11 dígitos"); }
 this.a01_cpf=a01_cpf;
 }

 public double getA01_credito(){ return a01_credito; }
 public void setA01_credito(double a01_credito){
 if(a01_credito<0){ throw new IllegalArgumentException("Crédito não pode ser negativo"); }
 this.a01_credito=a01_credito;
 }
}
