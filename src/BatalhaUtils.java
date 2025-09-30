public class BatalhaUtils {
    public static double calcularVantagem(String tipoAtaque, String tipoAlvo) {
        if ((tipoAtaque.equals("Fogo") && tipoAlvo.equals("Planta")) ||
                (tipoAlvo.equals("Agua") && tipoAlvo.equals("Fogo")) ||
                (tipoAlvo.equals("Planta") && tipoAlvo.equals("Agua")) ||
                (tipoAlvo.equals("Eletrico") && tipoAlvo.equals("Agua")) ||
                (tipoAlvo.equals("Planta") && tipoAlvo.equals("Pedra")) ||
                (tipoAlvo.equals("Agua") && tipoAlvo.equals("Pedra"))) {
            return 2.0; // Super efetivo
        }
        if ((tipoAtaque.equals("Agua") && tipoAlvo.equals("Planta")) ||
                (tipoAlvo.equals("Fogo") && tipoAlvo.equals("Agua")) ||
                (tipoAlvo.equals("Fogo") && tipoAlvo.equals("Pedra")) ||
                (tipoAlvo.equals("Eletrico") && tipoAlvo.equals("Planta")) ||
                (tipoAlvo.equals("Eletrico") && tipoAlvo.equals("Pedra"))) {
            return 0.5; // Não é muito efetivo
        }
        return 1.0; // Dano normal
    }
}