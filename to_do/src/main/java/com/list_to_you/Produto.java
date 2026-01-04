package com.list_to_you;

public record Produto(Long id, String nome, Integer quantidade, Double valor) {  //cria um corpo de acesso abstrato que pode ser acessado direto substituindo os getters e setters
    public Produto(String nome, Integer quantidade, Double valor){  //um construtor, definido por causa do não uso de todo o corpo do record
        this(null,nome,quantidade,valor);  //define o valor dos parametros do metodo
    }
}