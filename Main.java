

public class Main {
    static int falhas = 0;

    static Mao mao(int... valores) {
        Mao m = new Mao();
        for (int v : valores) {
            m.adicionar(new Carta(Naipe.COPAS, v));
        }
        return m;
    }

    static void verificar(String nome, Object esperado, Object obtido) {
        if (esperado.equals(obtido)) {
            System.out.println("OK      " + nome);
        } else {
            System.out.println("FALHOU  " + nome + "  (esperado: " + esperado + ", obtido: " + obtido + ")");
            falhas++;
        }
    }

    public static void main(String[] args) {
        // valor()   →  1 = Ás, 11 = Valete, 12 = Dama, 13 = Rei
        verificar("Rei + 7",            17, mao(13, 7).valor());
        verificar("Ás + Rei",           21, mao(1, 13).valor());
        verificar("Ás + 9 + 5",         15, mao(1, 9, 5).valor());
        verificar("Ás + 5 + Rei",       16, mao(1, 5, 13).valor());
        verificar("Ás + Ás",            12, mao(1, 1).valor());
        verificar("Ás + Ás + 9",        21, mao(1, 1, 9).valor());
        verificar("4 Ases",             14, mao(1, 1, 1, 1).valor());
        verificar("Valete + Dama",      20, mao(11, 12).valor());
        verificar("Rei + Dama + 5",     25, mao(13, 12, 5).valor());
        verificar("mão vazia",           0, mao().valor());

        // rebentou()
        verificar("Rei + Dama + 5 rebentou",       true,  mao(13, 12, 5).rebentou());
        verificar("Rei + Dama + Ás não rebentou",  false, mao(13, 12, 1).rebentou());
        verificar("21 exato não rebenta",          false, mao(10, 5, 6).rebentou());

        // eBlackjack()
        verificar("Ás + Rei é blackjack",          true,  mao(1, 13).eBlackjack());
        verificar("Rei + 5 + 6 não é blackjack",   false, mao(13, 5, 6).eBlackjack());
        verificar("Rei + 9 não é blackjack",       false, mao(13, 9).eBlackjack());
        verificar("Rei + Dama + Ás + 5",          26,   mao(13, 12, 1, 5).valor());
        verificar("Rei + Dama + Ás + 5 rebentou", true, mao(13, 12, 1, 5).rebentou());

        // toString() (só para veres o formato)
        System.out.println("\n" + mao(1, 13));

        System.out.println(falhas == 0 ? "\nTodos os testes passaram! ✅" : "\n" + falhas + " teste(s) falharam");
    }
}