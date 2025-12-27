
package com.mycompany.tarefaebac;


public class PessoaFisica extends Pessoa {

    private final String cpf;
    private final int idade;

    public PessoaFisica(String nome, String email, String cpf, int idade) {
        super(nome, email);
        this.cpf = cpf;
        this.idade = idade;
    }

    @Override
    public void exibirDocumento() {
        System.out.println("CPF: " + cpf);
    }

    public void exibirIdade() {
        System.out.println("Idade: " + idade);
    }
}
