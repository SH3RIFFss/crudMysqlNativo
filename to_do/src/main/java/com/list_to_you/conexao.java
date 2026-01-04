package com.list_to_you;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexao {  //metodo de conexão com o banco de dados
    private static final String url="jdbc:mysql://localhost:3306/to_you"; //diver do banco de dados junto com o seu endereço e o schema usado
    private static final String usr="list";  //perfil do usuário o qual será acolplado ao banco de dados
    private static final String psw="12345";  //senha do perfil de acesso
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(url,usr,psw);  //script para realizar o acoplamento do banco com seua parametros de conexão 
    }
}