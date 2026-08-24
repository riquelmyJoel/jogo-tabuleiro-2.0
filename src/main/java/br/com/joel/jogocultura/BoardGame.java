package br.com.joel.jogocultura;

import java.util.List;
import java.util.Random;

public class BoardGame {
    private Player p1, p2;
    private int current = 1;
    private Challenge pending;
    private Player winner;
    private final Random random = new Random();

    /*
     * Cada casa de conhecimento possui duas perguntas diferentes:
     * uma para o Jogador 1 e outra para o Jogador 2.
     * As questões foram elevadas para nível de Ensino Médio,
     * combinando História, Sociologia, Arte, Literatura, Direitos,
     * Geografia, interpretação e pensamento crítico.
     */
    private final List<List<Challenge>> challenges = List.of(
        List.of(
            new Challenge("Terreiro • História",
                "O desenvolvimento do Candomblé no Brasil está relacionado principalmente a qual processo histórico?",
                new String[]{
                    "À transmissão e recriação de tradições de diferentes povos africanos em território brasileiro",
                    "À criação de uma religião exclusivamente europeia no século XIX",
                    "À substituição completa das culturas africanas pelas indígenas",
                    "À formação de uma prática religiosa sem relação com comunidades"
                }, 0,
                "O Candomblé se desenvolveu no Brasil por meio da transmissão, recriação e continuidade de tradições de diferentes povos africanos, em diálogo com a realidade brasileira."),
            new Challenge("Terreiro • Sociologia",
                "Além da dimensão religiosa, qual função social um terreiro pode exercer em uma comunidade?",
                new String[]{
                    "Ser apenas um espaço privado sem relações comunitárias",
                    "Preservar memórias, saberes, vínculos comunitários e práticas culturais",
                    "Impedir a transmissão oral de conhecimentos",
                    "Eliminar diferenças entre todas as tradições afro-brasileiras"
                }, 1,
                "Terreiros podem funcionar como espaços de culto, sociabilidade, transmissão de conhecimentos, preservação de memória e fortalecimento comunitário. As características variam entre comunidades.")
        ),
        List.of(
            new Challenge("Atabaque • Música",
                "Em muitos contextos de Candomblé, por que os toques dos atabaques não devem ser entendidos apenas como música para entretenimento?",
                new String[]{
                    "Porque não possuem qualquer dimensão artística",
                    "Porque fazem parte de contextos rituais e possuem funções culturais específicas",
                    "Porque são usados exclusivamente fora dos terreiros",
                    "Porque qualquer toque possui exatamente o mesmo significado em todas as casas"
                }, 1,
                "Os toques podem integrar contextos rituais e ter funções específicas. Não existe um único padrão universal: práticas e significados podem variar conforme a tradição e o terreiro."),
            new Challenge("Atabaque • Cultura",
                "Qual conceito ajuda a explicar a transmissão de conhecimentos musicais entre gerações em comunidades de terreiro?",
                new String[]{
                    "Memória e tradição oral",
                    "Isolamento cultural",
                    "Apagamento histórico",
                    "Uniformização obrigatória"
                }, 0,
                "A tradição oral e a memória coletiva têm papel importante na transmissão de conhecimentos em muitas comunidades. Isso não significa ausência de registros escritos, mas valorização da aprendizagem pela convivência e pela prática.")
        ),
        List.of(
            new Challenge("Natureza • Filosofia",
                "Uma abordagem adequada para estudar a relação com a natureza em muitas tradições de matriz africana é:",
                new String[]{
                    "Considerá-la apenas como cenário sem valor cultural",
                    "Reconhecer relações de cuidado, respeito e significado cultural atribuídas a elementos naturais",
                    "Afirmar que todas as comunidades possuem exatamente a mesma visão",
                    "Separar completamente cultura e ambiente"
                }, 1,
                "Muitas tradições de matriz africana atribuem importância cultural e espiritual à relação com elementos naturais. É importante evitar generalizações: diferentes comunidades têm práticas e interpretações próprias."),
            new Challenge("Natureza • Ecologia",
                "Qual relação entre cultura e educação ambiental pode ser construída a partir do estudo das tradições de terreiro?",
                new String[]{
                    "O conhecimento cultural pode estimular reflexão sobre cuidado, território e preservação",
                    "A cultura impede qualquer estudo científico do ambiente",
                    "A preservação ambiental não possui dimensão social",
                    "Tradições culturais devem ser excluídas de debates ambientais"
                }, 0,
                "O estudo de diferentes formas de relação com território e natureza pode ampliar o debate sobre cuidado ambiental, memória e responsabilidade coletiva, sem substituir o conhecimento científico.")
        ),
        List.of(
            new Challenge("Vestimentas • Identidade",
                "Ao analisar vestimentas de uma comunidade de terreiro, qual é a postura mais adequada do ponto de vista antropológico?",
                new String[]{
                    "Reduzir a roupa a uma fantasia exótica",
                    "Considerar contexto, identidade, tradição e significado atribuído pela própria comunidade",
                    "Presumir que uma cor possui o mesmo significado em todo o Brasil",
                    "Ignorar quem produz e utiliza a vestimenta"
                }, 1,
                "A análise cultural deve considerar o contexto e os significados atribuídos pelos próprios participantes. Cores, tecidos, adornos e formas de vestir podem variar entre tradições e comunidades."),
            new Challenge("Vestimentas • Arte",
                "Por que uma vestimenta ritual pode ser estudada também como patrimônio cultural?",
                new String[]{
                    "Porque pode reunir técnicas, materiais, memória, estética e conhecimentos transmitidos entre gerações",
                    "Porque todo objeto religioso é automaticamente igual em qualquer cultura",
                    "Porque seu valor depende apenas do preço do tecido",
                    "Porque patrimônio cultural é somente aquilo que está em museus"
                }, 0,
                "Patrimônio cultural também envolve saberes, práticas, técnicas e formas de expressão. Uma vestimenta pode reunir memória, estética, técnicas artesanais e significados comunitários.")
        ),
        List.of(
            new Challenge("Ancestralidade • História",
                "Em um estudo sobre ancestralidade, qual interpretação é mais adequada?",
                new String[]{
                    "Ancestralidade significa apenas montar uma árvore genealógica",
                    "Envolve memória, conhecimentos, experiências e vínculos entre gerações",
                    "É sinônimo de negar mudanças culturais",
                    "Refere-se somente a documentos oficiais"
                }, 1,
                "Ancestralidade pode envolver memória, conhecimentos, experiências, valores e vínculos entre gerações. Ela não se limita à genealogia documental."),
            new Challenge("Ancestralidade • Literatura",
                "A valorização da oralidade em comunidades tradicionais pode ser entendida como:",
                new String[]{
                    "Ausência de conhecimento organizado",
                    "Uma forma legítima de preservar e transmitir memórias e saberes",
                    "Prova de que a escrita não possui valor",
                    "Um processo sem relação com identidade"
                }, 1,
                "A oralidade é uma forma de produção e transmissão de conhecimento. Ela pode preservar histórias, ensinamentos, músicas, narrativas e memórias coletivas.")
        ),
        List.of(
            new Challenge("Preconceito • Cidadania",
                "A Constituição Federal brasileira protege a liberdade de consciência e de crença. Qual atitude está de acordo com esse princípio?",
                new String[]{
                    "Impedir uma religião minoritária de realizar seus cultos",
                    "Garantir respeito à diversidade religiosa dentro dos limites da lei",
                    "Exigir que todas as pessoas adotem a mesma crença",
                    "Tratar uma religião como inferior por sua origem"
                }, 1,
                "A liberdade de consciência e de crença é um direito fundamental. A convivência democrática exige respeito à diversidade religiosa e aos direitos de outras pessoas."),
            new Challenge("Preconceito • Pensamento crítico",
                "Uma publicação afirma: “Toda religião de matriz africana faz exatamente os mesmos rituais”. Qual é o principal problema dessa afirmação?",
                new String[]{
                    "Ela reconhece a diversidade cultural",
                    "Ela generaliza tradições diferentes e apaga suas especificidades históricas",
                    "Ela usa uma fonte histórica confiável",
                    "Ela apresenta uma comparação adequada"
                }, 1,
                "Religiões e tradições de matriz africana não formam um bloco homogêneo. Generalizações podem apagar diferenças históricas, culturais e comunitárias.")
        )
    );

