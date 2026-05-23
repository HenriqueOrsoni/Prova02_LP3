package Pck_Model;

import java.time.LocalDate; // data do pedido
import java.util.ArrayList; // lista de itens

public class PedidoModel {
 private int a02_codigo; // chave primária
 private LocalDate a02_data; // data do pedido
 private double a02_valor_total; // total do pedido
 private int a01_codigo; // cliente do pedido
 private String a01_nome; // nome do cliente para exibição

 public int getA02_codigo(){ return a02_codigo; }
 public void setA02_codigo(int a02_codigo){
 if(a02_codigo<0){ throw new IllegalArgumentException("Código inválido"); }
 this.a02_codigo=a02_codigo;
 }

 public LocalDate getA02_data(){ return a02_data; }
 public void setA02_data(LocalDate a02_data){
 if(a02_data==null){ throw new IllegalArgumentException("Data obrigatória"); }
 this.a02_data=a02_data;
 }

 public double getA02_valor_total(){ return a02_valor_total; }
 public void setA02_valor_total(double a02_valor_total){
 if(a02_valor_total<0){ throw new IllegalArgumentException("Total não pode ser negativo"); }
 this.a02_valor_total=a02_valor_total;
 }

 public int getA01_codigo(){ return a01_codigo; }
 public void setA01_codigo(int a01_codigo){
 if(a01_codigo<=0){ throw new IllegalArgumentException("Cliente obrigatório"); }
 this.a01_codigo=a01_codigo;
 }

 public String getA01_nome(){ return a01_nome; }
 public void setA01_nome(String a01_nome){ this.a01_nome=a01_nome; }

 public void calcularTotal(ArrayList<ItemModel> itens){
 double total=0;
 for(ItemModel item:itens){ total+=item.getA04_valor_item(); }
 setA02_valor_total(total);
 }
}
