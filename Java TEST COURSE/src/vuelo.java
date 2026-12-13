public class vuelo {
    private String codigo;
    private String destino;

    public vuelo(String codigo, String destino){
        this.codigo = codigo;
        this.destino = destino;
    }

    public void mostrar(){
        IO.println(codigo + " -> " + destino);
    }

}
