package main;

abstract class AdicionaisDecorator implements Bebida {
    protected Bebida bebida;

    public AdicionaisDecorator(Bebida bebida) {
        this.bebida = bebida;
    }
}
