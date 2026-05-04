package main;

public class Chantilly extends AdicionaisDecorator {
    public Chantilly(Bebida bebida) {
        super(bebida);
    }

    public float getPreco() {
        return bebida.getPreco() + 5;
    }

    public String getDescricao() {
        return bebida.getDescricao() + ", chantilly";
    }
}
