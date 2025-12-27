
package com.mycompany.tarefaebac;


public class TarefaEbac {

    public static void main(String[] args) {
        
        Pessoa pessoaFisica = new PessoaFisica(
                "João",
                "joao@email.com",
                "123.456.789-00",
                30
        );

        Pessoa pessoaJuridica = new PessoaJuridica(
                "Empresa X",
                "contato@empresax.com",
                "12.345.678/0001-99",
                "Empresa X Tecnologia LTDA"
        );

        pessoaFisica.exibirDados();
        pessoaFisica.exibirDocumento();
        System.out.println();

        pessoaJuridica.exibirDados();
        pessoaJuridica.exibirDocumento();
    }
}
