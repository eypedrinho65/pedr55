public abstract class Charmander extends Pokemon {

    public Charmander() {
        super();
    }

    @Override
    public void listarAtaques() {
        System.out.println("1 - Lança-Chamas (Fogo)");
        System.out.println("2 - Garra (Normal)");
    }

    @Override
    public int atacar(Pokemon alvo, int poderEscolhido) {
        int dano = 0;
        String tipoAtaque = "";

        if (poderEscolhido == 1) {
            dano = this.ataqueBase + 15;
            tipoAtaque = "Fogo";
            System.out.println(this.getNome() + " usou Lança-Chamas!");
        } else {
            dano = this.ataqueBase;
            tipoAtaque = "Normal";
            System.out.println(this.getNome() + " usou Garra!");
        }

        double multiplicador = BatalhaUtils.calcularVantagem(tipoAtaque, alvo.getTipo());
        int danoFinal = (int) (dano * multiplicador);
        alvo.receberDano(danoFinal);
        System.out.println("Dano causado: " + danoFinal);

        return danoFinal;
    }
}