    public void setup(String a, String b) {
        p1 = new Player(1, a);
        p2 = new Player(2, b);
        current = 1;
        pending = null;
        winner = null;
    }

    public Player player(int id) {
        return id == 1 ? p1 : p2;
    }

    public Player currentPlayer() {
        return player(current);
    }

    public int currentPlayerNumber() {
        return current;
    }

    public int roll() {
        return random.nextInt(6) + 1;
    }

    public void resolveLanding() {
        Player p = currentPlayer();

        if (p.position() >= 7) {
            winner = p;
            return;
        }

        if (p.position() >= 1 && p.position() <= 6) {
            // posição 1 -> índice 0, posição 6 -> índice 5
            // jogador 1 -> índice 0, jogador 2 -> índice 1
            pending = challenges.get(p.position() - 1).get(p.id() - 1);
        }
    }

    public boolean pendingChallenge() {
        return pending != null;
    }

    public Challenge challenge() {
        return pending;
    }

    public void answer(boolean correct) {
        Player p = currentPlayer();

        if (correct) {
            p.setSafePosition(p.position());
        } else {
            p.setPosition(p.safePosition());
        }

        pending = null;

        if (p.position() >= 7) {
            winner = p;
        } else {
            current = current == 1 ? 2 : 1;
        }
    }

    public Player winner() {
        return winner;
    }
}
