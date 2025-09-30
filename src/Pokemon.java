//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public abstract class Pokemon{
    private String nome;
    private String tipo;
    private int vida;
    protected int ataqueBase;

    public Pokemon(){
        this.nome=nome;
        this.tipo=tipo;
        this.vida=vida;
        this.ataqueBase=ataqueBase;
    }
    public abstract void listarAtaque();
    public abstract int ataca(Pokemon alvo, int poderEscolhido);

    public void receberDano(int dano){
        this.vida-=dano;
        if (this.vida<0)this.vida=0;
        System.out.println(this.nome +"recebeu"+ dano + "de dano! vida restante:"+this.vida);
    }
    public boolean estaVivo(){ return  this.vida>0;}
    public String getNome(){ return this.nome;}
    public String getTipo(){ return this.tipo;}
    public int getVida(){ return this.vida;}

    public void listarAtaques() {
    }

    public abstract boolean estaAtivo();

    public abstract int atacar(Pokemon inimigo, int ataqueEscolhido);
}