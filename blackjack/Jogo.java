public class Jogo {
    Baralho b = new Baralho();
    Mao m_jogador = new Mao();
    Mao m_banca = new Mao();

    void distribuirInicial() {
        Carta atual = b.tiraCarta();
        m_banca.adicionar(atual);
        System.out.println("Banca " + atual.toString() + " valor: " + m_banca.valor());
        atual = b.tiraCarta();
        m_jogador.adicionar(atual);
        atual = b.tiraCarta();
        m_banca.adicionar(atual);
        atual = b.tiraCarta();
        m_jogador.adicionar(atual);
        System.out.println("Jogador " + atual.toString() + " valor: " + m_jogador.valor());

    }

    void jogadorPede(){
        m_jogador.adicionar(b.tiraCarta());
    }

    void jogarBanca() {
        while (m_banca.valor() < 17) {
            m_banca.adicionar(b.tiraCarta());
        }
    }

    Mao getJogador() {
        return this.m_jogador;
    }

    Mao getBanca() {
        return this.m_banca;
    }

    static Resultado decidir(Mao m_jogador, Mao m_banca) {
        if (m_jogador.rebentou()){
            return Resultado.BANCA_GANHA;
        }
        else if (!m_jogador.rebentou() && m_banca.rebentou()) {
            return Resultado.JOGADOR_GANHA;
        }
        else if (m_banca.eBlackjack()){
            if (m_jogador.eBlackjack()) {
                return Resultado.EMPATE;
            }
            else {
                return Resultado.BANCA_GANHA;
            }
        }
        else if (m_jogador.eBlackjack() && !m_banca.eBlackjack()) {
            return Resultado.JOGADOR_GANHA;
        }
        else{
            if(m_jogador.valor() == m_banca.valor()) {
                return Resultado.EMPATE;
            }
            else if (m_jogador.valor() > m_banca.valor()) {
                return Resultado.JOGADOR_GANHA;
            }
            else {
                return Resultado.BANCA_GANHA;
            }
        }
    }

}