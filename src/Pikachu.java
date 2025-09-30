public class Pikachu extends Pokemon {

    public Pikachu() {
        super();
    }

    @Override
    public void listarAtaque() {

    }

    @Override
    public int ataca(Pokemon alvo, int poderEscolhido) {
        return 0;
    }

    @Override
    public void listarAtaques() {
        System.out.println("1 - Choque do Trovão (Elétrico)");
        System.out.println("2 - Ataque Rápido (Normal)");
    }

    @Override
    public boolean estaAtivo() {
        return false;
    }

    @Override
    public int atacar(Pokemon alvo, int poderEscolhido) {
        int dano = 0;
        String tipoAtaque = "";

        if (poderEscolhido == 1) {
            dano = this.ataqueBase + 18;
            tipoAtaque = "Elétrico";
            System.out.println(this.getNome() + " usou Choque do Trovão!");
        } else {
            dano = this.ataqueBase;
            tipoAtaque = "Normal";
            System.out.println(this.getNome() + " usou Ataque Rápido!");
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