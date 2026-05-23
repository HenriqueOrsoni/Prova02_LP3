package Pck_Model;

public class ItemModel {
 private int a04_codigo; // código do item
 private int a02_codigo; // código do pedido
 private int a03_codigo; // código do produto
 private int a04_quantidade_item; // quantidade vendida
 private double a04_valor_item; // valor total do item
 private String a03_nome; // nome do produto para exibição

 public int getA04_codigo(){ return a04_codigo; }
 public void setA04_codigo(int a04_codigo){
 if(a04_codigo<0){ throw new IllegalArgumentException("Código inválido"); }
 this.a04_codigo=a04_codigo;
 }

 public int getA02_codigo(){ return a02_codigo; }
 public void setA02_codigo(int a02_codigo){
 if(a02_codigo<=0){ throw new IllegalArgumentException("Pedido obrigatório"); }
 this.a02_codigo=a02_codigo;
 }

 public int getA03_codigo(){ return a03_codigo; }
 public void setA03_codigo(int a03_codigo){
 if(a03_codigo<=0){ throw new IllegalArgumentException("Produto obrigatório"); }
 this.a03_codigo=a03_codigo;
 }

 public int getA04_quantidade_item(){ return a04_quantidade_item; }
 public void setA04_quantidade_item(int a04_quantidade_item){
 if(a04_quantidade_item<=0){ throw new IllegalArgumentException("Quantidade deve ser maior que zero"); }
 this.a04_quantidade_item=a04_quantidade_item;
 }

 public double getA04_valor_item(){ return a04_valor_item; }
 public void setA04_valor_item(double a04_valor_item){
 if(a04_valor_item<0){ throw new IllegalArgumentException("Valor do item não pode ser negativo"); }
 this.a04_valor_item=a04_valor_item;
 }

 public String getA03_nome(){ return a03_nome; }
 public void setA03_nome(String a03_nome){ this.a03_nome=a03_nome; }

 public void calcularValorItem(double valorUnitario){
 if(valorUnitario<=0){ throw new IllegalArgumentException("Valor unitário inválido"); }
 setA04_valor_item(a04_quantidade_item*valorUnitario);
 }
}
