package com.list_to_you;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAO {
    public void salvar(Produto produto) throws Exception{  //metodo de salvamento e lançamento de exceção
        var sql="insert into produto(nome, quantidade, valor) values(?,?,?)";  //script em sql para gerar consulta
        try (var cnt= conexao.conectar();var stt=cnt.prepareStatement(sql)){  //teste de conexão e preparação da estrutura de laçamento da requisição sql
           stt.setString(1, produto.nome());  //escreve na varial de lançameto sql o index da interrogação no corpo sql e os valores que faltam para concluir a requisição
           stt.setInt(2,produto.quantidade());   // ^
           stt.setDouble(3,produto.valor());    //  |
           stt.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }
    public List<Produto> buscarTodos() throws Exception{  
        var sql="select * from produto"; 
        List<Produto> produtos=new ArrayList<>();  //cria uma lista de produtos
        try(var cnt= conexao.conectar()){
            var stt= cnt.prepareStatement(sql);
            try(ResultSet rst= stt.executeQuery()){   //executa a requisição para iniciar o looping
                while(rst.next()){  //confere se a lista ainda tem um proximo item
                    Produto produto=new Produto(rst.getLong("id"),rst.getString("nome"),rst.getInt("quantidade"),rst.getDouble("valor")); //pega os dados da base de dados
                    produtos.add(produto); //adiciona-as na lista antes declarada
                }
            }
        }catch (SQLException e) {
            throw new RuntimeException(e);  
        }
        return produtos;
    }
    public Produto buscarProduto(long id) throws Exception{  //metodo de busca de item unico e o lançamento de exceção
        var sql="select * from produto where id=?";
        Produto produto=null;  //declara um obj de valor nulo
        try(var cnt= conexao.conectar()){  
            var stt= cnt.prepareStatement(sql);
            stt.setLong(1,id);  //passa o id como chave da requisição
            try(ResultSet rst= stt.executeQuery()){
                while(rst.next()){
                    produto=new Produto(rst.getLong("id"),rst.getString("nome"),rst.getInt("quantidade"),rst.getDouble("valor"));  //pega os dados da base de dados
                }
            }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return produto;
    }

    public void atualizar(Produto produto) throws Exception{  //metodo de atualização de item ja existente no bd e o lançamento de exceção
        var sql="update produto set nome=?, quantidade=?, valor=? where id=?";  //corpo da requisição
        try (var cnt= conexao.conectar();var stt=cnt.prepareStatement(sql)){
            stt.setString(1, produto.nome());  //escreve na varial de lançameto sql o index da interrogação no corpo sql e os valores que faltam para concluir a requisição
            stt.setInt(2,produto.quantidade());  //o index deve ser de acordo com a sequencia de sua aoriçao no corpo da requisição
            stt.setDouble(3,produto.valor());  // ^
            stt.setLong(4,produto.id());       // |
            stt.executeUpdate(); //executa a ação no banco de dados
        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }
    public void deletar(long id) throws Exception{  //metodo de deleção de item existente e lançamento de exeção
        var sql="delete from produto where id=?";  //corpo da requisição
        try (var cnt= conexao.conectar();var stt=cnt.prepareStatement(sql)){  //teste de conexão e preparo do corpo da requisição
            stt.setLong(1,id);  //chave de acesso ao item no bd
            stt.executeUpdate();  //executa a ação no banco de dados
        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }

}
