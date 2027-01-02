package dev.barua.tienda_online.entity;

public enum EstadoPedido {
    PENDIENTE,
    PAGADO,
    ENVIADO,
    ENTREGADO,
    CANCELADO;

    public boolean puedePasarA(EstadoPedido nuevo) {
        return switch (this){
            case PENDIENTE -> nuevo == PAGADO || nuevo == CANCELADO;
            case PAGADO ->  nuevo == ENVIADO || nuevo == ENTREGADO || nuevo == CANCELADO;
            case ENVIADO ->   nuevo == ENTREGADO;
            case ENTREGADO, CANCELADO -> false;
        };
    }
}
