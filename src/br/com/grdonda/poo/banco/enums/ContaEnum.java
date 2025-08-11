package br.com.grdonda.poo.banco.enums;

public enum ContaEnum {

    CONTA_AGENCIA_INEXISTENTE("Agência inexistente!"),
    CONTA_NUMERO_INEXISTENTE("Número inexistente!"),

    CONTA_INVESTIMENTO_TAXA("Taxa de investimento inexistente!"),

    VALOR_NEGATIVO("O valor deve ser maior que zero!"),
    SALDO_INSUFICIENTE("Saldo insuficiente!"),
    TITULAR_AUSENTE("Uma conta deve pertencer a uma pessoa!");


    private final String descricao;

    ContaEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

}
