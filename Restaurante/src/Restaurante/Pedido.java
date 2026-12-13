package Restaurante;

public class Pedido {
    private int mesa;
    private int cantidad;

    private  LineaPedido[] lineas;
    private int contadorlineas;

    public Pedido(int mesa){
        this.mesa = mesa;
        this.cantidad = 0;
        this.lineas = new LineaPedido[10];
        this.contadorlineas = 0;

    }

    public void agregar(Plato p, int c){
        if(contadorlineas < 5){
            LineaPedido nuevaLinea = new LineaPedido(p, c);
            this.lineas[contadorlineas] = nuevaLinea;
            this.contadorlineas++;

            this.cantidad += c;
        }
    }
}
