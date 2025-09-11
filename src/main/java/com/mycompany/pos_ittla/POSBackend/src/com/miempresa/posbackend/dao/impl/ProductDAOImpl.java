
package com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.dao.impl;

import com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.dao.interfaces.ProductDAO;
import com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.model.Product;
import com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.config.DBConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {
    @Override
// Implementación de ProductDAO
    //@Override
    public List<Product> findAll() {
        List<Product> lista = new ArrayList<>();
        try (Connection con = DBConnectionManager.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Products")) {
            
            while (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
        
    }
}