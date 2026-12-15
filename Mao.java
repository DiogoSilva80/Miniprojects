import java.util.*;

class Mao {
    private ArrayList<Carta> lista_cartas = new ArrayList<>();
    int numeroCartas() {
        return lista_cartas.size();
    }

    Carta primeiraCarta() {
        return lista_cartas.remove(lista_cartas.size() - 1);
    }

    void adicionar(Carta c) {
        lista_cartas.add(c);
    }

    int valor() {
        int total = 0;
        int as = 0;
        for (Carta c : lista_cartas) {
            int valor = c.getValor();
            if (valor >= 2 && valor <= 10) {
                total += valor;
            }
            else if (valor == 1){
                total += 11;
                as ++;
            }

            else if (valor == 11 || valor == 12 || valor == 13) {
                total += 10;
            }
        }
        while (total > 21 && as > 0){
                total -= 10;
                as --;
            }
        return total;
    }

    boolean rebentou() {
        if (valor() > 21) {
            return true;
        }
        return false;
    }

    boolean eBlackjack() {
        if (valor() == 21 && lista_cartas.size() < 3) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return lista_cartas + " = " + valor();
    }

}