import java.util.*;


class Baralho{
    private ArrayList<Carta> lista_cartas = new ArrayList<>();

    public Baralho() {
        for (Naipe naipe : Naipe.values()){
            for (int j = 1; j <= 13; j++) {
                lista_cartas.add(new Carta(naipe, j) );
            }
        }
    }
    
    Carta primeiraCarta() {
        return lista_cartas.get(0);
    }

    void baralhar() {
        Collections.shuffle(lista_cartas);
    }

    Carta tiraCarta() {
        if (lista_cartas.isEmpty()){
            throw new IllegalStateException("O baralho está vazio");
        } else {
            return lista_cartas.remove(lista_cartas.size() - 1);
        }
    }

    int cartasRestantes() {
        return  lista_cartas.size();
    }

}