package DAO;

import DTO.PedidosDTO;
import VIEW.PedidosVIEW;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PedidosDAO {
    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public void adcPedido(PedidosDTO objPedidosDTO) {
        String sql = "INSERT INTO pedidos (id_cliente, data_pedido, valor_total) VALUES (?, ?, ?)";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objPedidosDTO.getId_cliente());
            pst.setString(2, objPedidosDTO.getData_pedido());
            pst.setDouble(3, objPedidosDTO.getValor_total());
            int add = pst.executeUpdate();
            if (add > 0) {
                listar();
                pst.close();
                limpar();
                JOptionPane.showMessageDialog(null, "Pedido adicionado com sucesso!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método adicionar " + e);
        }
    }

    public void listar() {
        String sql = "SELECT * FROM pedidos";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            rs = pst.executeQuery();
            DefaultTableModel model = (DefaultTableModel) PedidosVIEW.TbPedidos.getModel();
            model.setNumRows(0);
            while (rs.next()) {
                int id1 = rs.getInt("id_pedido");
                int id2 = rs.getInt("id_cliente");
                String data = rs.getString("data_pedido");
                double valor = rs.getDouble("valor_total");
                model.addRow(new Object[]{id1, id2, data, valor});
            }
            conexao.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método listar " + e);
        }
    }

    public void deletar(PedidosDTO objPedidosDTO) {
        String sql = "DELETE FROM pedidos WHERE id_pedido = ?";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objPedidosDTO.getId_pedido());
            int del = pst.executeUpdate();
            if (del > 0) {
                JOptionPane.showMessageDialog(null, "Pedido removido com sucesso.");
                listar();
                conexao.close();
                limpar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método deletar " + e);
        }
    }

    public void limpar() {
        DefaultTableModel modelo = (DefaultTableModel) PedidosVIEW.TbPedidos.getModel();
        modelo.setRowCount(0);
    }

    public void editar(PedidosDTO objPedidosDTO) {
        String sql = "UPDATE pedidos SET data_pedido = ?, valor_total = ? WHERE id_pedido = ?";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objPedidosDTO.getData_pedido());
            pst.setDouble(2, objPedidosDTO.getValor_total());
            pst.setInt(3, objPedidosDTO.getId_pedido());
            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Pedido editado com sucesso.");
                listar();
                conexao.close();
                limpar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Método editar " + e);
        }
    }
}
