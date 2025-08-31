/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import conexion.ClienteDAO;

public class TestCliente {
    public static void main(String[] args) {
        ClienteDAO dao = new ClienteDAO();

        
        dao.insertarCliente("Daniel Ceballos", "1060656", "300123345", "daniel@gmail.com");

        
        dao.listarClientes();

        
        dao.actualizarCliente(1, "Juan P. Actualizado", "12345", "3109876543", "nuevo@gmail.com");

        
        dao.eliminarCliente(1);

        
        dao.listarClientes();
    }
}

