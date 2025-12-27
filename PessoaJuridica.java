
package com.mycompany.tarefaebac;


public class PessoaJuridica extends Pessoa {

    private final String cnpj;
    private final String razaoSocial;

    public PessoaJuridica(String nome, String email, String cnpj, String razaoSocial) {
        super(nome, email);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    @Override
    public void exibirDocumento() {
        System.out.println("CNPJ: " + cnpj);
    }

    public void exibirRazaoSocial() {
        System.out.println("Razão Social: " + razaoSocial);
    }
}

