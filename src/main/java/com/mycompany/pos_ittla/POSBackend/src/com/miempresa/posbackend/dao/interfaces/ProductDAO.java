package com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.dao.interfaces;

import com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.model.Product;
import java.util.List;

public interface ProductDAO {
    // Métodos CRUD para Product
    Product findById(int id);
    List<Product> findAll();
    boolean insert (Product product);
    boolean update(Product product);
    boolean delete(int id);
    
}