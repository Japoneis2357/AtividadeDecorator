package main;

public class Canela extends AdicionaisDecorator {
    public Canela(Bebida bebida) {
        super(bebida);
    }

    public float getPreco() {
        return bebida.getPreco() + 3;
    }

    public String getDescricao() {
        return bebida.getDescricao() + ", canela";
    }
}
