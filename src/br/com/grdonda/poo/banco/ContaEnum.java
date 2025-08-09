package br.com.grdonda.poo.banco;

public enum ContaEnum {

    VALOR_NEGATIVO("O valor deve ser maior que zero!"),
    SALDO_INSUFICIENTE("Saldo insuficiente!");

    private String descricao;

    ContaEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

}
