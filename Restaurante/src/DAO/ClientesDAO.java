package DAO;

import DTO.ClientesDTO;
import VIEW.ClientesVIEW;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ClientesDAO {
    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public void adcCliente(ClientesDTO objClientesDTO) {
        String sql = "INSERT INTO cliente (nome, telefone, email) VALUES (?, ?, ?)";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objClientesDTO.getNome());
            pst.setString(2, objClientesDTO.getTelefone());
            pst.setString(3, objClientesDTO.getEmail());
            int add = pst.executeUpdate();
            if (add > 0) {
                listar();
                pst.close();
                limpar();
                JOptionPane.showMessageDialog(null, "Cliente adicionado com sucesso!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método adicionar " + e);
        }
    }

    public void listar() {
        String sql = "SELECT * FROM cliente";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            rs = pst.executeQuery();
            DefaultTableModel model = (DefaultTableModel) ClientesVIEW.TbClientes.getModel();
            model.setNumRows(0);
            while (rs.next()) {
                int id1 = rs.getInt("id_clientes");
                String nome = rs.getString("nome");
                String telefone = rs.getString("telefone");
                String email = rs.getString("email");
                model.addRow(new Object[]{id1, nome, telefone, email});
            }
            conexao.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método listar " + e);
        }
    }

    public void deletar(ClientesDTO objClientesDTO) {
          if (clienteTemPedidos(objClientesDTO.getId_cliente())) {
        JOptionPane.showMessageDialog(null, "Não é possível excluir o cliente pois ele possui pedidos.");
        return;
    }
        String sql = "DELETE FROM cliente WHERE id_clientes = ?";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objClientesDTO.getId_cliente());
            int del = pst.executeUpdate();
            if (del > 0) {
                JOptionPane.showMessageDialog(null, "Cliente removido com sucesso.");
                listar();
                conexao.close();
                limpar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método deletar " + e);
        }
    }

    public void limpar() {
        DefaultTableModel modelo = (DefaultTableModel) ClientesVIEW.TbClientes.getModel();
        modelo.setRowCount(0);
    }

    public void editar(ClientesDTO objClientesDTO) {
        String sql = "UPDATE cliente SET nome = ?, telefone = ?, email = ? WHERE id_clientes = ?";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objClientesDTO.getNome());
            pst.setString(2, objClientesDTO.getTelefone());
            pst.setString(3, objClientesDTO.getEmail());
            pst.setInt(4, objClientesDTO.getId_cliente());
            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Cliente editado com sucesso.");
                listar();
                conexao.close();
                limpar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método editar " + e);
        }
    }
    
    public boolean clienteExiste(int id_cliente) {
    String sql = "SELECT COUNT(*) FROM clientes WHERE id_cliente = ?";
    conexao = ConexaoDAO.conector();
    try {
        pst = conexao.prepareStatement(sql);
        pst.setInt(1, id_cliente);
        rs = pst.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro ao verificar cliente: " + e);
    }
    return false;
}
    
    public boolean clienteTemPedidos(int id_cliente) {
    String sql = "SELECT COUNT(*) FROM pedidos WHERE id_cliente = ?";
    conexao = ConexaoDAO.conector();
    try {
        pst = conexao.prepareStatement(sql);
        pst.setInt(1, id_cliente);
        rs = pst.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro ao verificar pedidos do cliente: " + e);
    }
    return false;
}
}

