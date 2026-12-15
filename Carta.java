
public class Carta{
    private int valor;
    private Naipe naipe;


    public Carta(Naipe naipe, int valor){
        this.naipe = naipe;
        this.valor = valor;        
    }

    public Naipe naipe() {
        return this.naipe;
    }

    public int getValor() {
        return this.valor;
    }

    @Override
    public String toString() {
        switch (valor) {
            case 1:
                return "Às de " + naipe;
            case 11:
                return "Valete de " + naipe;
            case 12:
                return "Dama de " + naipe;
            case 13:
                return "Rei de " + naipe;
            default:
                return valor + " de " + naipe;
        }
    }
}