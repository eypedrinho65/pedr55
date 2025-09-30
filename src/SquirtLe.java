public abstract class SquirtLe extends Pokemon {

    public SquirtLe() {
        super();
    }

    @Override
    public void listarAtaques() {
        System.out.println("1 - Jato de Água (Água)");
        System.out.println("2 - Mordida (Normal)");
    }

    @Override
    public int atacar(Pokemon alvo, int poderEscolhido) {
        int dano = 0;
        String tipoAtaque = "";

        if (poderEscolhido == 1) {
            dano = this.ataqueBase + 12;
            tipoAtaque = "Água";
            System.out.println(this.getNome() + " usou Jato de Água!");
        } else {
            dano = this.ataqueBase;
            tipoAtaque = "Normal";
            System.out.println(this.getNome() + " usou Mordida!");
        }

        double multiplicador = BatalhaUtils.calcularVantagem(tipoAtaque, alvo.getTipo());
        int danoFinal = (int) (dano * multiplicador);
        alvo.receberDano(danoFinal);

        if (multiplicador > 1.0) {
            System.out.println("É super efetivo!");
        } else if (multiplicador < 1.0) {
            System.out.println("Não é muito efetivo...");
        }

        return danoFinal;
    }
}