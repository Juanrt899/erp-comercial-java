package com.empresa.erp;

import com.empresa.erp.dao.ClienteDAO;
import com.empresa.erp.model.Cliente;

public class Main {
    public static void main(String[] args) {

        ClienteDAO dao = new ClienteDAO();
        Cliente cliente = dao.buscarPorCedula("99asdas999999");

        if (cliente == null) {
            System.out.println("Cliente no encontrado");
            return;
        }

        System.out.println("Nombre del cliente: " + cliente.getNombre());
    }

}

