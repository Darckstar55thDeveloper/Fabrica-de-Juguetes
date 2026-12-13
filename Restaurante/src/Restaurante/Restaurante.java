package Restaurante;

public class Restaurante {
    private int cantPlatos;
    private int cantPedidos;

   private Pedido[] pedidos;
   private Plato[] carta;

   public Restaurante(){
       this.cantPlatos = 0;
       this.cantPedidos = 0;
       this.pedidos = new Pedido[3];
       this.carta = new Plato[5];
   }

   public void abrirPedido(int mesa){
       if(this.cantPedidos < 3){
           Pedido nuevoPedido = new Pedido(mesa);
           this.pedidos[this.cantPedidos] = nuevoPedido;
           this.cantPedidos++;
           IO.println("Pedido abierto para la mesa " + mesa);
       }
   }

}
