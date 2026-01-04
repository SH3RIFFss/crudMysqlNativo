package com.list_to_you;

import java.io.Console;
import java.util.List;

public class Main {
    static Console console = System.console(); // cria um console externo de interação

    public static void main(String[] args) {
        int opcao; // variavel que armazena o valor digitado pelo usuário
        do {
            abirMenu();
            opcao = Integer.parseInt(console.readLine()); // converte a função de string para intiro(no caso a sua
                                                          // leitura)
            switch (opcao) { // cada argumento das condiçãoes case se torna um botao com uma função
                case 0 -> salvarProduto();
                case 1 -> buscarProdutos();
                case 2 -> buscarUnicoProduto();
                case 3 -> atualizarProduto();
                case 4 -> deletarProduto();
                case 5 -> System.exit(0); // para poder fechar o console de interção
                default -> System.out.println("Insertion invalida"); // caso nenhuma das opções sejam satisfeitas
            }
        } while (opcao != 0);
    }

    private static void abirMenu() { // layoult do menu do console
        System.out.println("\n\n==Menu=de=inserção==");
        System.out.println("=[0]=Salvar=produto==");
        System.out.println("=[1]=Buscar=produtos==");
        System.out.println("=[2]=Buscar=unico=produto==");
        System.out.println("=[3]=Atualizar=produto==");
        System.out.println("=[4]=Deletar=produto==");
        System.out.println("=[5]=Sair==");
        System.out.println("Selecione um numero correspondente a ação desejada :");
    }

    private static void salvarProduto() { // metodo de persistencia de um produto na base de dados
        System.out.println("==criar=novo=produto");
        System.out.println("nome");
        String nome = console.readLine(); // uma variavel declarada para pegar um valor dgitado no console por padrao
                                          // string
        System.out.println("quantidade");
        int quantidade = Integer.parseInt(console.readLine()); // uma variavel para pegar o valor de um numero inteiro
                                                               // do console
        System.out.println("valor");
        double valor = Double.parseDouble(console.readLine()); // uma variavel para pegar um valor com nao inteiro no
                                                               // caso double

        Produto produto = new Produto(nome, quantidade, valor); // istanciação de um objeto do tipo produto através dee
                                                                // um construtor
        DAO produtoDao = new DAO(); // instanciação de um objto do tipo data acess object
        try {
            produtoDao.salvar(produto); // cha a função de um record em relação a um produto do tipo dao
            System.out.println("Produto persistido!");
        } catch (Exception e) { // tratador de exceção contida no try
            System.err.println(e.getMessage()); // especificação de erro(pod ser feita uma msg customizada para cada
                                                // tipo d erro )
        }
    }

    private static void buscarProdutos() { // função para a procura e apresentação de cada produto da base de dados
        DAO produtoDAO = new DAO();
        try {
            List<Produto> produtos = produtoDAO.buscarTodos(); // uma lista para poder armazenar todos os objtos a serm
                                                               // apresentados
            if (produtos != null) { // varifica se a lista contem algum valor
                System.out.println("lista de produtos");
                for (Produto produto : produtos) { // looping para apresentar os valores armazenados na lista de
                                                   // produtos do bd
                    System.out.printf("\nid : %d |", produto.id()); // apresenta de fato no console os valores
                                                                    // armazenados
                    System.out.printf("nome : %s |", produto.nome()); // apresenta de fato no console os valores
                                                                      // armazenados
                    System.out.printf("quantidade : %d |", produto.quantidade()); // apresenta de fato no console os
                                                                                  // valores armazenados
                    System.out.printf("valor : %.2f |", produto.valor()); // apresenta de fato no console os valores
                                                                          // armazenados
                }
            } else {
                System.out.println("Produto nao encontrado"); // caso a lsita nao tenha valor definido
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private static void buscarUnicoProduto() { // busca no bd os valores relacionados ao um id dee um produto
        DAO produtoDAO = new DAO();
        System.out.println("digie o id....");
        long id = Long.parseLong(console.readLine()); // tratar exceção de tipo diferente de entrada ex:letra aos
                                                      // numeros
        try {
            Produto produto = produtoDAO.buscarProduto(id); // instancia um obj e executa um metodo com um parametro que
                                                            // spera retornar os dados de um objto de acordo com o seeu
                                                            // id
            if (produto != null) {
                System.out.println("produto encontrado :");
                System.out.printf("\nid : %d |", produto.id()); // apresnta o produdo com base no formato de resposta do
                // record(Produto)
                System.out.printf("nome : %s |", produto.nome()); // apresenta de fato no console os valores armazenados
                System.out.printf("quantidade : %d |", produto.quantidade()); // apresenta de fato no console os valores
                                                                              // armazenados
                System.out.printf("valor : %.2f |\n\n", produto.valor());
            } else {
                System.out.println("produto nao encontrado!");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private static void atualizarProduto() { // metodo de atualizaçao de um valor
        DAO produtoDAO = new DAO();
        System.out.println("digie o id para a aualização");
        long id = Long.parseLong(console.readLine()); // tratar exeption de tipo diferent //variavel que armazeena o
                                                      // valor colocado no console pelo usuario
        try {
            Produto produtoEexistente = produtoDAO.buscarProduto(id); // para buscar a chave de chamada para a
                                                                      // atualização
            if (produtoEexistente != null) { // tratar exceção de nao conclusao da definição dos dados
                System.out.printf("\nnovo nome (atual : %s)\n", produtoEexistente.nome());
                String nome = console.readLine(); // para defir um novo valor de no nome
                System.out.printf("\nnova quantidade (atual : %d)\n", produtoEexistente.quantidade());
                String quantidade = console.readLine(); // pasra defir um novo valor em quantidade
                System.out.printf("\nnovo valor (atual : %.2f)\n", produtoEexistente.valor());
                String valor = console.readLine(); // para definir um novo valor me valor kkkkkkk
                /*
                 * este objeto abaixo é onde é armazenado os valores a serem novamente
                 * persistidos juntamente com uma comparação em caso de a resposta ser nula,
                 * nesse caso como o produto ja existe na base de dados em qualquer campo nao
                 * alterado ele simplesmente pega o valor antigo do item
                 */
                Produto produtoNovo = new Produto(id, nome.trim().isEmpty() ? produtoEexistente.nome() : nome,
                        quantidade.trim().isEmpty() ? produtoEexistente.quantidade() : Integer.parseInt(quantidade),
                        valor.trim().isEmpty() ? produtoEexistente.valor() : Double.parseDouble(valor));
                try {
                    produtoDAO.atualizar(produtoNovo); // chama o metodo de atualização e passa o valor odo objeeto3
                                                       // antes instanciado
                    System.out.println("Produto atualizado!");
                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            } else {
                System.out.println("produto nao encontrado!");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private static void deletarProduto() {
        DAO produtoDAO = new DAO();
        System.out.println("digie o id para a deleção");
        long id = Long.parseLong(console.readLine()); // tratar exeption de tipo diferente //para pgar o valor do
                                                      // console
        try {
            Produto produtoEexistente = produtoDAO.buscarProduto(id); // para encontrar o produto pelo seu id
            if (produtoEexistente != null) { // tratar exceção de nao conclusao da definição dos dados para a devida
                                             // atualizaçlão
                try {
                    produtoDAO.deletar(id); // acha o metodo e passa o parametro para a sua excução(no caso ee exclusao
                                            // dos dados relacionados aquela chave)
                    System.out.println("Produto deletado!");
                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            } else {
                System.out.println("produto não encontrado!");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}