package io.github.rodolfobortolozo.shopfacil.domain.enums;

public enum StatusPagamento {

    PENDENTE("P"),
    FINALIZADO("F");

    private final String codigo;

    StatusPagamento(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public static StatusPagamento toEnum(String codigo) {
        for (StatusPagamento status : StatusPagamento.values()) {
            if (status.getCodigo().equals(codigo)) {
                return status;
            }
        }
        return StatusPagamento.PENDENTE;
    }

}
